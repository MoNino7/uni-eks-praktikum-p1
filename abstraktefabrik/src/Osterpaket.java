// Konkrete Fabrik 2
public class Osterpaket extends Geschenkpaket {

    @Override
    public Gutschein erzeugeGutschein() {
        // Erzeugt CDGutschein mit Wert 15 €
        return new CDGutschein(15);
    }

    @Override
    public Werbegeschenk erzeugeWerbegeschenk() {
        // Erzeugt Osterhase
        return new Osterhase("Osterhase");
    }
}