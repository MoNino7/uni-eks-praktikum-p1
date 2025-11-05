// Konkretes Produkt B1
public class Weihnachtsmann extends Werbegeschenk {

    private String art;

    public Weihnachtsmann(String art) {
        this.art = art;
    }

    @Override
    public String getArt() {
        return this.art;
    }
}