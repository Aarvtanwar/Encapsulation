abstract class Patient {
    private int patientId;
    private String name;
    private int age;
    private String diagnosis;
    private String medicalHistory = "";

    public Patient(int patientId, String name, int age, String diagnosis) {
        this.patientId = patientId;
        this.name = name;
        this.age = age;
        this.diagnosis = diagnosis;
    }

    public int getPatientId() { return patientId; }
    public void setPatientId(int patientId) { this.patientId = patientId; }

    public String getName() { return name; }
    public void setName(String name) { this.name = name; }

    public int getAge() { return age; }
    public void setAge(int age) { this.age = age; }

    public String getDiagnosis() { return diagnosis; }
    public void setDiagnosis(String diagnosis) { this.diagnosis = diagnosis; }

    public String getMedicalHistory() { return medicalHistory; }
    public void setMedicalHistory(String medicalHistory) { this.medicalHistory = medicalHistory; }

    public abstract double calculateBill();

    public String getPatientDetails() {
        return "ID: " + patientId + ", Name: " + name + ", Age: " + age + ", Diagnosis: " + diagnosis;
    }
}

interface MedicalRecord {
    void addRecord(String record);
    String viewRecords();
}

class InPatient extends Patient implements MedicalRecord {
    private double roomCharge;
    private String records = "";

    public InPatient(int patientId, String name, int age, String diagnosis, double roomCharge) {
        super(patientId, name, age, diagnosis);
        this.roomCharge = roomCharge;
    }

    public double calculateBill() {
        return roomCharge + 500;
    }

    public void addRecord(String record) {
        records += record + "\n";
    }

    public String viewRecords() {
        return records;
    }
}

class OutPatient extends Patient implements MedicalRecord {
    private String records = "";

    public OutPatient(int patientId, String name, int age, String diagnosis) {
        super(patientId, name, age, diagnosis);
    }

    public double calculateBill() {
        return 200;
    }

    public void addRecord(String record) {
        records += record + "\n";
    }

    public String viewRecords() {
        return records;
    }
}

public class HospitalDemo {
    public static void main(String[] args) {
        Patient[] patients = {
            new InPatient(1, "Alice", 30, "Fever", 1000),
            new OutPatient(2, "Bob", 25, "Cold")
        };

        for (Patient p : patients) {
            System.out.println(p.getPatientDetails());
            System.out.println("Bill: " + p.calculateBill());
            if (p instanceof MedicalRecord) {
                MedicalRecord mr = (MedicalRecord) p;
                mr.addRecord("Visit on 24 Sep 2025");
                System.out.println("Records:\n" + mr.viewRecords());
            }
            System.out.println();
        }
    }
}