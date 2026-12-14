package agh.po.Symulatorek;

public class Silnik extends Komponent {
    // Obroty jałowe [obr/min] - ustawiane przy uruchomieniu, poniżej nie da się zejść.
    public static final int OBROTY_JALOWE = 900;

    private int maxObroty;
    private int obroty;

    public Silnik(String nazwa, int waga, int cena, int maxObroty) {
        super(nazwa, waga, cena);
        this.obroty = 0; // Silnik jest początkowo wyłączony
        setMaxObroty(maxObroty);
    }

    public void uruchom() {
        if (obroty == 0) {
            this.obroty = OBROTY_JALOWE;
            System.out.println("Silnik uruchomiony, obroty: " + this.obroty);
        } else {
            System.out.println("Silnik już pracuje.");
        }
    }
    public void zatrzymaj() {
        this.obroty = 0;
        System.out.println("Silnik zatrzymany.");
    }
    public void zwiekszObroty() {
        if (obroty > 0) {
            this.obroty += 100;
            if (this.obroty > this.maxObroty) {
                this.obroty = this.maxObroty;
            }
            System.out.println("Obroty: " + this.obroty);
        } else {
            System.out.println("Nie można zwiększyć obrotów - silnik wyłączony.");
        }
    }
    public void zmniejszObroty() {
        if (obroty > OBROTY_JALOWE) {
            this.obroty -= 100;
            System.out.println("Obroty: " + this.obroty);
        } else if (obroty > 0) {
            System.out.println("Obroty na biegu jałowym.");
        } else {
            System.out.println("Silnik wyłączony.");
        }
    }

    /**
     * Ustawia obroty na podaną wartość, ograniczoną do zakresu
     * od biegu jałowego (OBROTY_JALOWE) do maxObroty. Działa tylko przy pracującym silniku.
     */
    public void ustawObroty(int docelowe) {
        if (obroty == 0) {
            System.out.println("Nie można ustawić obrotów - silnik wyłączony.");
            return;
        }
        this.obroty = Math.max(OBROTY_JALOWE, Math.min(docelowe, maxObroty));
        System.out.println("Obroty: " + this.obroty);
    }

    /**
     * Zmienia maksymalne obroty (także przy pracującym silniku).
     * Jeśli silnik kręci się szybciej niż nowe maksimum, obroty spadają do maksimum.
     */
    public final void setMaxObroty(int maxObroty) {
        if (maxObroty <= OBROTY_JALOWE) {
            throw new IllegalArgumentException("Maksymalne obroty muszą być większe od obrotów jałowych ("
                    + OBROTY_JALOWE + "), podano " + maxObroty + ".");
        }
        this.maxObroty = maxObroty;
        if (obroty > maxObroty) {
            obroty = maxObroty;
            System.out.println("Obroty ograniczone do nowego maksimum: " + obroty);
        }
    }

    public int getMaxObroty() {
        return maxObroty;
    }

    public int getObroty() {
        return obroty;
    }
}
