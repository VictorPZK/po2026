package agh.po.Symulatorek;



public class SkrzyniaBiegow extends Komponent {
    // Przełożenie pierwszego i ostatniego biegu (obroty silnika / obroty wału),
    // biegi pośrednie są rozłożone geometrycznie pomiędzy nimi.
    private static final double PRZELOZENIE_PIERWSZEGO = 3.6;
    private static final double PRZELOZENIE_OSTATNIEGO = 0.65;
    // Przekładnia główna (dyferencjał).
    private static final double PRZEKLADNIA_GLOWNA = 3.9;

    private int aktualnyBieg;
    private int iloscBiegow;
    private double[] przelozeniaBiegow; // indeks 0 = bieg 1

    public SkrzyniaBiegow(String nazwa, int waga, int cena , int iloscBiegow) {
        super(nazwa, waga, cena);
        this.iloscBiegow = iloscBiegow;
        this.aktualnyBieg = 0; // 0 oznacza bieg neutralny (luz)
        this.przelozeniaBiegow = new double[iloscBiegow];
        for (int i = 0; i < iloscBiegow; i++) {
            double t = iloscBiegow > 1 ? (double) i / (iloscBiegow - 1) : 0;
            przelozeniaBiegow[i] = PRZELOZENIE_PIERWSZEGO
                    * Math.pow(PRZELOZENIE_OSTATNIEGO / PRZELOZENIE_PIERWSZEGO, t);
        }
    }

    /**
     * Przełożenie całego układu napędowego na aktualnym biegu:
     * ile obrotów robi koło na jeden obrót silnika.
     * Na luzie (bieg 0) zwraca 0, więc samochód nie jedzie.
     */
    public double getPrzelozenie() {
        if (aktualnyBieg == 0) {
            return 0;
        }
        return 1.0 / (przelozeniaBiegow[aktualnyBieg - 1] * PRZEKLADNIA_GLOWNA);
    }
    public void zwiekszBieg() {
        if (aktualnyBieg < iloscBiegow) {
            aktualnyBieg++;
            System.out.println("Zmieniono bieg na: " + aktualnyBieg);
        } else {
            System.out.println("Osiągnięto maksymalny bieg.");
        }
    }
    public void zmniejszBieg() {
        if (aktualnyBieg > 0) {
            aktualnyBieg--;
            System.out.println("Zmieniono bieg na: " + aktualnyBieg);
        } else {
            System.out.println("Jesteś na biegu neutralnym (0).");
        }
    }
    public void setAktualnyBieg(int bieg) {
        if (bieg >= 0 && bieg <= iloscBiegow) {
            this.aktualnyBieg = bieg;
        }
    }
    public int getIloscBiegow() {
        return iloscBiegow;
    }

    public int getAktualnyBieg() {
        return aktualnyBieg;
    }

}
