package agh.po.Symulatorek;

public class Pozycja {
    // Ile metrów ma jedna kratka siatki [x, y].
    public static final double METROW_NA_KRATKE = 1.0;

    private double x;
    private double y;

    public Pozycja() {
        this(0, 0);
    }

    public Pozycja(double x, double y) {
        this.x = x;
        this.y = y;
    }

    /**
     * Przesuwa pozycję o jeden skok (Samochod.KROK_MS) w stronę celu.
     * Prędkość pobiera z samochodu, który liczy ją z obrotów silnika
     * i przełożenia: V = obroty * przelozenie * A [km/h].
     *
     * @param samochod samochód, który się porusza (źródło prędkości)
     * @param cel      punkt docelowy na siatce
     *
     * Jeśli droga do przejechania jest większa niż odległość do celu,
     * pozycja zatrzymuje się dokładnie w celu.
     */
    public void przemiesc(Samochod samochod, Pozycja cel) {
        double dx = cel.x - this.x;
        double dy = cel.y - this.y;
        double odleglosc = Math.sqrt(dx * dx + dy * dy);
        double predkoscKmh = samochod.getPredkosc();
        double drogaMetry = predkoscKmh / 3.6 * Samochod.KROK_S;
        double droga = drogaMetry / METROW_NA_KRATKE; // w kratkach siatki

        if (odleglosc == 0 || droga >= odleglosc) {
            this.x = cel.x;
            this.y = cel.y;
        } else {
            this.x += dx / odleglosc * droga;
            this.y += dy / odleglosc * droga;
        }
    }

    public double odlegloscDo(Pozycja inna) {
        double dx = inna.x - this.x;
        double dy = inna.y - this.y;
        return Math.sqrt(dx * dx + dy * dy);
    }

    public double getX() {
        return x;
    }

    public double getY() {
        return y;
    }

    @Override
    public String toString() {
        return String.format("(%.2f, %.2f)", x, y);
    }
}
