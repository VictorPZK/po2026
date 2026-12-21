package code;

/**
 * Row types of the JSON tables (one per file in data/).
 * Plain data, public fields named exactly like the JSON keys.
 */
public final class Rows {

    private Rows() {
    }

    /** data/classes.json */
    public static class ClassRow {
        public String name;
        public int lvlReq;
        public int type;          // 1 magical, 2 physical, 3 ranged
        public String previous;   // class this one grows out of
    }

    /** data/class_pools.json */
    public static class Pool {
        public int type;
        public String name;
        public double hpShare;
        public double manaShare;
    }

    /** data/proficiency.json */
    public static class Prof {
        public String level;
        public int rank;
        public String accuracy;   // number or "autopass"
        public int armourBreak;
        public double dmgBonus;
    }

    /** data/spell_dice.json */
    public static class SpellDice {
        public int tier;
        public String costDice;
        public String dmgDice;
    }

    /** data/glyph_rune.json */
    public static class Glyph {
        public String key;
        public String kind;       // rune, glyph, command, seal
        public int lvl;
        public String cost;
        public String extra;      // elements / dice / rank, depending on kind
    }

    /** data/elements.json */
    public static class Element {
        public String name;
        public int costStep;
        public int dmgStep;
        public double staffMult;
    }

    /** data/skills.json */
    public static class Skill {
        public String name;
        public String stats;      // "agi", "str+agi", ...
    }

    /** data/weapons.json */
    public static class Weapon {
        public String name;
        public String type;       // melee, ranged, magical
    }

    /** Inventory item / equipped weapon (inside character.json). */
    public static class Item {
        public String name = "";
        public String place = "";
        public int count;
        public int slots;
    }
}
