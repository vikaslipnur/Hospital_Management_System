package POJO;

public class Patient {
	
	private int patientID;
    private String patientName;
    private int patientAge;
    private String gender;
    private String contactNumber;
    private String address;
    private String disease;
    private String admissionDate;
    private String email;      
    private String password;   

    // Default constructor
    public Patient() {
        super();
    }

    // Constructor with all fields including email and password
    public Patient(int patientID, String patientName, int patientAge, String gender, String contactNumber, 
                   String address, String disease, String admissionDate, String email, String password) {
        super();
        this.patientID = patientID;
        this.patientName = patientName;
        this.patientAge = patientAge;
        this.gender = gender;
        this.contactNumber = contactNumber;
        this.address = address;
        this.disease = disease;
        this.admissionDate = admissionDate;
        this.email = email;
        this.password = password;
    }

    // Constructor without patientID (for inserting new patients)
    public Patient(String patientName, int patientAge, String gender, String contactNumber, String address, 
                   String disease, String admissionDate, String email, String password) {
        super();
        this.patientName = patientName;
        this.patientAge = patientAge;
        this.gender = gender;
        this.contactNumber = contactNumber;
        this.address = address;
        this.disease = disease;
        this.admissionDate = admissionDate;
        this.email = email;
        this.password = password;
    }

    // Getters and Setters
    public int getPatientID() { return patientID; }
    public void setPatientID(int patientID) { this.patientID = patientID; }

    public String getPatientName() { return patientName; }
    public void setPatientName(String patientName) { this.patientName = patientName; }

    public int getPatientAge() { return patientAge; }
    public void setPatientAge(int patientAge) { this.patientAge = patientAge; }

    public String getGender() { return gender; }
    public void setGender(String gender) { this.gender = gender; }

    public String getContactNumber() { return contactNumber; }
    public void setContactNumber(String contactNumber) { this.contactNumber = contactNumber; }

    public String getAddress() { return address; }
    public void setAddress(String address) { this.address = address; }

    public String getDisease() { return disease; }
    public void setDisease(String disease) { this.disease = disease; }

    public String getAdmissionDate() { return admissionDate; }
    public void setAdmissionDate(String admissionDate) { this.admissionDate = admissionDate; }

    public String getEmail() { return email; }
    public void setEmail(String email) { this.email = email; }

    public String getPassword() { return password; }
    public void setPassword(String password) { this.password = password; }

    // toString method
    @Override
    public String toString() {
        return "Patient [ID=" + patientID + ", Name=" + patientName + ", Age=" + patientAge + ", Gender=" + gender +
               ", Contact=" + contactNumber + ", Address=" + address + ", Disease=" + disease + 
               ", Admission=" + admissionDate + ", Email=" + email + "]";
    }
    

}
