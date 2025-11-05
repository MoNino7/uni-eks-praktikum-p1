public class ReiseTest {

    public static void main(String[] args) {

        // --- Teil d): Konkrete Reise-Objekte erzeugen ---
        System.out.println("--- Erzeuge Reise-Objekte ---");
        Reise mallorca = new Reise("Mallorca", 250);
        Reise newyork = new Reise("New York", 247);
        Reise island = new Reise("Island", 1960);
        System.out.println("Reisen erstellt.\n");

        // --- Teil d): Konkrete ReiseBuchungs-Objekte erzeugen ---
        System.out.println("--- Erzeuge Buchungs-Objekte ---");

        ReiseBuchung buchung1 = new ReiseBuchung(mallorca, 3, false);
        buchung1.setBuchungsNr(1); // Setzen der BuchungsNr laut UML

        ReiseBuchung buchung2 = new ReiseBuchung(newyork, 4, false);
        buchung2.setBuchungsNr(2);

        ReiseBuchung buchung3 = new ReiseBuchung(island, 2, true);
        buchung3.setBuchungsNr(3);

        ReiseBuchung buchung4 = new ReiseBuchung(mallorca, 6, true);
        buchung4.setBuchungsNr(4);
        System.out.println("Buchungen erstellt.\n");


        // --- Teil e): Objekte erzeugen und verbinden ---
        System.out.println("--- Erzeuge Subjekt und Beobachter ---");

        // 1. Das Subjekt (Singleton) holen
        AlleBuchungen buchungsverwaltung = AlleBuchungen.getEinzigesExemplar();

        // 2. Die Beobachter erzeugen
        Beobachter anzahlBeobachter = new AnzahlBuchungen();
        Beobachter umsatzBeobachter = new UmsatzAllerBuchungen();

        // 3. Die Beobachter beim Subjekt anmelden
        buchungsverwaltung.meldeAn(anzahlBeobachter);
        buchungsverwaltung.meldeAn(umsatzBeobachter);
        System.out.println("Beobachter beim Subjekt angemeldet.\n");


        // --- Teil e): Test-Operationen ausführen ---

        System.out.println(">>> TEST: buchung1 hinzufügen...");
        buchungsverwaltung.buchungHinzufuegen(buchung1);
        System.out.println(); // Leere Zeile für bessere Lesbarkeit

        System.out.println(">>> TEST: buchung2 hinzufügen...");
        buchungsverwaltung.buchungHinzufuegen(buchung2);
        System.out.println();

        System.out.println(">>> TEST: buchung3 hinzufügen...");
        buchungsverwaltung.buchungHinzufuegen(buchung3);
        System.out.println();

        System.out.println(">>> TEST: buchung4 hinzufügen...");
        buchungsverwaltung.buchungHinzufuegen(buchung4);
        System.out.println();

        System.out.println(">>> TEST: buchung2 entfernen...");
        buchungsverwaltung.buchungEntfernen(buchung2);
        System.out.println();

        System.out.println(">>> TEST: buchung3 entfernen...");
        buchungsverwaltung.buchungEntfernen(buchung3);
        System.out.println();

        System.out.println("--- Testlauf beendet. ---");
    }
}