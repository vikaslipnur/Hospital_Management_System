package IMPL;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.Statement;
import java.sql.Timestamp;
import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;

import Dao.AppointmentDao;
import POJO.Appointment;
import Utility.DBUtility;

public class AppointmentDaoIMPL implements AppointmentDao {

    @Override
    public boolean bookAppointment(Appointment appointment) {
        String sql = "INSERT INTO appointment(patientId, appointmentDate, doctorName, status) VALUES(?,?,?,?)";
        try (Connection con = DBUtility.getconnection();
             PreparedStatement ps = con.prepareStatement(sql)) {

            LocalDateTime dt = appointment.getAppointmentDate();
            if (dt == null) dt = LocalDateTime.now();

            ps.setInt(1, appointment.getPatientId());
            ps.setTimestamp(2, Timestamp.valueOf(dt));
            ps.setString(3, appointment.getDoctorName());
            ps.setString(4, appointment.getStatus());

            return ps.executeUpdate()> 0;

        } catch (Exception e) {
            e.printStackTrace();
        }
        return false;
    }

    @Override
    public Appointment getAppointmentById(int appointmentId) {
        String sql = "SELECT * FROM appointment WHERE appointmentId=?";
        try (Connection con = DBUtility.getconnection();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setInt(1, appointmentId);
            ResultSet rs = ps.executeQuery();

            if (rs.next()) {
                Appointment a = new Appointment();
                a.setAppointmentId(rs.getInt("appointmentId"));
                a.setPatientId(rs.getInt("patientId"));
                a.setAppointmentDate(rs.getTimestamp("appointmentDate").toLocalDateTime());
                a.setDoctorName(rs.getString("doctorName"));
                a.setStatus(rs.getString("status"));
                return a;
            }

        } catch (Exception e) {
            e.printStackTrace();
        }
        return null;
    }

    @Override
    public List<Appointment> getAllAppointments() {
        List<Appointment> list = new ArrayList<>();
        String sql = "SELECT * FROM appointment";
        try (Connection con = DBUtility.getconnection();
             Statement st = con.createStatement();
             ResultSet rs = st.executeQuery(sql)) {

            while (rs.next()) {
                Appointment a = new Appointment();
                a.setAppointmentId(rs.getInt("appointmentId"));
                a.setPatientId(rs.getInt("patientId"));
                a.setAppointmentDate(rs.getTimestamp("appointmentDate").toLocalDateTime());
                a.setDoctorName(rs.getString("doctorName"));
                a.setStatus(rs.getString("status"));
                list.add(a);
            }

        } catch (Exception e) {
            e.printStackTrace();
        }
        return list;
    }

    @Override
    public boolean updateAppointmentStatus(String status, int appointmentId) {
        String sql = "UPDATE appointment SET status=? WHERE appointmentId=?";
        try (Connection con = DBUtility.getconnection();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setString(1, status);
            ps.setInt(2, appointmentId);

            return ps.executeUpdate() > 0;

        } catch (Exception e) {
            e.printStackTrace();
        }
        return false;
    }

    @Override
    public List<Appointment> getAppointmentsByPatientId(int patientId) {
        List<Appointment> list = new ArrayList<>();
        String sql = "SELECT * FROM appointment WHERE patientId=?";
        try (Connection con = DBUtility.getconnection();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setInt(1, patientId);
            ResultSet rs = ps.executeQuery();

            while (rs.next()) {
                Appointment a = new Appointment();
                a.setAppointmentId(rs.getInt("appointmentId"));
                a.setPatientId(rs.getInt("patientId"));
                a.setAppointmentDate(rs.getTimestamp("appointmentDate").toLocalDateTime());
                a.setDoctorName(rs.getString("doctorName"));
                a.setStatus(rs.getString("status"));
                list.add(a);
            }

        } catch (Exception e) {
            e.printStackTrace();
        }
        return list;
	
    }
}
