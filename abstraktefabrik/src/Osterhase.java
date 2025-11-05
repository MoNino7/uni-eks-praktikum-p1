// Konkretes Produkt B1
public class Osterhase extends Werbegeschenk {

    private String art;

    public Osterhase(String art) {
        this.art = art;
    }

    @Override
    public String getArt() {
        return this.art;
    }
}