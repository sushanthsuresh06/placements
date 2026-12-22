abstract class Employee {
    private final int employeeId;
    private final String name;
    Employee(int employeeId, String name) { this.employeeId = employeeId; this.name = name; }
    abstract double calculateSalary();
    final void displayDetails() {
        System.out.println("Employee ID: " + employeeId + ", Name: " + name +
                           ", Salary: " + calculateSalary());
    }
}
class TeachingStaff extends Employee {
    private double basicSalary, allowance;
    TeachingStaff(int id, String name, double basicSalary, double allowance) {
        super(id, name); this.basicSalary = basicSalary; this.allowance = allowance;
    }
    @Override double calculateSalary() { return basicSalary + allowance; }
}
class AdministrativeStaff extends Employee {
    private double monthlySalary, bonus;
    AdministrativeStaff(int id, String name, double monthlySalary, double bonus) {
        super(id, name); this.monthlySalary = monthlySalary; this.bonus = bonus;
    }
    @Override double calculateSalary() { return monthlySalary + bonus; }
}
public class Q1_UniversityEmployeeManagement {
    public static void main(String[] args) {
        Employee a = new TeachingStaff(101, "Arun", 40000, 8000);
        Employee b = new AdministrativeStaff(102, "Meena", 30000, 3000);
        a.displayDetails(); b.displayDetails();
    }
}