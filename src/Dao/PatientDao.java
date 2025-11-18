package Dao;

import java.util.List;

import POJO.Patient;

public interface PatientDao {

	boolean addPatient(Patient p);

    // Update patient details (can update email, password, and other fields)
    boolean updatePatient(Patient p);

    // Delete a patient by patientID
    boolean deletePatient(int patientID);

    // Get a patient by patientID
    Patient getPatientById(int patientID);

    // Get all patients
    List<Patient> getAllPatients();

    // Get patients by name (can return multiple patients with same name)
    List<Patient> getPatientByName(String patientName);

    // Optional: Get a patient by email (useful for login or email-based searches)
    Patient getPatientByEmail(String email);

}
