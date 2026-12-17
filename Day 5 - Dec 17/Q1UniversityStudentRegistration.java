// Prepared: 17/12/2026
// Demonstrates a static counter shared by every Student object.
public class Q1UniversityStudentRegistration {
    static class Student {
        private static int totalRegistrations = 0;
        private final int studentId;
        private final String name;

        Student(int studentId, String name) {
            this.studentId = studentId;
            this.name = name;
            totalRegistrations++;
        }
        void display() { System.out.println("ID: " + studentId + ", Name: " + name); }
        static int getTotalRegistrations() { return totalRegistrations; }
    }
    public static void main(String[] args) {
        Student[] students = {
            new Student(101, "Anu"), new Student(102, "Bala"),
            new Student(103, "Charan"), new Student(104, "Divya")
        };
        for (Student student : students) student.display();
        System.out.println("Total registrations: " + Student.getTotalRegistrations());
    }
}
