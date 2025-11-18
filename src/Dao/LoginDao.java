package Dao;

public interface LoginDao {

	boolean patientLogin(int patientId, String password);

    boolean adminLogin(String adminUsername, String adminPassword);


}
