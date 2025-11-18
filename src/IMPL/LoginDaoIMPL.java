package IMPL;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;

import Dao.LoginDao;
import Utility.DBUtility;

public class LoginDaoIMPL implements LoginDao{

	@Override
	public boolean patientLogin(int patientId, String password) {
		try {
	        Connection con = DBUtility.getconnection();
	        String sql = "SELECT * FROM patients WHERE patientID=? AND password=?";
	        PreparedStatement ps = con.prepareStatement(sql);
	        ps.setInt(1, patientId);
	        ps.setString(2, password);
	        ResultSet rs = ps.executeQuery();
	        return rs.next();
	    } catch (Exception e) {
	        e.printStackTrace();
	    }
	    return false;
	}

	
	@Override
	public boolean adminLogin(String adminUsername, String adminPassword) {
		boolean flag = false;
	    try {
	        Connection con = DBUtility.getconnection();
	        String sql = "SELECT * FROM admin WHERE adminUsername=? AND adminPassword=?";
	        PreparedStatement ps = con.prepareStatement(sql);
	        ps.setString(1, adminUsername);
	        ps.setString(2, adminPassword);
	        ResultSet rs = ps.executeQuery();
	        if (rs.next()) {
	            flag = true; // login successful
	        }
	    } catch (Exception e) {
	        e.printStackTrace();
	    }
	    return flag;
	}

	
	

	
}
