public class Bird implements iBird {
    private int age;
    private double weight;

    public Bird(int age, double weight) {
        setAge(age);
        setWeight(weight);
    }

    public void chirp() {
        System.out.println("chirp...");
    }

    @Override
    public void fly() {
        System.out.println("fly high");
    }

    @Override
    public int getAge() {
        return age;
    }

    // Age and weight must be positive
    public void setAge(int age) {
        this.age = age > 0 ? age : 1;
    }

    @Override
    public double getWeight() {
        return weight;
    }

    public void setWeight(double weight) {
        this.weight = weight > 0 ? weight : 1;
    }

    @Override
    public String toString() {
        return "Bird{" +
                "age=" + age +
                ", weight=" + weight +
                '}';
    }
}
