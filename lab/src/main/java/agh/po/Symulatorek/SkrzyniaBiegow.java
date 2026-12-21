package agh.po.Symulatorek;

public class SkrzyniaBiegow extends Komponent {
    private int iloscBiegow;
    private int aktualnyBieg = 0; // 0 = luz
    private Sprzeglo sprzeglo;    // ustawia je Samochod w swoim konstruktorze

    public SkrzyniaBiegow(String nazwa, int waga, int cena, int iloscBiegow) {
        super(nazwa, waga, cena);
        this.iloscBiegow = iloscBiegow;
    }

    public void setSprzeglo(Sprzeglo sprzeglo) {
        this.sprzeglo = sprzeglo;
    }

    // Bieg można zmienić tylko przy wciśniętym sprzęgle.
    private void sprawdzSprzeglo() throws SkrzyniaException {
        if (sprzeglo == null || !sprzeglo.isWcisniete()) {
            throw new SkrzyniaException("Najpierw wciśnij sprzęgło!");
        }
    }

    public void zwiekszBieg() throws SkrzyniaException {
        sprawdzSprzeglo();
        if (aktualnyBieg == iloscBiegow) {
            throw new SkrzyniaException("To już najwyższy bieg.");
        }
        aktualnyBieg++;
    }

    public void zmniejszBieg() throws SkrzyniaException {
        sprawdzSprzeglo();
        if (aktualnyBieg == 0) {
            throw new SkrzyniaException("Skrzynia jest już na luzie.");
        }
        aktualnyBieg--;
    }

    // Im wyższy bieg, tym większe przełożenie. Na luzie wychodzi 0, więc auto stoi.
    public double getPrzelozenie() {
        return aktualnyBieg * 0.05;
    }

    public void setIloscBiegow(int iloscBiegow) {
        if (iloscBiegow < 1 || iloscBiegow > 10) {
            throw new IllegalArgumentException("Liczba biegów musi być od 1 do 10.");
        }
        this.iloscBiegow = iloscBiegow;
        aktualnyBieg = Math.min(aktualnyBieg, iloscBiegow);
    }

    public int getIloscBiegow() {
        return iloscBiegow;
    }

    public int getAktualnyBieg() {
        return aktualnyBieg;
    }
}
