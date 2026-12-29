package code;

/**
 * Concept class from coonceptofClasses.md / 05_integrated_classes.puml.
 * Base (level-independent) health / mana / shield / barrier, math from Calc.
 *
 * Mana follows the xlsx (charisma * wisdom * TL / 20), not the .md
 * (wisdom * agility) - see README.
 */
public class Stats {
    public int strength;
    public int agility;
    public int wisdom;
    public int charisma;
    public int TL;

    public Stats(int strength, int agility, int wisdom, int charisma, int TL) {
        this.strength = strength;
        this.agility = agility;
        this.wisdom = wisdom;
        this.charisma = charisma;
        this.TL = TL;
    }

    /** meta!P17 = ROUNDUP(str * agi * TL / 20) */
    public int health() {
        return Calc.roundUp(strength * agility * TL / 20.0);
    }

    /** meta!P18 = ROUNDUP(cha * wis * TL / 20) */
    public int mana() {
        return Calc.roundUp(charisma * wisdom * TL / 20.0);
    }

    public int shield() {
        return Calc.roundUp(health() / 3.0);
    }

    public int barrier() {
        return Calc.roundUp(mana() / 3.0);
    }
}
