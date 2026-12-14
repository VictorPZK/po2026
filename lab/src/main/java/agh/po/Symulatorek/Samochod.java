package agh.po.Symulatorek;

public class Samochod {
    // Samochód porusza się "skokami" co 100 ms.
    public static final int KROK_MS = 100;
    public static final double KROK_S = KROK_MS / 1000.0;
    // Obwód koła w metrach (koło o średnicy ok. 64 cm).
    public static final double OBWOD_KOLA_M = 2.0;
    // Stała A we wzorze V = obroty * przelozenie * A.
    // obroty [obr/min] * przelozenie [obr. koła / obr. silnika] = obroty koła [obr/min]
    // * obwód koła [m] * 60 [min/h] / 1000 [m/km]  ->  V w km/h
    public static final double A = OBWOD_KOLA_M * 60.0 / 1000.0;

    public static final String DOMYSLNA_NAZWA = "Samochód";
    public static final int MAX_DLUGOSC_NR_REJ = 12;

    private String nazwa;
    private String nrRejestracyjny = "";
    private Silnik silnik;
    private SkrzyniaBiegow skrzynia;
    private Sprzeglo sprzeglo;
    private Pozycja pozycja;
    private boolean stanWlaczenia;

    public Samochod(Silnik silnik, SkrzyniaBiegow skrzynia, Sprzeglo sprzeglo, Pozycja pozycja) {
        this(DOMYSLNA_NAZWA, silnik, skrzynia, sprzeglo, pozycja);
    }

    public Samochod(String nazwa, Silnik silnik, SkrzyniaBiegow skrzynia, Sprzeglo sprzeglo, Pozycja pozycja) {
        this(nazwa, "", silnik, skrzynia, sprzeglo, pozycja);
    }

    public Samochod(String nazwa, String nrRejestracyjny, Silnik silnik, SkrzyniaBiegow skrzynia,
                    Sprzeglo sprzeglo, Pozycja pozycja) {
        if (silnik == null || skrzynia == null || sprzeglo == null || pozycja == null) {
            throw new IllegalArgumentException("Samochód musi mieć silnik, skrzynię biegów, sprzęgło i pozycję.");
        }
        setNazwa(nazwa);
        setNrRejestracyjny(nrRejestracyjny);
        this.silnik = silnik;
        this.skrzynia = skrzynia;
        this.sprzeglo = sprzeglo;
        this.pozycja = pozycja;
        this.stanWlaczenia = false;
        this.skrzynia.setSprzeglo(sprzeglo); // skrzynia sprawdza sprzęgło przy zmianie biegu
    }
    public void wlacz() {
        if (!stanWlaczenia) {
            this.silnik.uruchom();
            this.stanWlaczenia = true;
            System.out.println("Samochód włączony.");
        } else {
            System.out.println("Samochód już jest włączony.");
        }
    }
    public void wylacz() {
        if (stanWlaczenia) {
            this.silnik.zatrzymaj();
            // Ustawienie biegu na neutralny - skrzynia wymaga wciśniętego sprzęgła.
            boolean trzymaneSprzeglo = sprzeglo.isWcisniete();
            if (!trzymaneSprzeglo) {
                sprzeglo.wcisnij();
            }
            this.skrzynia.setAktualnyBieg(0);
            if (!trzymaneSprzeglo) {
                sprzeglo.zwolnij();
            }
            this.stanWlaczenia = false;
            System.out.println("Samochód wyłączony.");
        } else {
            System.out.println("Samochód już jest wyłączony.");
        }
    }
    public void zmienBieg(int bieg) {
        if (!stanWlaczenia) {
            System.out.println("Nie można zmienić biegu - silnik wyłączony.");
            return;
        }

        if (bieg < 0 || bieg > skrzynia.getIloscBiegow()) {
            System.out.println("Nie ma biegu " + bieg + ".");
            return;
        }

        // Pełny manewr kierowcy: wciśnij sprzęgło, przy jednym wciśnięciu zmień
        // biegi aż do żądanego, zwolnij sprzęgło. Jeśli kierowca już trzymał
        // sprzęgło wciśnięte, zostaje ono wciśnięte.
        boolean trzymaneSprzeglo = sprzeglo.isWcisniete();
        if (!trzymaneSprzeglo) {
            sprzeglo.wcisnij();
        }
        while (skrzynia.getAktualnyBieg() < bieg) {
            if (!skrzynia.zwiekszBieg()) {
                break;
            }
        }
        while (skrzynia.getAktualnyBieg() > bieg) {
            if (!skrzynia.zmniejszBieg()) {
                break;
            }
        }
        if (!trzymaneSprzeglo) {
            sprzeglo.zwolnij();
        }
    }

    /**
     * Ręczna zmiana biegu o jeden w górę - kierowca musi sam wcisnąć sprzęgło
     * (wcisnijSprzeglo()), inaczej bieg się nie zmieni.
     *
     * @return true, jeśli bieg został zmieniony
     */
    public boolean zwiekszBieg() {
        if (!stanWlaczenia) {
            System.out.println("Nie można zmienić biegu - silnik wyłączony.");
            return false;
        }
        return skrzynia.zwiekszBieg();
    }

