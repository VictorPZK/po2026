package agh.po.Symulatorek;

public class Main {
    public static void main(String[] args) throws Exception {
        Silnik silnik = new Silnik("Mercedes-22V", 100, 3000, 2500);
        SkrzyniaBiegow skrzynia = new SkrzyniaBiegow("Mercedes-12-corros", 15, 1000, 7);
        Sprzeglo sprzeglo = new Sprzeglo("Mercedes-leftside-W", 20, 1500);
        Samochod samochod = new Samochod("Mercedes", "KR 12345", silnik, skrzynia, sprzeglo, new Pozycja());

        samochod.wlacz();
        System.out.println("Włączono " + samochod + ", obroty: " + silnik.getObroty());

        try {
            samochod.zwiekszBieg(); // sprzęgło nie jest wciśnięte
        } catch (SkrzyniaException e) {
            System.out.println("Błąd: " + e.getMessage());
        }

        samochod.wcisnijSprzeglo();
        samochod.zwiekszBieg();
        samochod.zwolnijSprzeglo();
        System.out.printf("Bieg: %d, prędkość: %.1f km/h%n", skrzynia.getAktualnyBieg(), samochod.getPredkosc());

        // Samochód jedzie we własnym wątku, a tu tylko wypisujemy jego pozycję przez 2 sekundy.
        samochod.jedzDo(new Pozycja(30, 40));
        for (int i = 0; i < 10; i++) {
            Thread.sleep(200);
            System.out.println("Pozycja: " + samochod.getPozycja());
        }
    }
}
