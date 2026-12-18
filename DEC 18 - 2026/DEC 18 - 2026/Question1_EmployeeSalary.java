// Question 1: Method overriding and access modifiers
class Employee {
    protected int employeeId;
    protected String employeeName;

    Employee(int employeeId, String employeeName) {
        this.employeeId = employeeId;
        this.employeeName = employeeName;
    }

    protected double calculateSalary() {
        return 0.0; // General/default implementation
    }

    void displaySalary() {
        System.out.printf("%s (ID %d) salary: ₹%.2f%n",
                employeeName, employeeId, calculateSalary());
    }
}

class PermanentEmployee extends Employee {
    private double basicSalary;

    PermanentEmployee(int id, String name, double basicSalary) {
        super(id, name);
        this.basicSalary = basicSalary;
    }

    @Override
    protected double calculateSalary() {
        return basicSalary + basicSalary * 0.20 + basicSalary * 0.10;
    }
}

class ContractEmployee extends Employee {
    private int workingDays;
    private double dailyWage;

    ContractEmployee(int id, String name, int workingDays, double dailyWage) {
        super(id, name);
        this.workingDays = workingDays;
        this.dailyWage = dailyWage;
    }

    @Override
    protected double calculateSalary() {
        return workingDays * dailyWage;
    }
}

class Intern extends Employee {
    Intern(int id, String name) {
        super(id, name);
    }

    @Override
    protected double calculateSalary() {
        return 12000.0;
    }
}

public class Question1_EmployeeSalary {
    public static void main(String[] args) {
        Employee employee;

        employee = new PermanentEmployee(101, "Arun", 30000);
        employee.displaySalary();

        employee = new ContractEmployee(102, "Bala", 20, 900);
        employee.displaySalary();

        employee = new Intern(103, "Charu");
        employee.displaySalary();

        System.out.println("\\nAccess-rule answers:");
        System.out.println("private in PermanentEmployee: invalid as an override; it reduces visibility.");
        System.out.println("public in PermanentEmployee: valid; visibility is widened.");
        System.out.println("A subclass cannot use more restrictive access than the overridden method.");
    }
}

/*
Expected:
Arun (ID 101) salary: ₹39000.00
Bala (ID 102) salary: ₹18000.00
Charu (ID 103) salary: ₹12000.00

Rules:
- protected -> protected or public is allowed; protected -> private is not.
- The base method must not be private for it to be overridden.
- @Override makes the compiler verify that the method really overrides a superclass method.
*/
