// Purchase and delivery of one work of art
public class AgoraParadosi implements Asfalismeno {
    private ProsPolisi ergo;      // the work of art to be delivered
    private boolean eythrausto;
    private int posoAsfalisis;    // in cents, 1/10 of the work's price
    private int ogkos;            // in cubic cm
    private int varos;            // in grams

    public AgoraParadosi(ProsPolisi ergo, boolean eythrausto, int ogkos, int varos) {
        this.ergo = ergo;
        this.eythrausto = eythrausto;
        this.ogkos = ogkos;
        this.varos = varos;
        this.posoAsfalisis = ergo.getTimiKatalogou() / 10;
    }

    @Override
    public int getPosoAsfalisis() {
        return posoAsfalisis;
    }

    @Override
    public int getVaros() {
        return varos;
    }

    @Override
    public boolean isEythrausto() {
        return eythrausto;
    }

    public ProsPolisi getErgo() {
        return ergo;
    }

    // Changing the work also updates the insurance amount
    public void setErgo(ProsPolisi ergo) {
        this.ergo = ergo;
        this.posoAsfalisis = ergo.getTimiKatalogou() / 10;
    }

    public void setEythrausto(boolean eythrausto) {
        this.eythrausto = eythrausto;
    }

    public int getOgkos() {
        return ogkos;
    }

    public void setOgkos(int ogkos) {
        this.ogkos = ogkos;
    }

    public void setVaros(int varos) {
        this.varos = varos;
    }

    @Override
    public String toString() {
        return "AgoraParadosi{" +
                "ergo=" + ergo +
                ", eythrausto=" + eythrausto +
                ", posoAsfalisis=" + posoAsfalisis +
                ", ogkos=" + ogkos +
                ", varos=" + varos +
                '}';
    }
}
