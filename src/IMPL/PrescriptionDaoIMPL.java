package IMPL;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.Statement;
import java.util.ArrayList;
import java.util.List;

import Dao.PrescriptionDao;
import POJO.Prescription;
import Utility.DBUtility;

public class PrescriptionDaoIMPL implements PrescriptionDao {

	@Override
	public boolean addPrescription(Prescription prescription) {
		 String sql = "INSERT INTO prescription(medicineId, patientEmail, quantity, medicineName, medicinePrice, totalPrice) "
                 + "VALUES(?,?,?,?,?,?)";
      try( Connection con=DBUtility.getconnection();
           PreparedStatement ps = con.prepareStatement(sql)) {

          ps.setInt(1, prescription.getMedicineId());
          ps.setString(2, prescription.getPatientEmail());
          ps.setInt(3, prescription.getQuantity());
          ps.setString(4, prescription.getMedicineName());
          ps.setDouble(5, prescription.getMedicinePrice());
          ps.setDouble(6, prescription.getTotalPrice());

          return ps.executeUpdate() > 0;

      } catch (Exception e) {
          e.printStackTrace();
      }
      return false;
	}

	@Override
	public List<Prescription> getAllPrescriptions() {
		 List<Prescription> list = new ArrayList<>();
	        String sql = "SELECT * FROM prescription";

	        try (Connection con = DBUtility.getconnection();
	             Statement st = con.createStatement();
	             ResultSet rs = st.executeQuery(sql)) {

	            while (rs.next()) {
	                Prescription p = new Prescription();
	                p.setPrescriptionId(rs.getInt("prescriptionId"));
	                p.setMedicineId(rs.getInt("medicineId"));
	                p.setPatientEmail(rs.getString("patientEmail"));
	                p.setQuantity(rs.getInt("quantity"));
	                p.setMedicineName(rs.getString("medicineName"));
	                p.setMedicinePrice(rs.getDouble("medicinePrice"));
	                p.setTotalPrice(rs.getDouble("totalPrice"));
	                list.add(p);
	            }

	        } catch (Exception e) {
	            e.printStackTrace();
	        }
	        return list;
	}

	@Override
	public Prescription getPrescriptionById(int prescriptionId) {
		 String sql = "SELECT * FROM prescription WHERE prescriptionId=?";
	        try (Connection con = DBUtility.getconnection();
	             PreparedStatement ps = con.prepareStatement(sql)) {

	            ps.setInt(1, prescriptionId);
	            ResultSet rs = ps.executeQuery();

	            if (rs.next()) {
	                Prescription p = new Prescription();
	                p.setPrescriptionId(rs.getInt("prescriptionId"));
	                p.setMedicineId(rs.getInt("medicineId"));
	                p.setPatientEmail(rs.getString("patientEmail"));
	                p.setQuantity(rs.getInt("quantity"));
	                p.setMedicineName(rs.getString("medicineName"));
	                p.setMedicinePrice(rs.getDouble("medicinePrice"));
	                p.setTotalPrice(rs.getDouble("totalPrice"));
	                return p;
	            }

	        } catch (Exception e) {
	            e.printStackTrace();
	        }
	        return null;
	}

	@Override
	public List<Prescription> getPrescriptionsByEmail(String patientEmail) {
		 List<Prescription> list = new ArrayList<>();
	        String sql = "SELECT * FROM prescription WHERE patientEmail=?";

	        try (Connection con = DBUtility.getconnection();
	             PreparedStatement ps = con.prepareStatement(sql)) {

	            ps.setString(1, patientEmail);
	            ResultSet rs = ps.executeQuery();

	            while (rs.next()) {
	                Prescription p = new Prescription();
	                p.setPrescriptionId(rs.getInt("prescriptionId"));
	                p.setMedicineId(rs.getInt("medicineId"));
	                p.setPatientEmail(rs.getString("patientEmail"));
	                p.setQuantity(rs.getInt("quantity"));
	                p.setMedicineName(rs.getString("medicineName"));
	                p.setMedicinePrice(rs.getDouble("medicinePrice"));
	                p.setTotalPrice(rs.getDouble("totalPrice"));
	                list.add(p);
	            }

	        } catch (Exception e) {
	            e.printStackTrace();
	        }
	        return list;
	}

	@Override
	public boolean updatePrescriptionQuantity(int prescriptionId, int quantity) {
		  String sql = "UPDATE prescription SET quantity=?, totalPrice=medicinePrice*? WHERE prescriptionId=?";
	        try (Connection con = DBUtility.getconnection();
	             PreparedStatement ps = con.prepareStatement(sql)) {

	            ps.setInt(1, quantity);
	            ps.setInt(2, quantity);
	            ps.setInt(3, prescriptionId);

	            return ps.executeUpdate() > 0;

	        } catch (Exception e) {
	            e.printStackTrace();
	        }
	        return false;
	}

	@Override
	public boolean deletePrescriptionById(int prescriptionId) {
		 String sql = "DELETE FROM prescription WHERE prescriptionId=?";
	        try (Connection con = DBUtility.getconnection();
	             PreparedStatement ps = con.prepareStatement(sql)) {

	            ps.setInt(1, prescriptionId);
	            return ps.executeUpdate() > 0;

	        } catch (Exception e) {
	            e.printStackTrace();
	        }
	        return false;
	}

	@Override
	public boolean deletePrescriptionByEmail(String patientEmail) {
		 String sql = "DELETE FROM prescription WHERE patientEmail=?";
	        try (Connection con = DBUtility.getconnection();
	             PreparedStatement ps = con.prepareStatement(sql)) {

	            ps.setString(1, patientEmail);
	            return ps.executeUpdate() > 0;

	        } catch (Exception e) {
	            e.printStackTrace();
	        }
	        return false;
	}

}
