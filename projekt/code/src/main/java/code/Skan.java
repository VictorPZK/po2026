package code;

import java.util.Scanner;

/** Console input. One shared Scanner so piped / buffered input is not lost. */
public class Skan {

    private static final Scanner SCANNER = new Scanner(System.in);

    public static String readLine() {
        if (!SCANNER.hasNextLine()) {
            throw new IllegalStateException("No more input");
        }
        return SCANNER.nextLine().trim();
    }

    public static int readNumber() {
        while (true) {
            String line = readLine();
            try {
                return Integer.parseInt(line);
            } catch (NumberFormatException e) {
                System.out.print("Not a number, try again: ");
            }
        }
    }

    public static double readDouble() {
        while (true) {
            String line = readLine().replace(',', '.');
            try {
                return Double.parseDouble(line);
            } catch (NumberFormatException e) {
                System.out.print("Not a number, try again: ");
            }
        }
    }

    /** Number in [min, max]; asks again until it fits. */
    public static int readNumber(int min, int max) {
        int n = readNumber();
        while (n < min || n > max) {
            System.out.print("Pick " + min + "-" + max + ": ");
            n = readNumber();
        }
        return n;
    }

    /** y / n (also yes, no, true, false, 1, 0). */
    public static boolean readYesNo() {
        while (true) {
            String s = readLine().toLowerCase();
            if (s.equals("y") || s.equals("yes") || s.equals("true") || s.equals("1")) return true;
            if (s.equals("n") || s.equals("no") || s.equals("false") || s.equals("0")) return false;
            System.out.print("Type y or n: ");
        }
    }
}
