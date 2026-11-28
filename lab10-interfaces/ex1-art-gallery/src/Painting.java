public class Painting implements ProsPolisi {
    private String perigrafi;
    private int timi;            // in cents
    private String texnotropia;  // e.g. oil, watercolour

    public Painting() {
        this("", 0, "");
    }

    public Painting(String perigrafi, int timi, String texnotropia) {
        this.perigrafi = perigrafi;
        this.timi = timi;
        this.texnotropia = texnotropia;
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

    public String getTexnotropia() {
        return texnotropia;
    }

    public void setTexnotropia(String texnotropia) {
        this.texnotropia = texnotropia;
    }

    @Override
    public String toString() {
        return "Painting{" +
                "perigrafi='" + perigrafi + '\'' +
                ", timi=" + timi +
                ", texnotropia='" + texnotropia + '\'' +
                '}';
    }
}
