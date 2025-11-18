package IMPL;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.List;
import Dao.PatientDao;
import POJO.Patient;
import Utility.DBUtility;

public class PatientDauIMPL implements PatientDao{

	@Override
	public boolean addPatient(Patient p) {
		Connection con = DBUtility.getconnection();
        try {
            String sql = "INSERT INTO patients (patientName, patientAge, gender, contactNumber, address, disease, admissionDate, email, password) "
                       + "VALUES (?, ?, ?, ?, ?, ?, ?, ?, ?)";
            PreparedStatement ps = con.prepareStatement(sql);
            ps.setString(1, p.getPatientName());
            ps.setInt(2, p.getPatientAge());
            ps.setString(3, p.getGender());
            ps.setString(4, p.getContactNumber());
            ps.setString(5, p.getAddress());
            ps.setString(6, p.getDisease());
            ps.setDate(7, java.sql.Date.valueOf(p.getAdmissionDate()));
            ps.setString(8, p.getEmail());
            ps.setString(9, p.getPassword());

            int i = ps.executeUpdate();
            return i > 0;

        } catch (SQLException e) {
            e.printStackTrace();
        }
        return false;
	}

	@Override
	public boolean updatePatient(Patient p) {
		Connection con = DBUtility.getconnection();
        try {
            String sql = "UPDATE patients SET patientName=?, patientAge=?, gender=?, contactNumber=?, address=?, disease=?, admissionDate=?, email=?, password=? WHERE patientID=?";
            PreparedStatement ps = con.prepareStatement(sql);

            ps.setString(1, p.getPatientName());
            ps.setInt(2, p.getPatientAge());
            ps.setString(3, p.getGender());
            ps.setString(4, p.getContactNumber());
            ps.setString(5, p.getAddress());
            ps.setString(6, p.getDisease());

            // Convert admissionDate from String (yyyy-MM-dd) to java.sql.Date
            SimpleDateFormat sdf = new SimpleDateFormat("yyyy-MM-dd");
            java.util.Date utilDate = sdf.parse(p.getAdmissionDate());
            java.sql.Date sqlDate = new java.sql.Date(utilDate.getTime());
            ps.setDate(7, sqlDate);

            ps.setString(8, p.getEmail());
            ps.setString(9, p.getPassword());
            ps.setInt(10, p.getPatientID());

            int i = ps.executeUpdate();
            return i > 0;

        } catch (Exception e) {
            e.printStackTrace();
        }
        return false;
	}

	@Override
	public boolean deletePatient(int patientID) {
		Connection con = DBUtility.getconnection();
        try {
            String sql = "DELETE FROM patients WHERE patientID=?";
            PreparedStatement ps = con.prepareStatement(sql);
            ps.setInt(1, patientID);
            int i = ps.executeUpdate();
            return i > 0;
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return false;
	}

	@Override
	public Patient getPatientById(int patientID) {
		Patient p = null;
        Connection con = DBUtility.getconnection();
        try {
            String sql = "SELECT * FROM patients WHERE patientID=?";
            PreparedStatement ps = con.prepareStatement(sql);
            ps.setInt(1, patientID);
            ResultSet rs = ps.executeQuery();

            if (rs.next()) {
                p = new Patient();
                p.setPatientID(rs.getInt("patientID"));
                p.setPatientName(rs.getString("patientName"));
                p.setPatientAge(rs.getInt("patientAge"));
                p.setGender(rs.getString("gender"));
                p.setContactNumber(rs.getString("contactNumber"));
                p.setAddress(rs.getString("address"));
                p.setDisease(rs.getString("disease"));
                p.setAdmissionDate(rs.getString("admissionDate"));
                p.setEmail(rs.getString("email"));
                p.setPassword(rs.getString("password"));
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return p;
	}

	@Override
	public List<Patient> getAllPatients() {
		 List<Patient> list = new ArrayList<>();
	        Connection con = DBUtility.getconnection();
	        try {
	            String sql = "SELECT * FROM patients";
	            PreparedStatement ps = con.prepareStatement(sql);
	            ResultSet rs = ps.executeQuery();

	            while (rs.next()) {
	                Patient p = new Patient();
	                p.setPatientID(rs.getInt("patientID"));
	                p.setPatientName(rs.getString("patientName"));
	                p.setPatientAge(rs.getInt("patientAge"));
	                p.setGender(rs.getString("gender"));
	                p.setContactNumber(rs.getString("contactNumber"));
	                p.setAddress(rs.getString("address"));
	                p.setDisease(rs.getString("disease"));
	                p.setAdmissionDate(rs.getString("admissionDate"));
	                p.setEmail(rs.getString("email"));
	                p.setPassword(rs.getString("password"));

	                list.add(p);
	            }
	        } catch (SQLException e) {
	            e.printStackTrace();
	        }
	        return list;
	}

	@Override
	public List<Patient> getPatientByName(String patientName) {
		 List<Patient> list = new ArrayList<>();
	        Connection con = DBUtility.getconnection();
	        try {
	            String sql = "SELECT * FROM patients WHERE patientName LIKE ?";
	            PreparedStatement ps = con.prepareStatement(sql);
	            ps.setString(1, "%" + patientName + "%");

	            ResultSet rs = ps.executeQuery();
	            while (rs.next()) {
	                Patient p = new Patient();
	                p.setPatientID(rs.getInt("patientID"));
	                p.setPatientName(rs.getString("patientName"));
	                p.setPatientAge(rs.getInt("patientAge"));
	                p.setGender(rs.getString("gender"));
	                p.setContactNumber(rs.getString("contactNumber"));
	                p.setAddress(rs.getString("address"));
	                p.setDisease(rs.getString("disease"));
	                p.setAdmissionDate(rs.getString("admissionDate"));
	                p.setEmail(rs.getString("email"));
	                p.setPassword(rs.getString("password"));

	                list.add(p);
	            }
	        } catch (SQLException e) {
	            e.printStackTrace();
	        }
	        return list;
	}

	@Override
	public Patient getPatientByEmail(String email) {
		Patient p = null;
        Connection con = DBUtility.getconnection();
        try {
            String sql = "SELECT * FROM patients WHERE email=?";
            PreparedStatement ps = con.prepareStatement(sql);
            ps.setString(1, email);
            ResultSet rs = ps.executeQuery();

            if (rs.next()) {
                p = new Patient();
                p.setPatientID(rs.getInt("patientID"));
                p.setPatientName(rs.getString("patientName"));
                p.setPatientAge(rs.getInt("patientAge"));
                p.setGender(rs.getString("gender"));
                p.setContactNumber(rs.getString("contactNumber"));
                p.setAddress(rs.getString("address"));
                p.setDisease(rs.getString("disease"));
                p.setAdmissionDate(rs.getString("admissionDate"));
                p.setEmail(rs.getString("email"));
                p.setPassword(rs.getString("password"));
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return p;
	}

	
}
