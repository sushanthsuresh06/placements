// Prepared: 17/12/2026
// Static fields generate sequential IDs and count all employees.
public class Q3EmployeePayrollManagement {
    static class Employee {
        private static int nextId = 1001;
        private static int employeeCount = 0;
        private final int id;
        private final String name;
        private final double salary;
        Employee(String name, double salary) {
            this.id = nextId++; this.name = name; this.salary = salary; employeeCount++;
        }
        void display() { System.out.printf("ID: %d, Name: %s, Salary: ₹%.2f%n", id, name, salary); }
        static int getEmployeeCount() { return employeeCount; }
    }
    public static void main(String[] args) {
        Employee[] employees = {
            new Employee("Anu", 32000), new Employee("Bala", 35000),
            new Employee("Charan", 38000), new Employee("Divya", 41000),
            new Employee("Eshan", 44000)
        };
        for (Employee employee : employees) employee.display();
        System.out.println("Total employees: " + Employee.getEmployeeCount());
    }
}
