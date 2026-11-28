// The Vehicle class from lab 7, now abstract: no Vehicle objects are created,
// only objects of the subclasses Car, Truck and Motorcycle
public abstract class Vehicle {
    private String idioktitis;
    private String arKykloforias;
    private int etosKat;
    private SystimaDieythynsis sysdief;
    private Mihani eng;

    public Vehicle(String idioktitis, String arKykloforias, int etosKat,
                   SystimaDieythynsis sysdief, Mihani eng) {
        this.idioktitis = idioktitis;
        this.arKykloforias = arKykloforias;
        this.etosKat = etosKat;
        this.sysdief = sysdief;
        this.eng = eng;
    }

    // The same for every vehicle, so it is defined only here
    public void transferOwnership(String neosIdioktitis) {
        System.out.println("Ownership is transferred from " + idioktitis + " to " + neosIdioktitis);
        idioktitis = neosIdioktitis;
    }

    // Different for each kind of vehicle
    public abstract void drive();

    // The kind of vehicle, used when displaying its details
    public abstract String eidos();

    public void vazeiEmpros() {
        sysdief.vazeiEmpros();
        eng.leitourgia();
    }

    public void svynei() {
        sysdief.svynei();
        eng.svysimo();
    }

    public String getIdioktitis() {
        return idioktitis;
    }

    public void setIdioktitis(String idioktitis) {
        this.idioktitis = idioktitis;
    }

    public String getArKykloforias() {
        return arKykloforias;
    }

    public void setArKykloforias(String arKykloforias) {
        this.arKykloforias = arKykloforias;
    }

    public int getEtosKat() {
        return etosKat;
    }

    public void setEtosKat(int etosKat) {
        this.etosKat = etosKat;
    }

    public SystimaDieythynsis getSysdief() {
        return sysdief;
    }

    public void setSysdief(SystimaDieythynsis sysdief) {
        this.sysdief = sysdief;
    }

    public Mihani getEng() {
        return eng;
    }

    public void setEng(Mihani eng) {
        this.eng = eng;
    }

    @Override
    public String toString() {
        return String.format("%-10s %-9s %-24s %d  %s",
                eidos(), arKykloforias, idioktitis, etosKat, eng);
    }
}
