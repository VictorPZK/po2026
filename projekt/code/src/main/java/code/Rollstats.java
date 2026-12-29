package code;

import java.util.ArrayList;
import java.util.List;

/**
 * Stat roll from coonceptofClasses.md:
 * 5 x d20 sorted; the player may reroll any of them, then 1 x d8 is rolled:
 * d8 = 1 -> every rerolled d20 becomes 1, d8 = 8 -> every rerolled d20 becomes 20.
 */
public class Rollstats {

    public List<Integer> current = new ArrayList<>();
    public int lastD8;

    public List<Integer> rollInitial() {
        current = Rollset.getliststiff(5, 20);
        lastD8 = 0;
        return current;
    }

    /** @param indexes 0-based positions in {@link #current} to reroll */
    public List<Integer> reroll(List<Integer> indexes) {
        if (indexes.isEmpty()) return current;
        lastD8 = Dice.rollNumber(8);
        for (int idx : indexes) {
            int value = Dice.rollNumber(20);
            if (lastD8 == 1) value = 1;
            if (lastD8 == 8) value = 20;
            current.set(idx, value);
        }
        current.sort(null);
        return current;
    }

    /** Interactive roll used by Main --roll and by main(). */
    public List<Integer> rollInteractive() {
        System.out.println("Rolled 5 x d20: " + rollInitial());
        System.out.print("How many dice do you want to reroll (0-5)? ");
        int count = Math.max(0, Math.min(5, Skan.readNumber()));
        List<Integer> idx = new ArrayList<>();
        for (int k = 0; k < count; k++) {
            System.out.print("Position to reroll (1-5): ");
            int p = Skan.readNumber() - 1;
            if (p >= 0 && p < 5 && !idx.contains(p)) idx.add(p);
        }
        reroll(idx);
        if (!idx.isEmpty()) {
            System.out.println("d8 = " + lastD8 + (lastD8 == 1 ? " -> rerolled dice set to 1"
                    : lastD8 == 8 ? " -> rerolled dice set to 20" : ""));
        }
        System.out.println("Final roll: " + current);
        return current;
    }

    public static void main(String[] args) {
        new Rollstats().rollInteractive();
    }
}
