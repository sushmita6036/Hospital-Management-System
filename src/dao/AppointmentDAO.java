package dao;

import Model.Appointment;
import java.sql.*;
import java.util.*;

public class AppointmentDAO {

    public boolean bookAppointment(Appointment appointment) {
        String query = "INSERT INTO appointment(patient_id, doctor_id, date, time) VALUES (?, ?, ?, ?)";
        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(query)) {
            ps.setInt(1, appointment.getPatientId());
            ps.setInt(2, appointment.getDoctorId());
            ps.setString(3, appointment.getDate());
            ps.setString(4, appointment.getTime());
            return ps.executeUpdate() > 0;
        } catch (SQLException e) {
           System.out.println("Error Occured" +e.getMessage());
        }
        return false;
    }

    public List<Appointment> getAllAppointments() {
        List<Appointment> list = new ArrayList<>();
        String query = "SELECT * FROM appointment";
        try (Connection con = DBConnection.getConnection();
             Statement st = con.createStatement();
             ResultSet rs = st.executeQuery(query)) {
            while (rs.next()) {
                Appointment a = new Appointment(
                        rs.getInt("app_id"),
                        rs.getInt("patient_id"),
                        rs.getInt("doctor_id"),
                        rs.getString("date"),
                        rs.getString("time")
                );
                list.add(a);
            }
        } catch (SQLException e) {
        	 System.out.println("Error Occured" +e.getMessage());
        }
        return list;
    }

    public boolean updateAppointment(Appointment appointment) {
        String query = "UPDATE appointment SET patient_id=?, doctor_id=?, date=?, time=?, WHERE app_id=?";
        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(query)) {
            ps.setInt(1, appointment.getPatientId());
            ps.setInt(2, appointment.getDoctorId());
            ps.setString(3, appointment.getDate());
            ps.setString(4, appointment.getTime());
            ps.setInt(6, appointment.getAppId());
            return ps.executeUpdate() > 0;
        } catch (SQLException e) {
        	 System.out.println("Error Occured" +e.getMessage());
        }
        return false;
    }

    public boolean cancelAppointment(int appId) {
        String query = "DELETE FROM appointment WHERE app_id=?";
        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(query)) {
            ps.setInt(1, appId);
            return ps.executeUpdate() > 0;
        } catch (SQLException e) {
        	 System.out.println("Error Occured" +e.getMessage());
        }
        return false;
    }
}
