package Dao;

import java.util.List;

import POJO.Medicine;

public interface MedicineDao {

	boolean addMedicine(Medicine m);
    boolean updateMedicine(Medicine m);
    boolean deleteMedicine(int medicineId);
    
    Medicine searchMedicine(int medicineId);
    List<Medicine> getAllMedicines();
    List<Medicine> searchMedicineByName(String medicineName);
    List<Medicine> searchMedicineByCategory(String category);

}
