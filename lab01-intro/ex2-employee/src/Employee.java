public class Employee {
    private int aM, years;
    private String name, surname;
    private double salary, bonus, finalSalary;

    public Employee(int aM, int years, String name, String surname, double salary, double bonus) {
        this.aM = aM;
        this.years = years;
        this.name = name;
        this.surname = surname;
        this.salary = salary;
        this.bonus = bonus;
    }

    @Override
    public String toString() {
        return "Employee{" +
                "aM=" + aM +
                ", years=" + years +
                ", name='" + name + '\'' +
                ", surname='" + surname + '\'' +
                ", salary=" + salary +
                ", bonus=" + bonus +
                ", finalSalary=" + finalSalary +
                '}';
    }

    public double Salary() {
        return this.salary + this.years * 10 + this.bonus;
    }

    public int getaM() {
        return aM;
    }

    public void setaM(int aM) {
        this.aM = aM;
    }

    public int getYears() {
        return years;
    }

    public void setYears(int years) {
        this.years = years;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getSurname() {
        return surname;
    }

    public void setSurname(String surname) {
        this.surname = surname;
    }

    public double getSalary() {
        return salary;
    }

    public void setSalary(double salary) {
        this.salary = salary;
    }

    public double getBonus() {
        return bonus;
    }

    public void setBonus(double bonus) {
        this.bonus = bonus;
    }

    public double getFinalSalary() {
        return finalSalary;
    }

    public void setFinalSalary(double finalSalary) {
        this.finalSalary = finalSalary;
    }


}
