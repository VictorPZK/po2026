package code;

import java.util.ArrayList;
import java.util.List;

/**
 * Collects the dice to roll (same API as agh.Project.Wiktor.Dicepack).
 * Fix: the lists are cleared on every call, so old dice do not pile up.
 */
public class Dicepack {
    public static List<Integer> dices = new ArrayList<>();
    public static List<Integer> dicesstiff = new ArrayList<>();

    public static List<Integer> getDices() {
        dices.clear();
        System.out.print("How many dices do you want to roll?:");
        int ile = Skan.readNumber();
        for (int i = 1; i <= ile; i++) {
            dices.add(Dice.ask());
        }
        return dices;
    }

    public static List<Integer> getDicesstiff(int ile, int jakie) {
        dicesstiff.clear();
        for (int i = 1; i <= ile; i++) {
            dicesstiff.add(jakie);
        }
        return dicesstiff;
    }

    public static void main(String[] args) {
        System.out.println("Welcome to the Dicepack!");
        getDices();
        System.out.println("You have " + dices.size() + " dice rolled.");
        System.out.println("which are:");
        System.out.println(dices);
    }
}
