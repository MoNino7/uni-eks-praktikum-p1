// Konkretes Produkt A1
public class CDGutschein extends Gutschein {

    private Integer wert;

    public CDGutschein(Integer wert) {
        this.wert = wert;
    }

    @Override
    public Integer getWert() {
        return this.wert;
    }
}