public class TestEmployee {

    // Sets the child number, asking for a new value while it is negative
    public static void setChildNoSafe(Employee e, int childNo) {
        while (true) {
            try {
                e.setChildNo(childNo);
                return;
            } catch (IllegalArgumentException ex) {
                System.out.println(ex.getMessage());
                System.out.print("Give a new child number for " + e.getName() + ": ");
                childNo = UserInput.getInteger();
            }
        }
    }

    public static void main(String[] args) {
        Employee e1 = new Employee("Nikos Georgiou", "15/04/1990", 8.5, 2);
        Employee e2 = new Employee("Maria Dimou", "35/13/1995", 9.0, 0);   // wrong birth date
        Employee e3 = new Employee();
        e3.setName("Kostas Pappas");
        e3.setHourlyWage(7.5);
        setChildNoSafe(e3, -1);                                               // negative, asks again

        for (int m = 1; m <= 12; m++) {
            e1.setWorkingHours(m, 160);
            e2.setWorkingHours(m, 150);
            e3.setWorkingHours(m, 140);
        }
        e1.setOvertime(1, 20);
        e1.setOvertime(2, 95);        // more than 80, set to 0
        e2.setOvertime(1, -5);        // negative, set to 0
        e3.setWorkingHours(13, 100);  // month out of bounds

        try {
            e3.setBirthDate("01/01/2000");
        } catch (InvalidBirthDateException ex) {
            System.out.println(ex.getMessage());
        }

        System.out.println(e1);
        System.out.println(e2);
        System.out.println(e3);

        System.out.printf("%s, January income: %.2f%n", e1.getName(), e1.computeMonthlyIncome(1));
        System.out.printf("%s, February income: %.2f%n", e1.getName(), e1.computeMonthlyIncome(2));
        System.out.printf("%s, January income: %.2f%n", e2.getName(), e2.computeMonthlyIncome(1));
        System.out.printf("%s, month 0 income: %.2f%n", e3.getName(), e3.computeMonthlyIncome(0));

        System.out.println("e1.equals(e2): " + e1.equals(e2));
        System.out.println("e1.equals(e1): " + e1.equals(e1));
    }
}
