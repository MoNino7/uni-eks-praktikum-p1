import java.util.List;

/**
 * Dieser Beobachter implementiert das Interface Beobachter.
 * Er berechnet den Gesamtumsatz aller aktuellen Buchungen.
 */
public class UmsatzAllerBuchungen implements Beobachter {

    @Override
    public void aktualisiere() {
        // 1. Hole das Subjekt (das Singleton)
        AlleBuchungen subjekt = AlleBuchungen.getEinzigesExemplar();

        // 2. Hole die Daten vom Subjekt (mit dem Getter)
        List<ReiseBuchung> aktuelleBuchungen = subjekt.getAlleReiseBuchungen();

        // 3. Berechne den Gesamtumsatz
        Integer gesamtUmsatz = 0;

        for (ReiseBuchung buchung : aktuelleBuchungen) {
            // Umsatz pro Buchung = Anzahl Reisende * Preis pro Reisenden
            Integer anzahl = buchung.getAnzahlReisende();
            Integer preis = buchung.getGebuchteReise().getPreisProReisenden();

            gesamtUmsatz += anzahl * preis;
        }

        System.out.println("--- Beobachter: UmsatzAllerBuchungen ---");
        System.out.println("Der Umsatz aller aktuellen Buchungen beträgt: " + gesamtUmsatz + " €");
        System.out.println("------------------------------------------");
    }
}