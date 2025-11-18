package IMPL;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

import Dao.MedicineDao;
import POJO.Medicine;
import Utility.DBUtility;

public class MedicineDaoIMPL implements MedicineDao{

	@Override
	public boolean addMedicine(Medicine m) {
		 try {
	           Connection con=DBUtility.getconnection();
	            String sql = "INSERT INTO medicine(medicine_name,type,category,description,price,manufacturer) VALUES(?,?,?,?,?,?)";
	            PreparedStatement ps = con.prepareStatement(sql);

	            ps.setString(1, m.getMedicineName());
	            ps.setString(2, m.getType());
	            ps.setString(3, m.getCategory());
	            ps.setString(4, m.getDescription());
	            ps.setDouble(5, m.getPrice());
	            ps.setString(6, m.getManufacturer());

	            int i=ps.executeUpdate();
	    		
	    		if(i>0)
	    		{
	    			return true;
	    		}
	    		else
	    		{
	    			return false;
	    		}
	    		}
	    		catch(SQLException e)
	    		{
	    			e.printStackTrace();
	    		}
	            
		return false;
	}

	@Override
	public boolean updateMedicine(Medicine m) {
		 try {
	            Connection con=DBUtility.getconnection();
	            String sql = "UPDATE medicine SET medicine_name=?, type=?, category=?, description=?, price=?, manufacturer=? WHERE medicine_id=?";
	            PreparedStatement ps = con.prepareStatement(sql);

	            ps.setString(1, m.getMedicineName());
	            ps.setString(2, m.getType());
	            ps.setString(3, m.getCategory());
	            ps.setString(4, m.getDescription());
	            ps.setDouble(5, m.getPrice());
	            ps.setString(6, m.getManufacturer());
	            ps.setInt(7, m.getMedicineId());

	            int i=ps.executeUpdate();
	    		
	    		if(i>0)
	    		{
	    			return true;
	    		}
	    		else
	    		{
	    			return false;
	    		}
	    		}
	    		catch(SQLException e)
	    		{
	    			e.printStackTrace();
	    		}
	    	return false;
	}

	@Override
	public boolean deleteMedicine(int medicineId) {
		  try {
	            Connection con=DBUtility.getconnection();
	            String sql = "DELETE FROM medicine WHERE medicine_id=?";
	            PreparedStatement ps = con.prepareStatement(sql);
	            ps.setInt(1, medicineId);
	            
	            int i=ps.executeUpdate();
	    		
	    		if(i>0)
	    		{
	    			return true;
	    		}
	    		else
	    		{
	    			return false;
	    		}
	    		}
	    		catch(SQLException e)
	    		{
	    			e.printStackTrace();
	    		}
	        return false;

	}

	@Override
	public Medicine searchMedicine(int medicineId) {
		 Medicine m = null;
	        try {
	            Connection con=DBUtility.getconnection();
	            String sql = "SELECT * FROM medicine WHERE medicine_id=?";
	            PreparedStatement ps = con.prepareStatement(sql);
	            ps.setInt(1, medicineId);
	            ResultSet rs = ps.executeQuery();

	            if (rs.next()) {
	            	
	                m = new Medicine();
	                m.setMedicineId(rs.getInt(1));
	                m.setMedicineName(rs.getString(2));
	                m.setType(rs.getString(3));             
	                m.setCategory(rs.getString(4));
	                m.setDescription(rs.getString(5));
	                m.setPrice(rs.getDouble(6));
	                m.setManufacturer(rs.getString(7));
	                
	                return m;
	            }
	        } 
	        catch (Exception e)
	        {
	        	e.printStackTrace(); 
	        
	        }
	        return m;

	}

	@Override
	public List<Medicine> getAllMedicines() {
		 List<Medicine> list = new ArrayList<>();
	        try {
	            Connection con=DBUtility.getconnection();
	            String sql = "SELECT * FROM medicine";
	            PreparedStatement ps = con.prepareStatement(sql);
	            ResultSet rs = ps.executeQuery();

	            while (rs.next()) {
	                Medicine m = new Medicine();
	                m.setMedicineId(rs.getInt("medicine_id"));
	                m.setMedicineName(rs.getString("medicine_name"));
	                m.setType(rs.getString("type"));
	                m.setCategory(rs.getString("category"));
	                m.setDescription(rs.getString("description"));
	                m.setPrice(rs.getDouble("price"));
	                m.setManufacturer(rs.getString("manufacturer"));
	                list.add(m);
	            }
	        } catch (SQLException e) {
	            e.printStackTrace();
	        }
	        return list;

	}

	@Override
	public List<Medicine> searchMedicineByName(String medicineName) {
		List<Medicine> list = new ArrayList<>();
        try {
            Connection con=DBUtility.getconnection();
            String sql = "SELECT * FROM medicine WHERE medicine_name LIKE ?";
            PreparedStatement ps = con.prepareStatement(sql);
            ps.setString(1, "%" + medicineName + "%");
            ResultSet rs = ps.executeQuery();

            while (rs.next()) {
                Medicine m = new Medicine();
                m.setMedicineId(rs.getInt(1));
                m.setMedicineName(rs.getString(2));
                m.setType(rs.getString(3));
                m.setCategory(rs.getString(4));
                m.setDescription(rs.getString(5));
                m.setPrice(rs.getDouble(6));
                m.setManufacturer(rs.getString(7));
                list.add(m);
            }
        } catch (Exception e)
        { 
        	e.printStackTrace(); 
        	}
        return list;

	}

	@Override
	public List<Medicine> searchMedicineByCategory(String category) {
		List<Medicine> list = new ArrayList<>();
        try {
            Connection con=DBUtility.getconnection();
            String sql = "SELECT * FROM medicine WHERE category=?";
            PreparedStatement ps = con.prepareStatement(sql);
            ps.setString(1, category);
            ResultSet rs = ps.executeQuery();

            while (rs.next()) {
                Medicine m = new Medicine();
                m.setMedicineId(rs.getInt("medicine_id"));
                m.setMedicineName(rs.getString("medicine_name"));
                m.setType(rs.getString("type"));
                m.setCategory(rs.getString("category"));
                m.setDescription(rs.getString("description"));
                m.setPrice(rs.getDouble("price"));
                m.setManufacturer(rs.getString("manufacturer"));
                list.add(m);
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return list;
	}
	
	

}
