package agh.po.Symulatorek;
public class Komponent {
    private String nazwa;
    private int waga;
    private int cena;
    public Komponent(String nazwa, int waga, int cena) {
        if (nazwa == null || nazwa.isBlank()) {
            throw new IllegalArgumentException("Nazwa komponentu nie może być pusta.");
        }
        if (waga <= 0) {
            throw new IllegalArgumentException("Masa komponentu musi być większa od 0 (podano " + waga + ").");
        }
        if (cena < 0) {
            throw new IllegalArgumentException("Cena komponentu nie może być ujemna (podano " + cena + ").");
        }
        this.nazwa = nazwa.trim();
        this.waga = waga;
        this.cena = cena;
    }
    public String getProducent() {
        return nazwa;
    }
    public int getCena() {
        return cena;
    }
    public int getWaga() {
        return waga;
    }

    @Override
    public String toString() {
        return nazwa + " " + waga + " " + cena;
    }
}
