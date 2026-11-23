package agh.po.Symulatorek;

public class Sprzeglo {
    private boolean stanSprzegla;
    public Sprzeglo(String nazwa, int waga , int cena) {
        super(nazwa, waga, cena);
        this.stanSprzegla = false; // Domyślnie sprzęgło jest zwolnione
    }
    public void wcisnij() {
        this.stanSprzegla = true;
        System.out.println("Sprzęgło wciśnięte.");
    }
    public void zwolnij() {
        this.stanSprzegla = false;
        System.out.println("Sprzęgło zwolnione.");
    }
    public boolean isWcisniete() {
        return stanSprzegla;
    }

}
