package Dao;

import java.util.List;

import POJO.Prescription;

public interface PrescriptionDao {

	boolean addPrescription(Prescription prescription);
    List<Prescription> getAllPrescriptions();
    Prescription getPrescriptionById(int prescriptionId);
    List<Prescription> getPrescriptionsByEmail(String patientEmail);
    boolean updatePrescriptionQuantity(int prescriptionId, int quantity);
    boolean deletePrescriptionById(int prescriptionId);
    boolean deletePrescriptionByEmail(String patientEmail);
}
