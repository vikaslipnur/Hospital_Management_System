package POJO;

public class Prescription {
	
	private int prescriptionId;
    private int medicineId;
    private String patientEmail;       // replaced patientId with email
    private int quantity;
    private String medicineName;
    private double medicinePrice;
    private double totalPrice;

    public Prescription() {}

    public Prescription(int prescriptionId, int medicineId, String patientEmail, int quantity, String medicineName, double medicinePrice) {
        this.prescriptionId = prescriptionId;
        this.medicineId = medicineId;
        this.patientEmail = patientEmail;
        this.quantity = quantity;
        this.medicineName = medicineName;
        this.medicinePrice = medicinePrice;
        this.totalPrice = medicinePrice * quantity;
    }

    public int getPrescriptionId() {
        return prescriptionId;
    }
    public void setPrescriptionId(int prescriptionId) {
        this.prescriptionId = prescriptionId;
    }

    public int getMedicineId() {
        return medicineId;
    }
    public void setMedicineId(int medicineId) {
        this.medicineId = medicineId;
    }

    public String getPatientEmail() {
        return patientEmail;
    }
    public void setPatientEmail(String patientEmail) {
        this.patientEmail = patientEmail;
    }

    public int getQuantity() {
        return quantity;
    }
    public void setQuantity(int quantity) {
        this.quantity = quantity;
        this.totalPrice = this.medicinePrice * quantity;
    }

    public String getMedicineName() {
        return medicineName;
    }
    public void setMedicineName(String medicineName) {
        this.medicineName = medicineName;
    }

    public double getMedicinePrice() {
        return medicinePrice;
    }
    public void setMedicinePrice(double medicinePrice) {
        this.medicinePrice = medicinePrice;
        this.totalPrice = medicinePrice * this.quantity;
    }

    public double getTotalPrice() {
        return totalPrice;
    }
    public void setTotalPrice(double totalPrice) {
        this.totalPrice = totalPrice;
    }

    @Override
    public String toString() {
        return "Prescription [Id=" + prescriptionId + ", Medicine=" + medicineName +
                ", Quantity=" + quantity + ", Price=" + medicinePrice +
                ", Total=" + totalPrice + ", PatientEmail=" + patientEmail + "]";
    }
}
