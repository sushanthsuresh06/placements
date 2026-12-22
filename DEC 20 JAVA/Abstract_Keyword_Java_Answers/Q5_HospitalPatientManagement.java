abstract class Patient {
    private final String patientId;
    private final String name;
    Patient(String patientId, String name) { this.patientId = patientId; this.name = name; }
    abstract double calculateTreatmentCharge();
    final void displayRecord() {
        System.out.printf("Patient ID: %s | Name: %s | Treatment charge: %.2f%n",
                          patientId, name, calculateTreatmentCharge());
    }
}
class Inpatient extends Patient {
    private final int days;
    private final double dailyCharge, treatmentFee;
    Inpatient(String id, String name, int days, double dailyCharge, double treatmentFee) {
        super(id, name); this.days = days; this.dailyCharge = dailyCharge; this.treatmentFee = treatmentFee;
    }
    @Override double calculateTreatmentCharge() { return days * dailyCharge + treatmentFee; }
}
class Outpatient extends Patient {
    private final double consultationFee, medicineFee;
    Outpatient(String id, String name, double consultationFee, double medicineFee) {
        super(id, name); this.consultationFee = consultationFee; this.medicineFee = medicineFee;
    }
    @Override double calculateTreatmentCharge() { return consultationFee + medicineFee; }
}
public class Q5_HospitalPatientManagement {
    public static void main(String[] args) {
        Patient p1 = new Inpatient("P101", "Kumar", 3, 2500, 1500);
        Patient p2 = new Outpatient("P102", "Lakshmi", 500, 350);
        p1.displayRecord(); p2.displayRecord();
    }
}