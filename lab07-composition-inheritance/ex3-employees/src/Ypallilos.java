// Root of the hierarchy: the details every employee has
public class Ypallilos {
    private String onoma;
    private int arMitroou;
    private String eidikotita;
    private String dieythynsi;

    public Ypallilos() {
        this("", 0, "", "");
    }

    public Ypallilos(String onoma, int arMitroou, String eidikotita, String dieythynsi) {
        this.onoma = onoma;
        this.arMitroou = arMitroou;
        this.eidikotita = eidikotita;
        this.dieythynsi = dieythynsi;
    }

    // A generic employee has no pay rule; each subclass defines its own
    public double apodoxes() {
        return 0;
    }

    public String getOnoma() {
        return onoma;
    }

    public void setOnoma(String onoma) {
        this.onoma = onoma;
    }

    public int getArMitroou() {
        return arMitroou;
    }

    public void setArMitroou(int arMitroou) {
        this.arMitroou = arMitroou;
    }

    public String getEidikotita() {
        return eidikotita;
    }

    public void setEidikotita(String eidikotita) {
        this.eidikotita = eidikotita;
    }

    public String getDieythynsi() {
        return dieythynsi;
    }

    public void setDieythynsi(String dieythynsi) {
        this.dieythynsi = dieythynsi;
    }

    @Override
    public String toString() {
        return "ΑΜ " + arMitroou + ", " + onoma + ", " + eidikotita + ", " + dieythynsi;
    }
}
