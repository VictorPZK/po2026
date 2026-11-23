package agh.po.Symulatorek;

public class Samochod {
    private Silnik silnik;
    private SkrzyniaBiegow skrzynia;
    private Sprzeglo sprzeglo;
    private Pozycja pozycja;
    private boolean stanWlaczenia;
    public Samochod(Silnik silnik, SkrzyniaBiegow skrzynia, Sprzeglo sprzeglo, Pozycja pozycja) {
        this.silnik = silnik;
        this.skrzynia = skrzynia;
        this.sprzeglo = sprzeglo;
        this.pozycja = pozycja;
        this.stanWlaczenia = false;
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
            this.skrzynia.setAktualnyBieg(0); // Ustawienie biegu na neutralny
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

        sprzeglo.wcisnij();
        if (bieg > skrzynia.getAktualnyBieg()) {
            skrzynia.zwiekszBieg();
        } else if (bieg < skrzynia.getAktualnyBieg()) {
            skrzynia.zmniejszBieg();
        }

        sprzeglo.zwolnij();
    }
}
