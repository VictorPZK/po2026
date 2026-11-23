package agh.po.Symulatorek;
public class Komponent {
    private String nazwa;
    private int waga;
    private int cena;
    public Komponent(String nazwa, int waga, int cena) {
        this.nazwa = nazwa;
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