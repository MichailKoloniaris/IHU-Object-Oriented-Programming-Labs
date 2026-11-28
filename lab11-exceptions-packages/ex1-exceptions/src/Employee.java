import java.util.Arrays;

public class Employee {
    private String name;
    private String birthDate;                     // "DD/MM/YYYY"
    private int[] workingHours = new int[12];     // one position per month
    private int[] overtime = new int[12];
    private double hourlyWage;
    private int childNo;

    public Employee() {
        this("", null, 0, 0);
    }

    // Throws IllegalArgumentException if childNo is negative
    public Employee(String name, String birthDate, double hourlyWage, int childNo) {
        this.name = name;
        this.hourlyWage = hourlyWage;
        setChildNo(childNo);
        if (birthDate != null) {
            try {
                setBirthDate(birthDate);
            } catch (InvalidBirthDateException e) {
                System.out.println(e.getMessage());
            }
        }
    }

    // (100 - (50/childNo)) / 200d, or 0 when there are no children
    public double childBenefitFactor() {
        try {
            return (100 - (50 / childNo)) / 200d;
        } catch (ArithmeticException e) {
            System.out.println("Child number cannot be negative(" + childNo + "). Child number will be set to 0");
            return 0;
        }
    }

    // month: 1-12
    public double computeMonthlyIncome(int month) {
        try {
            return (workingHours[month - 1] + overtime[month - 1]) * hourlyWage * (1 + childBenefitFactor());
        } catch (ArrayIndexOutOfBoundsException e) {
            System.out.println("Wrong month: " + month + ". Month must be between 1 and 12.");
            return 0;
        }
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getBirthDate() {
        return birthDate;
    }

    // Checks that the day is 1-31 and the month is 1-12
    public void setBirthDate(String birthDate) throws InvalidBirthDateException {
        int day, month;
        try {
            if (birthDate.length() != 10) {
                throw new InvalidBirthDateException(name, birthDate);
            }
            day = Integer.parseInt(birthDate.substring(0, 2));
            month = Integer.parseInt(birthDate.substring(3, 5));
            Integer.parseInt(birthDate.substring(6));
        } catch (NumberFormatException e) {
            throw new InvalidBirthDateException(name, birthDate);
        }
        if (day < 1 || day > 31 || month < 1 || month > 12) {
            throw new InvalidBirthDateException(name, birthDate);
        }
        this.birthDate = birthDate;
    }

    public int getWorkingHours(int month) {
        try {
            return workingHours[month - 1];
        } catch (ArrayIndexOutOfBoundsException e) {
            System.out.println("Wrong month: " + month + ". Month must be between 1 and 12.");
            return 0;
        }
    }

    public void setWorkingHours(int month, int hours) {
        try {
            workingHours[month - 1] = hours;
        } catch (ArrayIndexOutOfBoundsException e) {
            System.out.println("Wrong month: " + month + ". Month must be between 1 and 12.");
        }
    }

    public int getOvertime(int month) {
        try {
            return overtime[month - 1];
        } catch (ArrayIndexOutOfBoundsException e) {
            System.out.println("Wrong month: " + month + ". Month must be between 1 and 12.");
            return 0;
        }
    }

    // Overtime must be 0-80 hours, otherwise it is set to 0
    public void setOvertime(int month, int hours) {
        try {
            if (hours < 0 || hours > 80) {
                throw new InvalidOvertimeException();
            }
            overtime[month - 1] = hours;
        } catch (InvalidOvertimeException e) {
            System.out.println(e.getMessage());
            setOvertime(month, 0);
        } catch (ArrayIndexOutOfBoundsException e) {
            System.out.println("Wrong month: " + month + ". Month must be between 1 and 12.");
        }
    }

    public double getHourlyWage() {
        return hourlyWage;
    }

    public void setHourlyWage(double hourlyWage) {
        this.hourlyWage = hourlyWage;
    }

    public int getChildNo() {
        return childNo;
    }

    public void setChildNo(int childNo) {
        if (childNo < 0) {
            throw new IllegalArgumentException("Child number cannot be negative: " + childNo);
        }
        this.childNo = childNo;
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (!(o instanceof Employee)) return false;
        Employee e = (Employee) o;
        return name.equals(e.name)
                && (birthDate == null ? e.birthDate == null : birthDate.equals(e.birthDate))
                && hourlyWage == e.hourlyWage
                && childNo == e.childNo
                && Arrays.equals(workingHours, e.workingHours)
                && Arrays.equals(overtime, e.overtime);
    }

    @Override
    public int hashCode() {
        return name.hashCode() + 31 * childNo + Arrays.hashCode(workingHours);
    }

    @Override
    public String toString() {
        return "Employee{" +
                "name='" + name + '\'' +
                ", birthDate='" + birthDate + '\'' +
                ", workingHours=" + Arrays.toString(workingHours) +
                ", overtime=" + Arrays.toString(overtime) +
                ", hourlyWage=" + hourlyWage +
                ", childNo=" + childNo +
                '}';
    }
}
