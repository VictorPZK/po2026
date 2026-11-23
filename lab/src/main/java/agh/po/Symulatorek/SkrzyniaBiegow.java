package agh.po.Symulatorek;



public class SkrzyniaBiegow extends Komponent {
    private int aktualnyBieg;
    private int iloscBiegow;

    public SkrzyniaBiegow(String nazwa, int waga, int cena , int iloscBiegow) {
        super(nazwa, waga, cena);
        this.iloscBiegow = iloscBiegow;
        this.aktualnyBieg = 0; // 0 oznacza bieg neutralny (luz)
    }
    public void zwiekszBieg() {
        if (aktualnyBieg < iloscBiegow) {
            aktualnyBieg++;
            System.out.println("Zmieniono bieg na: " + aktualnyBieg);
        } else {
            System.out.println("Osiągnięto maksymalny bieg.");
        }
    }
    public void zmniejszBieg() {
        if (aktualnyBieg > 0) {
            aktualnyBieg--;
            System.out.println("Zmieniono bieg na: " + aktualnyBieg);
        } else {
            System.out.println("Jesteś na biegu neutralnym (0).");
        }
    }
    public void setAktualnyBieg(int bieg) {
        if (bieg >= 0 && bieg <= iloscBiegow) {
            this.aktualnyBieg = bieg;
        }
    }
    public int getAktualnyBieg() {
        return aktualnyBieg;
    }

}
