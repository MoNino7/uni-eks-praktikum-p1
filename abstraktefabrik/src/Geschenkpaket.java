// Die abstrakte Fabrik
public abstract class Geschenkpaket {

    // Diese Methoden MÜSSEN von den konkreten Fabriken implementiert werden
    public abstract Gutschein erzeugeGutschein();
    public abstract Werbegeschenk erzeugeWerbegeschenk();
}