    /**
     * Ręczna zmiana biegu o jeden w dół - wymaga wciśniętego sprzęgła.
     *
     * @return true, jeśli bieg został zmieniony
     */
    public boolean zmniejszBieg() {
        if (!stanWlaczenia) {
            System.out.println("Nie można zmienić biegu - silnik wyłączony.");
            return false;
        }
        return skrzynia.zmniejszBieg();
    }

    public void wcisnijSprzeglo() {
        sprzeglo.wcisnij();
    }

    public void zwolnijSprzeglo() {
        sprzeglo.zwolnij();
    }

    public boolean isWlaczony() {
        return stanWlaczenia;
    }

    /** Prędkość w km/h: V = obroty * przelozenie * A. */
    public double getPredkosc() {
        if (!stanWlaczenia || sprzeglo.isWcisniete()) {
            return 0;
        }
        return silnik.getObroty() * skrzynia.getPrzelozenie() * A;
    }

    /** Czy przy obecnym stanie (silnik, bieg, sprzęgło) samochód w ogóle się porusza. */
    public boolean mozeJechac() {
        return getPredkosc() > 0;
    }

    /** Droga w metrach przejechana w jednym skoku (KROK_MS) przy obecnej prędkości. */
    public double getDrogaNaKrok() {
        return getPredkosc() / 3.6 * KROK_S;
    }

    /** Odległość do celu w kratkach siatki. */
    public double getOdlegloscDoCelu(Pozycja cel) {
        return pozycja.odlegloscDo(cel);
    }

    /** Odległość do celu w metrach. */
    public double getOdlegloscDoCeluM(Pozycja cel) {
        return pozycja.odlegloscDo(cel) * Pozycja.METROW_NA_KRATKE;
    }

    /**
     * Jeden "skok" samochodu: ruch w stronę celu przez KROK_MS milisekund.
     * Tę metodę może wywoływać np. timer w GUI co 100 ms.
     *
     * @return true, jeśli samochód jest już w celu
     */
    public boolean krok(Pozycja cel) {
        pozycja.przemiesc(this, cel);
        return pozycja.odlegloscDo(cel) == 0;
    }

    /** Jedzie do celu w konsoli, wykonując krok co 100 ms, aż dojedzie. */
    public void jedzDo(Pozycja cel) {
        System.out.printf("Cel: %s, odległość: %.2f m%n", cel, getOdlegloscDoCeluM(cel));
        if (!mozeJechac()) {
            System.out.println("Samochód nie może jechać (wyłączony, luz albo wciśnięte sprzęgło).");
            return;
        }
        System.out.printf("Prędkość: %.2f km/h%n", getPredkosc());

        int nrKroku = 0;
        boolean wCelu = false;
        while (!wCelu) {
            wCelu = krok(cel);
            nrKroku++;
            if (wCelu || nrKroku % 10 == 0) { // wypisuj co sekundę
                System.out.printf("t = %.1f s, pozycja: %s, do celu: %.2f m%n",
                        nrKroku * KROK_S, pozycja, getOdlegloscDoCeluM(cel));
            }
            try {
                Thread.sleep(KROK_MS);
            } catch (InterruptedException e) {
                Thread.currentThread().interrupt();
                return;
            }
        }
        System.out.println("Dojechano do celu.");
    }

    public Pozycja getPozycja() {
        return pozycja;
    }

    public Silnik getSilnik() {
        return silnik;
    }

    public SkrzyniaBiegow getSkrzynia() {
        return skrzynia;
    }

    public Sprzeglo getSprzeglo() {
        return sprzeglo;
    }

    public String getNazwa() {
        return nazwa;
    }

    /** Model samochodu - można go zmienić w trakcie symulacji. */
    public final void setNazwa(String nazwa) {
        if (nazwa == null || nazwa.isBlank()) {
            throw new IllegalArgumentException("Nazwa samochodu nie może być pusta.");
        }
        this.nazwa = nazwa.trim();
    }

    public String getNrRejestracyjny() {
        return nrRejestracyjny;
    }

    /** Numer rejestracyjny (może być pusty), np. "KR 12345". Zapisywany wielkimi literami. */
    public final void setNrRejestracyjny(String nrRejestracyjny) {
        String nr = nrRejestracyjny == null ? "" : nrRejestracyjny.trim().toUpperCase();
        if (nr.length() > MAX_DLUGOSC_NR_REJ) {
            throw new IllegalArgumentException("Numer rejestracyjny może mieć najwyżej "
                    + MAX_DLUGOSC_NR_REJ + " znaków.");
        }
        if (!nr.matches("[A-Z0-9 ]*")) {
            throw new IllegalArgumentException("Numer rejestracyjny może zawierać tylko litery A-Z, cyfry i spacje.");
        }
        this.nrRejestracyjny = nr;
    }

    /** Masa samochodu [kg] - suma mas komponentów. */
    public int getMasa() {
        return silnik.getWaga() + skrzynia.getWaga() + sprzeglo.getWaga();
    }

    /** Cena samochodu [zł] - suma cen komponentów. */
    public int getCena() {
        return silnik.getCena() + skrzynia.getCena() + sprzeglo.getCena();
    }

    @Override
    public String toString() {
        return nazwa + " (" + getMasa() + " kg, " + getCena() + " zł)";
    }
}
