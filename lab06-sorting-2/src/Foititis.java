public class Foititis {
    private String onoma,eponymo;
    private short Etos;
    private int aM;

    public Foititis(String onoma, String eponymo, int aM, short etos) {
        this.onoma = onoma;
        this.eponymo = eponymo;
        this.aM = aM;
        Etos = etos;
    }

    // Name and surname only; AM and year are set later with the setters
    public Foititis(String onoma, String eponymo) {
        this.onoma = onoma;
        this.eponymo = eponymo;
    }

    public String getOnoma() {
        return onoma;
    }

    public void setOnoma(String onoma) {
        this.onoma = onoma;
    }

    public String getEponymo() {
        return eponymo;
    }

    public void setEponymo(String eponymo) {
        this.eponymo = eponymo;
    }

    public int getaM() {
        return aM;
    }

    public void setaM(int aM) {
        this.aM = aM;
    }

    public void setArMitroou(int aM) {
        this.aM = aM;
    }

    public short getEtos() {
        return Etos;
    }

    public void setEtos(short etos) {
        Etos = etos;
    }

    public void setEtosEisagwgis(short etos) {
        Etos = etos;
    }

    @Override
    public String toString() {
        return "Foititis{" +
                "onoma='" + onoma + '\'' +
                ", eponymo='" + eponymo + '\'' +
                ", aM=" + aM +
                ", Etos=" + Etos +
                '}';
    }
}
