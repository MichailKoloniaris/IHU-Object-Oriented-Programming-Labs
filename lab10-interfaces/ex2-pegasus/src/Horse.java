public class Horse {
    private int age;
    private double weight;

    public Horse(int age, double weight) {
        setAge(age);
        setWeight(weight);
    }

    public void whinny() {
        System.out.println("whinny");
    }

    public void gallop() {
        System.out.println("travel fast");
    }

    public int getAge() {
        return age;
    }

    // Age and weight must be positive
    public void setAge(int age) {
        this.age = age > 0 ? age : 1;
    }

    public double getWeight() {
        return weight;
    }

    public void setWeight(double weight) {
        this.weight = weight > 0 ? weight : 1;
    }

    @Override
    public String toString() {
        return "Horse{" +
                "age=" + age +
                ", weight=" + weight +
                '}';
    }
}
