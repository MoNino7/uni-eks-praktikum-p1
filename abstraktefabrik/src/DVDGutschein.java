// Konkretes Produkt A2
public class DVDGutschein extends Gutschein {

    private Integer wert;

    public DVDGutschein(Integer wert) {
        this.wert = wert;
    }

    @Override
    public Integer getWert() {
        return this.wert;
    }
}