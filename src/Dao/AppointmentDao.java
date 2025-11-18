package Dao;

import java.util.List;

import POJO.Appointment;

public interface AppointmentDao {
	
	
	 boolean bookAppointment(Appointment appointment);

	    Appointment getAppointmentById(int appointmentId);

	    List<Appointment> getAllAppointments();

	    boolean updateAppointmentStatus(String status, int appointmentId);

	    List<Appointment> getAppointmentsByPatientId(int patientId); // changed f


}
