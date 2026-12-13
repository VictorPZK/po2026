package code;

import java.util.ArrayList;
import java.util.Random;

import static code.Skan.readNumber;

/** Rolls a single die (same API as agh.Project.Wiktor.Dice). */
public class Dice {

    static Random random = new Random();

    public static int ask() {
        System.out.print("What dice do you want to roll: d");
        return readNumber();
    }

    public static ArrayList<Integer> createoutcomes(int choice) {
        ArrayList<Integer> outcomes = new ArrayList<>();
        for (int i = 1; i <= choice; i++) {
            outcomes.add(i);
        }
        return outcomes;
    }

    public static int rollNumber(int choice) {
        if (choice < 1) {
            throw new IllegalArgumentException("A die needs at least 1 side, got d" + choice);
        }
        ArrayList<Integer> dice = createoutcomes(choice);
        return dice.get(random.nextInt(dice.size()));
    }

    public static void main(String[] args) {
        int choice = ask();
        System.out.println("Rolled: " + rollNumber(choice));
    }
}
