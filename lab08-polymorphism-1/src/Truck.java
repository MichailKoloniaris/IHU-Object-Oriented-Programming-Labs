public class Truck extends Vehicle {
    private int arAxonon;

    public Truck(String idioktitis, String arKykloforias, int etosKat,
                 SystimaDieythynsis sysdief, Mihani eng, int arAxonon) {
        super(idioktitis, arKykloforias, etosKat, sysdief, eng);
        this.arAxonon = arAxonon;
    }

    @Override
    public void drive() {
        System.out.println("You must be a professional driver. This is a " + arAxonon
                + " axels truck Mr. " + getIdioktitis());
    }

    @Override
    public String eidos() {
        return "Truck";
    }

    public int getArAxonon() {
        return arAxonon;
    }

    public void setArAxonon(int arAxonon) {
        this.arAxonon = arAxonon;
    }

    @Override
    public String toString() {
        return super.toString() + ", " + arAxonon + " άξονες";
    }
}
