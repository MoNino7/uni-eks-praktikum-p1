// Konkretes Produkt B1
public class Fußball extends Werbegeschenk {

    private String art;

    public Fußball(String art) {
        this.art = art;
    }

    @Override
    public String getArt() {
        return this.art;
    }
}