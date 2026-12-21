package agh.po.Symulatorek;

public class Pozycja {
    private double x; // w metrach
    private double y;

    public Pozycja() {
        this(0, 0);
    }

    public Pozycja(double x, double y) {
        this.x = x;
        this.y = y;
    }

    public double odlegloscDo(Pozycja inna) {
        double dx = inna.x - x;
        double dy = inna.y - y;
        return Math.sqrt(dx * dx + dy * dy);
    }

    // Liczby double porównujemy z tolerancją, bo obliczenia dają małe błędy zaokrągleń.
    public boolean rowna(Pozycja inna) {
        return odlegloscDo(inna) < 0.001;
    }

    // Przesuwa pozycję w stronę celu. dt - czas w sekundach, predkosc - w km/h.
    public void przemiesc(double dt, double predkosc, Pozycja cel) {
        double droga = predkosc / 3.6 * dt; // km/h / 3.6 = m/s
        double odleglosc = odlegloscDo(cel);
        if (droga >= odleglosc) {
            // cel jest bliżej niż jeden krok, więc zatrzymujemy się dokładnie w nim
            x = cel.x;
            y = cel.y;
        } else {
            // droga / odleglosc mówi, jaką część trasy do celu pokonujemy
            x += (cel.x - x) * droga / odleglosc;
            y += (cel.y - y) * droga / odleglosc;
        }
    }

    public double getX() {
        return x;
    }

    public double getY() {
        return y;
    }

    @Override
    public String toString() {
        return String.format("(%.1f, %.1f)", x, y);
    }
}
