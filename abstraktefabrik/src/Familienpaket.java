// Konkrete Fabrik 3
public class Familienpaket extends Geschenkpaket {

    @Override
    public Gutschein erzeugeGutschein() {
        // Erzeugt DVDGutschein mit Wert 25 €
        return new DVDGutschein(25);
    }

    @Override
    public Werbegeschenk erzeugeWerbegeschenk() {
        // Erzeugt Fußball
        return new Fußball("Fußball");
    }
}