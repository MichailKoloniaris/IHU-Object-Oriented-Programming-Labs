public class Car extends Vehicle {
    private int arThyron;

    public Car(String idioktitis, String arKykloforias, int etosKat,
               SystimaDieythynsis sysdief, Mihani eng, int arThyron) {
        super(idioktitis, arKykloforias, etosKat, sysdief, eng);
        this.arThyron = arThyron;
    }

    @Override
    public void drive() {
        System.out.println("You need a car driving license dear " + getIdioktitis());
    }

    @Override
    public String eidos() {
        return "Car";
    }

    public int getArThyron() {
        return arThyron;
    }

    public void setArThyron(int arThyron) {
        this.arThyron = arThyron;
    }

    @Override
    public String toString() {
        return super.toString() + ", " + arThyron + " πόρτες";
    }
}
