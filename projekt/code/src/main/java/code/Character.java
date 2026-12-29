package code;

import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;

/**
 * Inputs only, no formulas: every cell the player types into the xlsx.
 * Loaded from data/character.json by ReadJson (field names = JSON keys).
 */
public class Character {

    // ---- Stats sheet: header
    public String name = "";
    public String race1 = "";
    public String race2 = "";
    public boolean mixedRaces;          // Stats!N1
    public boolean pc;                  // Stats!O9  ("Pc?" -> +1 on every throw)
    public int lvl = 1;                 // Stats!C3
    public String className = "";       // the class the player is heading for (deepest one)

    // ---- raw stats (Stats!C4:C7), can come from Rollstats
    public int strength;
    public int agility;
    public int charisma;
    public int wisdom;

    // ---- skills (Stats!R2:T32)
    public Map<String, Integer> skillPoints = new LinkedHashMap<>();
    public Map<String, Integer> skillTempMods = new LinkedHashMap<>();

    // ---- weapon proficiency (Stats!R36:R51): weapon type -> none/basic/.../grandmaster
    public Map<String, String> proficiencies = new LinkedHashMap<>();
    /** weapon type used in combat, per melee/ranged/magical (Stats!K25:K27 "used weapon") */
    public Map<String, String> usedWeapon = new LinkedHashMap<>();

    // ---- damage taken / resources spent (Stats!L2:L5)
    public int physDmgReceived;
    public int magDmgReceived;
    public int trueDmgReceived;
    public int manaSpent;

    // ---- passive bonuses (Stats!E15, E17, E19, E21)
    public int perceptionBonus;
    public int resistanceUsed;
    public int meleeDmgBonus;
    public double movementBonus;

    // ---- combat inputs, keys melee/ranged/magical (Stats!E24:F26, M18:O21, M25:M27, L30:L32)
    public Map<String, Integer> weaponAB = new LinkedHashMap<>();
    public Map<String, Integer> otherAB = new LinkedHashMap<>();
    public Map<String, Integer> acBonus = new LinkedHashMap<>();
    public Map<String, Integer> acOther = new LinkedHashMap<>();
    public Map<String, Integer> enemyAC = new LinkedHashMap<>();
    public Map<String, Integer> enemyAB = new LinkedHashMap<>();

    // ---- Magic sheet
    public Map<String, Integer> elementLevels = new LinkedHashMap<>();   // Magic!N4:N17
    public Map<String, Integer> symbolLevels = new LinkedHashMap<>();    // rune/glyph/command/seal, Magic!N19:N22
    public double scepterMult;
    public double capeMult;
    public double catalystPower;        // Magic!R25 (multiplied by Catalysts proficiency rank)
    public double catalyst2Mult;
    public double restMult;

    // ---- Inventory sheet
    public Map<String, Integer> coins = new LinkedHashMap<>();          // copper, iron, silver, gold, platinum
    public Map<String, Integer> elements = new LinkedHashMap<>();       // red, green, yellow, blue, white, black
    public Map<String, Map<String, Integer>> armour = new LinkedHashMap<>(); // piece -> {shield, barrier}
    public List<Rows.Item> items = new ArrayList<>();
    public List<Rows.Item> equipped = new ArrayList<>();

    /** Concept class from 05: filled in by Main once TL is known. */
    public Stats stats;
}
