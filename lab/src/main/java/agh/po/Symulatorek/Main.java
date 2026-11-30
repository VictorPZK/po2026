package agh.po.Symulatorek;

public class Main {
    public static void main(String[] args) {
        Silnik silnik = new Silnik("Mercedes-22V",100,3000,2500);
        SkrzyniaBiegow skrzynia = new SkrzyniaBiegow("Mercedes-12-corros",15,1000,7);
        Sprzeglo sprzeglo = new Sprzeglo("Mercedes-leftside-W",20,1500);
        Pozycja pozycja = new Pozycja();
        Samochod samochod = new Samochod(silnik,skrzynia, sprzeglo,pozycja);

                System.out.println("\n==> Uruchamianie samochodu...");
                samochod.wlacz();


                System.out.println("\n==> Zmiana biegu na 1...");
                samochod.zmienBieg(1);

                System.out.println("\n==> Zmiana biegu na 2...");
                samochod.zmienBieg(2);

                System.out.println("\n==> Zwiększanie obrotów do 2000...");
                silnik.ustawObroty(2000);

                System.out.println("\n==> Jazda do celu...");
                samochod.jedzDo(new Pozycja(30, 40));


                System.out.println("\n==> Zmiana biegu na 1...");
                samochod.zmienBieg(1);



                System.out.println("\n==> Wyłączanie samochodu...");
                samochod.wylacz();

            }
        }