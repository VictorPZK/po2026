package agh.po.Symulatorek;
public class Komponent {
    private String nazwa;
    private int waga;
    private int cena;
    public Komponent(String nazwa, int waga, int cena) {
        setNazwa(nazwa);
        setWaga(waga);
        setCena(cena);
    }

    // Dane komponentu można zmieniać także w trakcie symulacji -
    // każdy setter sprawdza poprawność tak samo jak konstruktor.

    public final void setNazwa(String nazwa) {
        if (nazwa == null || nazwa.isBlank()) {
            throw new IllegalArgumentException("Nazwa komponentu nie może być pusta.");
        }
        this.nazwa = nazwa.trim();
    }

    public final void setWaga(int waga) {
        if (waga <= 0) {
            throw new IllegalArgumentException("Masa komponentu musi być większa od 0 (podano " + waga + ").");
        }
        this.waga = waga;
    }

    public final void setCena(int cena) {
        if (cena < 0) {
            throw new IllegalArgumentException("Cena komponentu nie może być ujemna (podano " + cena + ").");
        }
        this.cena = cena;
    }

    public String getNazwa() {
        return nazwa;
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
