public class Misthotos extends Ypallilos {
    public static final double VASIKOS = 700;
    public static final double EPIDOMA_TEKNOU = 0.05;   // per child, on the base salary
    public static final double XRONOEPIDOMA = 0.10;     // per 3 years of service, on the base salary

    private int tekna;
    private int etiProypiresias;

    public Misthotos() {
        super();
    }

    public Misthotos(String onoma, int arMitroou, String eidikotita, String dieythynsi,
                     int tekna, int etiProypiresias) {
        super(onoma, arMitroou, eidikotita, dieythynsi);
        this.tekna = tekna;
        this.etiProypiresias = etiProypiresias;
    }

    // Base + 5% per child + 10% per completed 3 years of service
    @Override
    public double apodoxes() {
        int trieties = etiProypiresias / 3;
        return VASIKOS
                + VASIKOS * EPIDOMA_TEKNOU * tekna
                + VASIKOS * XRONOEPIDOMA * trieties;
    }

    public int getTekna() {
        return tekna;
    }

    public void setTekna(int tekna) {
        this.tekna = tekna;
    }

    public int getEtiProypiresias() {
        return etiProypiresias;
    }

    public void setEtiProypiresias(int etiProypiresias) {
        this.etiProypiresias = etiProypiresias;
    }

    // The details without the title, so Proistamenos can reuse them
    protected String stoixeia() {
        return String.format("%s, %d παιδιά, %d έτη προϋπηρεσίας, αποδοχές %.2f €",
                super.toString(), tekna, etiProypiresias, apodoxes());
    }

    @Override
    public String toString() {
        return "Μισθωτός:     " + stoixeia();
    }
}
