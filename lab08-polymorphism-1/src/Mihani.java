public class Mihani {
    private int kyvismos;     // in cubic centimetres (cc)
    private int ippodynami;   // in horsepower (hp)

    public Mihani() {
        this(0, 0);
    }

    public Mihani(int kyvismos, int ippodynami) {
        this.kyvismos = kyvismos;
        this.ippodynami = ippodynami;
    }

    public void leitourgia() {
        System.out.println("Μηχανή: τίθεται σε λειτουργία (" + kyvismos + " cc).");
    }

    public void kinisi() {
        System.out.println("Μηχανή: δίνει κίνηση στους τροχούς (" + ippodynami + " hp).");
    }

    public void svysimo() {
        System.out.println("Μηχανή: σβήνει.");
    }

    public int getKyvismos() {
        return kyvismos;
    }

    public void setKyvismos(int kyvismos) {
        this.kyvismos = kyvismos;
    }

    public int getIppodynami() {
        return ippodynami;
    }

    public void setIppodynami(int ippodynami) {
        this.ippodynami = ippodynami;
    }

    @Override
    public String toString() {
        return kyvismos + " cc, " + ippodynami + " hp";
    }
}
