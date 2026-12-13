package code;

import java.util.Collection;
import java.util.function.IntUnaryOperator;

/**
 * All spreadsheet math in one place. Every calculation class inherits these
 * (through {@link Derived}) instead of writing its own.
 */
public abstract class Calc {

    private static final double EPS = 1e-9;

    /** Excel ROUNDUP(x, 0): rounds away from zero. */
    public static int roundUp(double x) {
        return (int) (x >= 0 ? Math.ceil(x - EPS) : -Math.ceil(-x - EPS));
    }

    /** Excel CEILING(x, 1). */
    public static int ceil(double x) {
        return (int) Math.ceil(x - EPS);
    }

    /** Excel FLOOR(x, 1). */
    public static int floor(double x) {
        return (int) Math.floor(x + EPS);
    }

    /** Excel AVERAGE. */
    public static double avg(double... v) {
        return v.length == 0 ? 0 : sum(v) / v.length;
    }

    /** Excel SUM. */
    public static double sum(double... v) {
        double s = 0;
        for (double d : v) s += d;
        return s;
    }

    public static int sum(Collection<? extends Number> v) {
        int s = 0;
        for (Number n : v) s += n.intValue();
        return s;
    }

    /** a / b, 0 when b is 0 (instead of #DIV/0!). */
    public static double ratio(double a, double b) {
        return b == 0 ? 0 : a / b;
    }

    public static double clamp(double x, double min, double max) {
        return Math.max(min, Math.min(max, x));
    }

    /** Excel IF. */
    public static <T> T choose(boolean cond, T a, T b) {
        return cond ? a : b;
    }

    /** Rounds to 2 decimals (hides 9.9999999 style float noise). */
    public static double round2(double x) {
        return Math.round(x * 100.0) / 100.0;
    }

    /** Level ladder: lvl 0..step -> 1, step+1..2*step -> 2, ... */
    public static int stepTier(int lvl, int step) {
        return Math.max(1, ceil(lvl / (double) step));
    }

    /** Maximum of a dice expression: "2d6" 12, "d20*3" 60, "d100+2d12" 124, "(d20+d10)" 30. */
    public static int diceMax(String dice) {
        return diceEval(dice, sides -> sides);
    }

    /**
     * Evaluates a dice expression with any "die" function:
     * sides -> sides gives the maximum, Dice::rollNumber gives a real roll.
     * Supports NdM, integers, '+' and '*'; spaces and brackets are ignored.
     */
    public static int diceEval(String dice, IntUnaryOperator die) {
        String s = dice == null ? "" : dice.replaceAll("[\\s()]", "").toLowerCase();
        if (s.isEmpty() || s.equals("error")) {
            throw new IllegalArgumentException("Not a dice expression: \"" + dice + "\"");
        }
        int total = 0;
        for (String term : s.split("\\+")) {
            int product = 1;
            for (String factor : term.split("\\*")) {
                int d = factor.indexOf('d');
                if (d < 0) {
                    product *= Integer.parseInt(factor);
                    continue;
                }
                int count = d == 0 ? 1 : Integer.parseInt(factor.substring(0, d));
                int sides = Integer.parseInt(factor.substring(d + 1));
                int rolled = 0;
                for (int k = 0; k < count; k++) rolled += die.applyAsInt(sides);
                product *= rolled;
            }
            total += product;
        }
        return total;
    }
}
