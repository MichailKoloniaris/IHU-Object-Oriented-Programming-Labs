public class Motorcycle extends Vehicle {
    private boolean kalathi;   // whether it has a sidecar

    public Motorcycle(String idioktitis, String arKykloforias, int etosKat,
                      SystimaDieythynsis sysdief, Mihani eng, boolean kalathi) {
        super(idioktitis, arKykloforias, etosKat, sysdief, eng);
        this.kalathi = kalathi;
    }

    @Override
    public void drive() {
        System.out.println("Your car driving license is not enough. You need a special license dear "
                + getIdioktitis());
    }

    @Override
    public String eidos() {
        return "Motorcycle";
    }

    public boolean isKalathi() {
        return kalathi;
    }

    public void setKalathi(boolean kalathi) {
        this.kalathi = kalathi;
    }

    @Override
    public String toString() {
        return super.toString() + (kalathi ? ", με καλάθι" : ", χωρίς καλάθι");
    }
}
