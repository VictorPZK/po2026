package agh.po.Symulatorek;



public class SkrzyniaBiegow extends Komponent {
    // Przełożenie pierwszego i ostatniego biegu (obroty silnika / obroty wału),
    // biegi pośrednie są rozłożone geometrycznie pomiędzy nimi.
    private static final double PRZELOZENIE_PIERWSZEGO = 3.6;
    private static final double PRZELOZENIE_OSTATNIEGO = 0.65;
    // Przekładnia główna (dyferencjał).
    private static final double PRZEKLADNIA_GLOWNA = 3.9;
    // Dopuszczalna liczba biegów (bez biegu neutralnego).
    public static final int MIN_ILOSC_BIEGOW = 1;
    public static final int MAX_ILOSC_BIEGOW = 10;

    private int aktualnyBieg;
    private int iloscBiegow;
    private double[] przelozeniaBiegow; // indeks 0 = bieg 1
    // Sprzęgło, z którym skrzynia jest połączona (podłącza je Samochod).
    // Bieg można zmienić tylko wtedy, gdy to sprzęgło jest wciśnięte.
    private Sprzeglo sprzeglo;

    public SkrzyniaBiegow(String nazwa, int waga, int cena , int iloscBiegow) {
        super(nazwa, waga, cena);
        this.aktualnyBieg = 0; // 0 oznacza bieg neutralny (luz)
        setIloscBiegow(iloscBiegow);
    }

    /**
     * Zmienia liczbę biegów (także w trakcie jazdy) i przelicza przełożenia.
     * Jeśli aktualny bieg przestał istnieć, skrzynia przechodzi na najwyższy
     * dostępny bieg - to zmiana konstrukcji skrzyni, a nie zmiana biegu
     * przez kierowcę, więc nie wymaga sprzęgła.
     */
    public final void setIloscBiegow(int iloscBiegow) {
        if (iloscBiegow < MIN_ILOSC_BIEGOW || iloscBiegow > MAX_ILOSC_BIEGOW) {
            throw new IllegalArgumentException("Liczba biegów musi być z zakresu " + MIN_ILOSC_BIEGOW
                    + "-" + MAX_ILOSC_BIEGOW + ", podano " + iloscBiegow + ".");
        }
        this.iloscBiegow = iloscBiegow;
        this.przelozeniaBiegow = new double[iloscBiegow];
        for (int i = 0; i < iloscBiegow; i++) {
            double t = iloscBiegow > 1 ? (double) i / (iloscBiegow - 1) : 0;
            przelozeniaBiegow[i] = PRZELOZENIE_PIERWSZEGO
                    * Math.pow(PRZELOZENIE_OSTATNIEGO / PRZELOZENIE_PIERWSZEGO, t);
        }
        if (aktualnyBieg > iloscBiegow) {
            aktualnyBieg = iloscBiegow;
            System.out.println("Skrzynia ma teraz " + iloscBiegow + " biegów - ustawiono bieg " + aktualnyBieg + ".");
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
    /** Łączy skrzynię ze sprzęgłem - bez tego nie da się zmienić biegu. */
    public void setSprzeglo(Sprzeglo sprzeglo) {
        this.sprzeglo = sprzeglo;
    }

    /** Czy można teraz zmienić bieg: sprzęgło musi być podłączone i wciśnięte. */
    public boolean moznaZmienicBieg() {
        return sprzeglo != null && sprzeglo.isWcisniete();
    }

    private boolean sprawdzSprzeglo() {
        if (sprzeglo == null) {
            System.out.println("Nie można zmienić biegu - skrzynia nie jest połączona ze sprzęgłem.");
            return false;
        }
        if (!sprzeglo.isWcisniete()) {
            System.out.println("Nie można zmienić biegu - sprzęgło nie jest wciśnięte.");
            return false;
        }
        return true;
    }

    /** @return true, jeśli bieg został zmieniony */
    public boolean zwiekszBieg() {
        if (!sprawdzSprzeglo()) {
            return false;
        }
        if (aktualnyBieg < iloscBiegow) {
            aktualnyBieg++;
            System.out.println("Zmieniono bieg na: " + aktualnyBieg);
            return true;
        }
        System.out.println("Osiągnięto maksymalny bieg.");
        return false;
    }

    /** @return true, jeśli bieg został zmieniony */
    public boolean zmniejszBieg() {
        if (!sprawdzSprzeglo()) {
            return false;
        }
        if (aktualnyBieg > 0) {
            aktualnyBieg--;
            System.out.println("Zmieniono bieg na: " + aktualnyBieg);
            return true;
        }
        System.out.println("Jesteś na biegu neutralnym (0).");
        return false;
    }

    /** Ustawia bieg od razu (np. luz przy wyłączaniu). Też wymaga wciśniętego sprzęgła. */
    public boolean setAktualnyBieg(int bieg) {
        if (!sprawdzSprzeglo()) {
            return false;
        }
        if (bieg >= 0 && bieg <= iloscBiegow) {
            this.aktualnyBieg = bieg;
            return true;
        }
        return false;
    }
    public int getIloscBiegow() {
        return iloscBiegow;
    }

    public int getAktualnyBieg() {
        return aktualnyBieg;
    }

}
