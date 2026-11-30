package agh.po.Symulatorek;

public class Silnik extends Komponent {
    private int maxObroty;
    private int obroty;

    public Silnik(String nazwa, int waga, int cena, int maxObroty) {
        super(nazwa, waga, cena);
        this.maxObroty = maxObroty;
        this.obroty = 0; // Silnik jest początkowo wyłączony
    }

    public void uruchom() {
        if (obroty == 0) {
            this.obroty = 900; // Przykładowe obroty jałowe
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
        if (obroty > 900) { // Zakładając 800 jako min obroty pracy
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
     * od biegu jałowego (900) do maxObroty. Działa tylko przy pracującym silniku.
     */
    public void ustawObroty(int docelowe) {
        if (obroty == 0) {
            System.out.println("Nie można ustawić obrotów - silnik wyłączony.");
            return;
        }
        this.obroty = Math.max(900, Math.min(docelowe, maxObroty));
        System.out.println("Obroty: " + this.obroty);
    }

    public int getMaxObroty() {
        return maxObroty;
    }

    public int getObroty() {
        return obroty;
    }
}
