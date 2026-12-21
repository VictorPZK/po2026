package agh.po.Symulatorek;

public class Silnik extends Komponent {
    public static final int OBROTY_JALOWE = 900;

    private int maxObroty;
    private int obroty = 0; // 0 = silnik wyłączony

    public Silnik(String nazwa, int waga, int cena, int maxObroty) {
        super(nazwa, waga, cena);
        this.maxObroty = maxObroty;
    }

    public void uruchom() {
        if (obroty == 0) {
            obroty = OBROTY_JALOWE;
        }
    }

    public void zatrzymaj() {
        obroty = 0;
    }

    public void zwiekszObroty() {
        if (obroty > 0) {
            obroty = Math.min(obroty + 100, maxObroty);
        }
    }

    public void zmniejszObroty() {
        if (obroty > 0) {
            obroty = Math.max(obroty - 100, OBROTY_JALOWE);
        }
    }

    public void setMaxObroty(int maxObroty) {
        if (maxObroty < OBROTY_JALOWE) {
            throw new IllegalArgumentException("Max obroty muszą wynosić co najmniej " + OBROTY_JALOWE + ".");
        }
        this.maxObroty = maxObroty;
        obroty = Math.min(obroty, maxObroty);
    }

    public int getMaxObroty() {
        return maxObroty;
    }

    public int getObroty() {
        return obroty;
    }
}
