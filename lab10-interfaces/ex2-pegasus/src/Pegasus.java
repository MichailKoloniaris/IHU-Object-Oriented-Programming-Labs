// Pegasus is mainly a horse (extends Horse) that can also fly (implements iBird).
// It can gallop, whinny and fly, but it does not chirp.
public class Pegasus extends Horse implements iBird {

    public Pegasus(int age, double weight) {
        super(age, weight);
    }

    @Override
    public void fly() {
        System.out.println("fly high");
    }

    @Override
    public String toString() {
        return "Pegasus{" +
                "age=" + getAge() +
                ", weight=" + getWeight() +
                '}';
    }
}
