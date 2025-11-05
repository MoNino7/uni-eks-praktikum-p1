// Konkrete Fabrik 1
public class Weihnachtspaket extends Geschenkpaket {

    @Override
    public Gutschein erzeugeGutschein() {
        // Erzeugt CDGutschein mit Wert 20 €
        return new CDGutschein(20);
    }

    @Override
    public Werbegeschenk erzeugeWerbegeschenk() {
        // Erzeugt Weihnachtsmann
        return new Weihnachtsmann("Weihnachtsmann");
    }
}