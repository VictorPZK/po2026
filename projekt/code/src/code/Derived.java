package code;

/**
 * Base of every calculation class. A subclass overrides only {@link #compute}
 * and keeps its results in public fields. All math comes from {@link Calc}.
 */
public abstract class Derived extends Calc {

    public abstract void compute(Character c);
}
