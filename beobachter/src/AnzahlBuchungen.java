import java.util.List;

/**
 * Dieser Beobachter implementiert das Interface Beobachter.
 * Er ermittelt die Anzahl der Buchungen (gesamt, bezahlt, unbezahlt).
 */
public class AnzahlBuchungen implements Beobachter {

    @Override
    public void aktualisiere() {
        // 1. Hole das Subjekt (das Singleton)
        AlleBuchungen subjekt = AlleBuchungen.getEinzigesExemplar();

        // 2. Hole die Daten vom Subjekt
        List<ReiseBuchung> aktuelleBuchungen = subjekt.getAlleReiseBuchungen();

        // 3. Berechne die Werte laut Aufgabenstellung
        int gesamtAnzahl = aktuelleBuchungen.size();
        int anzahlBezahlt = 0;

        for (ReiseBuchung buchung : aktuelleBuchungen) {
            if (buchung.isBezahlt()) {
                anzahlBezahlt++;
            }
        }

        int anzahlUnbezahlt = gesamtAnzahl - anzahlBezahlt;

        System.out.println("--- Beobachter: AnzahlBuchungen ---");
        System.out.println("Gesamtzahl Buchungen: " + gesamtAnzahl);
        System.out.println("Anzahl bezahlt: " + anzahlBezahlt);
        System.out.println("Anzahl unbezahlt: " + anzahlUnbezahlt);
        System.out.println("-------------------------------------");
    }
}