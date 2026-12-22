abstract class AttendanceEmployee {
    private final String name;
    private final String policyCode;
    protected final double dailySalary;
    AttendanceEmployee(String name, String policyCode, double dailySalary) {
        this.name = name; this.policyCode = policyCode; this.dailySalary = dailySalary;
    }
    final void recordAttendance(int daysPresent, int workingDays) {
        if (daysPresent < 0 || workingDays < 1 || daysPresent > workingDays) {
            System.out.println("Invalid attendance data."); return;
        }
        int absent = workingDays - daysPresent;
        System.out.printf("Name: %s | Policy: %s | Present: %d/%d | Deduction: %.2f%n",
            name, policyCode, daysPresent, workingDays, calculateDeduction(absent));
    }
    abstract double calculateDeduction(int absentDays);
}
class PermanentEmployee extends AttendanceEmployee {
    PermanentEmployee(String n, String p, double salary) { super(n, p, salary); }
    @Override double calculateDeduction(int absentDays) { return absentDays * dailySalary; }
}
class ContractEmployee extends AttendanceEmployee {
    ContractEmployee(String n, String p, double salary) { super(n, p, salary); }
    @Override double calculateDeduction(int absentDays) { return absentDays * dailySalary * 1.25; }
}
public class Q8_EmployeeAttendanceSystem {
    public static void main(String[] args) {
        AttendanceEmployee a = new PermanentEmployee("Ravi", "POL-A", 1200);
        AttendanceEmployee b = new ContractEmployee("Divya", "POL-B", 1000);
        a.recordAttendance(22, 24); b.recordAttendance(20, 24);
    }
}