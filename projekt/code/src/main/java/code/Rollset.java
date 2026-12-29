package code;

import java.util.ArrayList;
import java.util.List;
import java.util.Random;

/**
 * Rolls a whole set of dice, sorted (same API as agh.Project.Wiktor.Rollset).
 * Fixes: every die in the pack is rolled exactly once (the original picked a
 * random die each time), and the result lists are cleared on every call.
 */
public class Rollset {
    static Random random = new Random();
    static List<Integer> list = new ArrayList<>();
    static List<Integer> liststiff = new ArrayList<>();

    public List<Integer> getlistmod() {
        list.clear();
        for (int die : Dicepack.getDices()) {
            list.add(Dice.rollNumber(die));
        }
        list.sort(null);
        return new ArrayList<>(list);
    }

    public static List<Integer> getliststiff(int input, int input2) {
        liststiff.clear();
        for (int die : Dicepack.getDicesstiff(input, input2)) {
            liststiff.add(Dice.rollNumber(die));
        }
        liststiff.sort(null);
        return new ArrayList<>(liststiff);
    }

    public static List<Integer> rollList(List<Integer> dice) {
        list.clear();
        for (int die : dice) {
            list.add(Dice.rollNumber(die));
        }
        list.sort(null);
        return new ArrayList<>(list);
    }

    public static void main(String[] args) {
        System.out.print("your dices:");
        System.out.println(new Rollset().getlistmod());
    }


}

