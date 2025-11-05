import java.util.ArrayList;
import java.util.List;

/**
 * Die abstrakte Klasse Subjekt (das "Beobachtete").
 * Sie implementiert die Verwaltung der Beobachter.
 */
public abstract class Subjekt {

    // Eine Liste für alle registrierten Beobachter
    private List<Beobachter> beobachterListe = new ArrayList<>();

    /**
     * Registriert einen neuen Beobachter.
     * @param beobachter Der Beobachter, der angemeldet wird.
     */
    public void meldeAn(Beobachter beobachter) {
        this.beobachterListe.add(beobachter);
    }

    /**
     * Entfernt einen Beobachter von der Liste.
     * @param beobachter Der Beobachter, der abgemeldet wird.
     */
    public void meldeAb(Beobachter beobachter) {
        this.beobachterListe.remove(beobachter);
    }

    /**
     * Benachrichtigt ALLE angemeldeten Beobachter,
     * indem ihre 'aktualisiere()'-Methode aufgerufen wird.
     */
    public void benachrichtige() {
        for (Beobachter b : this.beobachterListe) {
            b.aktualisiere();
        }
    }
}