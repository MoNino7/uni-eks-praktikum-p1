public class ReiseBuchung {

    // Attribute laut UML
    private Integer anzahlReisende;
    private Boolean bezahlt;
    private Integer buchungsNr;

    // Assoziation "gebuchteReise"
    private Reise gebuchteReise;

    // Konstruktor
    public ReiseBuchung(Reise gebuchteReise, Integer anzahlReisende, Boolean bezahlt) {
        this.gebuchteReise = gebuchteReise;
        this.anzahlReisende = anzahlReisende;
        this.bezahlt = bezahlt;
    }

    // --- Getter und Setter laut UML ---

    public Integer getAnzahlReisende() {
        return anzahlReisende;
    }

    public void setAnzahlReisende(Integer anzahlReisende) {
        this.anzahlReisende = anzahlReisende;
    }

    public Boolean isBezahlt() {
        return bezahlt;
    }

    public void setBezahlt(Boolean bezahlt) {
        this.bezahlt = bezahlt;
    }

    public Integer getBuchungsNr() {
        return buchungsNr;
    }

    public void setBuchungsNr(Integer buchungsNr) {
        this.buchungsNr = buchungsNr;
    }

    public Reise getGebuchteReise() {
        return gebuchteReise;
    }

    public void setGebuchteReise(Reise gebuchteReise) {
        this.gebuchteReise = gebuchteReise;
    }
}