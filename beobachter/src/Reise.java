public class Reise {

    private Integer preisProReisenden;
    private String reiseZiel;

    // Konstruktor
    public Reise(String reiseZiel, Integer preisProReisenden) {
        this.reiseZiel = reiseZiel;
        this.preisProReisenden = preisProReisenden;
    }

    // Getter und Setter
    public Integer getPreisProReisenden() {
        return preisProReisenden;
    }

    public void setPreisProReisenden(Integer preisProReisenden) {
        this.preisProReisenden = preisProReisenden;
    }

    public String getReiseZiel() {
        return reiseZiel;
    }

    public void setReiseZiel(String reiseZiel) {
        this.reiseZiel = reiseZiel;
    }
}