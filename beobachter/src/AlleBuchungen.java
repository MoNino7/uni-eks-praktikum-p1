import java.util.ArrayList;
import java.util.List;

public class AlleBuchungen extends Subjekt{

    private List<ReiseBuchung> alleReiseBuchungen;

    // --- Singleton-Pattern-Implementierung ---
    private static AlleBuchungen einzigesExemplar;

    // 2. Privater Konstruktor, damit niemand "new" aufrufen kann
    private AlleBuchungen() {
        this.alleReiseBuchungen = new ArrayList<>();
    }

    // 3. Öffentliche, statische Methode zum Holen des Exemplars
    public static AlleBuchungen getEinzigesExemplar() {
        if (einzigesExemplar == null) {
            einzigesExemplar = new AlleBuchungen();
        }
        return einzigesExemplar;
    }

    // Methode zum Hinzufügen
    public void buchungHinzufuegen(ReiseBuchung neueBuchung) {
        this.alleReiseBuchungen.add(neueBuchung);
        benachrichtige();
    }

    // Methode zum Entfernen
    public void buchungEntfernen(ReiseBuchung entfernteBuchung) {
        this.alleReiseBuchungen.remove(entfernteBuchung);
        benachrichtige();
    }

    // Getter für die Beobachter (Pull-Prinzip)
    public List<ReiseBuchung> getAlleReiseBuchungen() {
        // Wir geben eine Kopie zurück, damit der Beobachter
        // die Originalliste nicht versehentlich ändert.
        return new ArrayList<>(this.alleReiseBuchungen);
    }
}