package agh.po.Symulatorek;

public class Main {
    public static void main(String[] args) {
        Silnik silnik = new Silnik("Mercedes-22V",100,3000,2500);
        SkrzyniaBiegow skrzynia = new SkrzyniaBiegow("Mercedes-12-corros",15,1000,7);
        Sprzeglo sprzeglo = new Sprzeglo("Mercedes-leftside-W",20,1500);
        Pozycja pozycja = new Pozycja();
        Samochod samochod = new Samochod(silnik,skrzynia, sprzeglo,pozycja);
    }
}