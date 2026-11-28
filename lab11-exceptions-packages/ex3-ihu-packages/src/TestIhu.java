// Exercise 2 had the three classes directly in package "ihu".
// Exercise 3 moves each one into its own sub-package: ihu.Engineering, ihu.Health, ihu.Economy.
import ihu.Engineering.Informatics;
import ihu.Health.Nursing;
import ihu.Economy.Accounting;

public class TestIhu {
    public static void main(String[] args) {
        Informatics inf = new Informatics();
        Nursing nur = new Nursing();
        Accounting acc = new Accounting();

        System.out.println(inf);
        System.out.println(nur);
        System.out.println(acc);
    }
}
