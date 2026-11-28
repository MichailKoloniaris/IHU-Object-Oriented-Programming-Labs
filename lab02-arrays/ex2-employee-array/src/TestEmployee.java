public class TestEmployee {
    public static void FindLowSalary(Employee employee1, Employee employee2) {
        if (employee1.getSalary() < 1200 && employee1.getYears() >= 5){
            System.out.println("O ergazomenos " + employee1.getName() + " einai xamilomisthos");
            employee2.setSalary(employee2.getSalary() + 100);
            employee2.setFinalSalary(employee2.Salary());
            System.out.println(employee1.toString());
        }
        if (employee2.getSalary() < 1200 && employee2.getYears() >= 5){
            System.out.println("O ergazomenos " + employee2.getName() + " einai xamilomisthos");
            employee2.setSalary(employee2.getSalary() + 100);
            employee2.setFinalSalary(employee2.Salary());


            System.out.println(employee2.toString());
        }

    }
    public static void displayStaff (Employee[] st){
        int length = st.length;
        for (int i = 0; i < length; i++) {
            System.out.println(st[i].toString());
        }
    }

    public static void main(String[] args) {
        /*
        Employee employee1 = new Employee(202443,5,"Georgios","Papadopoulos",1100,200);
        Employee employee2 = new Employee(2024321,3,"Athanasios","Papathanasiou",1200,100);
        */

        /*System.out.print("Give AM: ");
        int aM1 = UserInput.getInteger();
        System.out.print("Give years: ");
        int years1 = UserInput.getInteger();
        System.out.print("Give first name: ");
        String name1 = UserInput.getString();
        System.out.print("Give last name: ");
        String surname1 = UserInput.getString();
        System.out.print("Give salary: ");
        double salary1 = UserInput.getDouble();
        System.out.print("Give bonus: ");
        double bonus1 = UserInput.getDouble();
        Employee employee1 = new Employee(aM1,years1,name1,surname1,salary1,bonus1);

        System.out.print("Give AM: ");
        int aM2 = UserInput.getInteger();
        System.out.print("Give years: ");
        int years2 = UserInput.getInteger();
        System.out.print("Give first name: ");
        String name2 = UserInput.getString();
        System.out.print("Give last name: ");
        String surname2 = UserInput.getString();
        System.out.print("Give salary: ");
        double salary2 = UserInput.getDouble();
        System.out.print("Give bonus: ");
        double bonus2 = UserInput.getDouble();
        Employee employee2 = new Employee(aM2,years2,name2,surname2,salary2,bonus2);

        employee1.setFinalSalary(employee1.Salary());
        employee2.setFinalSalary(employee2.Salary());

        System.out.println(employee1.toString());
        System.out.println(employee2.toString());

        FindLowSalary(employee1, employee2);*/

        System.out.println("Give size of array: ");
        int N = UserInput.getInteger();
        Employee staff[] = new Employee[N];
        for (int i = 0; i < N; i++) {
            System.out.print("Give AM: ");
            int aM = UserInput.getInteger();
            System.out.print("Give years: ");
            int years = UserInput.getInteger();
            System.out.print("Give first name: ");
            String name = UserInput.getString();
            System.out.print("Give last name: ");
            String surname = UserInput.getString();
            System.out.print("Give salary: ");
            double salary = UserInput.getDouble();
            System.out.print("Give bonus: ");
            double bonus = UserInput.getDouble();
            staff[N] = new Employee(aM, years, name, surname, salary, bonus);
        }


    }
}
