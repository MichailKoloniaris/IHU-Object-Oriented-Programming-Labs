public class Oromisthios extends Ypallilos {
    public static final double AMOIVI_ORAS = 7;
    public static final double EPIDOMA_PARAGOGIKOTITAS = 0.06;

    private int ores;

    public Oromisthios() {
        super();
    }

    public Oromisthios(String onoma, int arMitroou, String eidikotita, String dieythynsi, int ores) {
        super(onoma, arMitroou, eidikotita, dieythynsi);
        this.ores = ores;
    }

    // Hours x 7 €, plus a 6% productivity bonus on the total
    @Override
    public double apodoxes() {
        double amoivi = ores * AMOIVI_ORAS;
        return amoivi + amoivi * EPIDOMA_PARAGOGIKOTITAS;
    }

    public int getOres() {
        return ores;
    }

    public void setOres(int ores) {
        this.ores = ores;
    }

    @Override
    public String toString() {
        return String.format("Ωρομίσθιος:   %s, %d ώρες, αποδοχές %.2f €",
                super.toString(), ores, apodoxes());
    }
}
