package agh.po.Symulatorek;

import java.util.List;
import java.util.concurrent.CopyOnWriteArrayList;

// Każdy samochód jest osobnym wątkiem, więc kilka może jechać jednocześnie.
public class Samochod extends Thread {
    // Stała ze wzoru na prędkość: obwód koła (2 m) * 60 min / 1000 m, wynik w km/h.
    public static final double A = 0.12;

    private String nazwa;
    private String nrRejestracyjny;
    private Silnik silnik;
    private SkrzyniaBiegow skrzynia;
    private Sprzeglo sprzeglo;
    private Pozycja pozycja;
    // volatile: cel ustawia wątek okna, a czyta wątek samochodu, i musi widzieć nową wartość
    private volatile Pozycja cel;

    // Zwykła ArrayList zgłosiłaby błąd, gdyby okno wypisało się z listy w trakcie powiadamiania.
    private final List<SamochodListener> listeners = new CopyOnWriteArrayList<>();

    public Samochod(String nazwa, String nrRejestracyjny, Silnik silnik, SkrzyniaBiegow skrzynia,
                    Sprzeglo sprzeglo, Pozycja pozycja) {
        this.nazwa = nazwa;
        this.nrRejestracyjny = nrRejestracyjny;
        this.silnik = silnik;
        this.skrzynia = skrzynia;
        this.sprzeglo = sprzeglo;
        this.pozycja = pozycja;
        skrzynia.setSprzeglo(sprzeglo); // skrzynia musi znać sprzęgło, żeby je sprawdzać

        setDaemon(true); // wątek nie blokuje zamknięcia programu
        start();
    }

    // ---------- jazda ----------

    public void jedzDo(Pozycja cel) {
        this.cel = cel;
    }

    // Pętla wątku: co 0,1 s jeden mały krok w stronę celu.
    @Override
    public void run() {
        while (true) {
            Pozycja docelowa = cel;
            if (docelowa != null && !pozycja.rowna(docelowa)) {
                pozycja.przemiesc(0.1, getPredkosc(), docelowa);
                notifyListeners();
            }
            try {
                Thread.sleep(100);
            } catch (InterruptedException e) {
                return; // interrupt() kończy wątek (gdy samochód zostanie usunięty)
            }
        }
    }

    // Prędkość w km/h: V = obroty * przełożenie * A
    public double getPredkosc() {
        if (sprzeglo.isWcisniete()) {
            return 0; // wciśnięte sprzęgło odłącza silnik od kół
        }
        return silnik.getObroty() * skrzynia.getPrzelozenie() * A;
    }

    // ---------- obserwatorzy ----------

    public void addListener(SamochodListener l) {
        listeners.add(l);
    }

    public void removeListener(SamochodListener l) {
        listeners.remove(l);
    }

    private void notifyListeners() {
        for (SamochodListener l : listeners) {
            l.update();
        }
    }

    // ---------- sterowanie: po każdej zmianie powiadamiamy obserwatorów ----------

    public void wlacz() {
        silnik.uruchom();
        notifyListeners();
    }

    public void wylacz() {
        silnik.zatrzymaj();
        notifyListeners();
    }

    public void zwiekszBieg() throws SkrzyniaException {
        skrzynia.zwiekszBieg();
        notifyListeners();
    }

    public void zmniejszBieg() throws SkrzyniaException {
        skrzynia.zmniejszBieg();
        notifyListeners();
    }

    public void dodajGazu() {
        silnik.zwiekszObroty();
        notifyListeners();
    }

    public void ujmijGazu() {
        silnik.zmniejszObroty();
        notifyListeners();
    }

    public void wcisnijSprzeglo() {
        sprzeglo.wcisnij();
        notifyListeners();
    }

    public void zwolnijSprzeglo() {
        sprzeglo.zwolnij();
        notifyListeners();
    }

    public void zmienDane(String nazwa, String nrRejestracyjny, int iloscBiegow, int maxObroty) {
        skrzynia.setIloscBiegow(iloscBiegow);
        silnik.setMaxObroty(maxObroty);
        this.nazwa = nazwa;
        this.nrRejestracyjny = nrRejestracyjny;
        notifyListeners();
    }

    // ---------- gettery ----------

    public boolean isWlaczony() {
        return silnik.getObroty() > 0;
    }

    public int getWaga() {
        return silnik.getWaga() + skrzynia.getWaga() + sprzeglo.getWaga();
    }

    public int getCena() {
        return silnik.getCena() + skrzynia.getCena() + sprzeglo.getCena();
    }

    public String getNazwa() {
        return nazwa;
    }

    public String getNrRejestracyjny() {
        return nrRejestracyjny;
    }

    public Silnik getSilnik() {
        return silnik;
    }

    public SkrzyniaBiegow getSkrzynia() {
        return skrzynia;
    }

    public Sprzeglo getSprzeglo() {
        return sprzeglo;
    }

    public Pozycja getPozycja() {
        return pozycja;
    }

    public Pozycja getCel() {
        return cel;
    }

    @Override
    public String toString() {
        return nazwa + " (" + nrRejestracyjny + ")";
    }
}
