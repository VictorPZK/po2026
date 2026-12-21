package agh.po.Symulatorek;

public class Sprzeglo extends Komponent {
    private boolean wcisniete = false;

    public Sprzeglo(String nazwa, int waga, int cena) {
        super(nazwa, waga, cena);
    }

    public void wcisnij() {
        wcisniete = true;
    }

    public void zwolnij() {
        wcisniete = false;
    }

    public boolean isWcisniete() {
        return wcisniete;
    }
}
