// A supervisor "is a" salaried employee with an extra position allowance
public class Proistamenos extends Misthotos {
    public static final double EPIDOMA_PROISTAMENOU = 0.10;   // on total earnings

    public Proistamenos() {
        super();
    }

    public Proistamenos(String onoma, int arMitroou, String eidikotita, String dieythynsi,
                        int tekna, int etiProypiresias) {
        super(onoma, arMitroou, eidikotita, dieythynsi, tekna, etiProypiresias);
    }

    @Override
    public double apodoxes() {
        double synolo = super.apodoxes();
        return synolo + synolo * EPIDOMA_PROISTAMENOU;
    }

    @Override
    public String toString() {
        return "Προϊστάμενος: " + stoixeia();
    }
}
