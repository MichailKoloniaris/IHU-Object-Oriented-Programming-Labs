public class Photograph implements ProsPolisi {
    private String perigrafi;
    private int timi;          // in cents
    private boolean egxromi;   // colour or black & white

    public Photograph() {
        this("", 0, false);
    }

    public Photograph(String perigrafi, int timi, boolean egxromi) {
        this.perigrafi = perigrafi;
        this.timi = timi;
        this.egxromi = egxromi;
    }

    @Override
    public String getPerigrafi() {
        return perigrafi;
    }

    @Override
    public int getTimiKatalogou() {
        return timi;
    }

    @Override
    public int getElaxistiTimi(double pososto) {
        return (int) (timi * pososto / 100);
    }

    public void setPerigrafi(String perigrafi) {
        this.perigrafi = perigrafi;
    }

    public int getTimi() {
        return timi;
    }

    public void setTimi(int timi) {
        this.timi = timi;
    }

    public boolean isEgxromi() {
        return egxromi;
    }

    public void setEgxromi(boolean egxromi) {
        this.egxromi = egxromi;
    }

    @Override
    public String toString() {
        return "Photograph{" +
                "perigrafi='" + perigrafi + '\'' +
                ", timi=" + timi +
                ", egxromi=" + egxromi +
                '}';
    }
}
