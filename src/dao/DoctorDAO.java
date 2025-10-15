package dao;

import Model.Doctor;
import java.sql.*;
import java.util.*;

public class DoctorDAO {

    public boolean addDoctor(Doctor doctor) {
        String query = "INSERT INTO doctor(name, specialization, phone, email) VALUES (?, ?, ?, ?)";
        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(query)) {
            ps.setString(1, doctor.getName());
            ps.setString(2, doctor.getSpecialization());
            ps.setString(3, doctor.getPhone());
            ps.setString(4, doctor.getEmail());
            return ps.executeUpdate() > 0;
        } catch (SQLException e) {
        	 System.out.println("Error Occured" +e.getMessage());
        }
        return false;
    }

    public List<Doctor> getAllDoctors() {
        List<Doctor> list = new ArrayList<>();
        String query = "SELECT * FROM doctor";
        try (Connection con = DBConnection.getConnection();
             Statement st = con.createStatement();
             ResultSet rs = st.executeQuery(query)) {
            while (rs.next()) {
                Doctor d = new Doctor(rs.getInt("doctor_id"), rs.getString("name"),
                                      rs.getString("specialization"), rs.getString("phone"),
                                      rs.getString("email"));
                list.add(d);
            }
        } catch (SQLException e) {
        	 System.out.println("Error Occured" +e.getMessage());
        }
        return list;
    }

    public boolean updateDoctor(Doctor doctor) {
        String query = "UPDATE doctor SET name=?, specialization=?, phone=?, email=? WHERE doctor_id=?";
        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(query)) {
            ps.setString(1, doctor.getName());
            ps.setString(2, doctor.getSpecialization());
            ps.setString(3, doctor.getPhone());
            ps.setString(4, doctor.getEmail());
            ps.setInt(5, doctor.getDoctorId());
            return ps.executeUpdate() > 0;
        } catch (SQLException e) {
        	 System.out.println("Error Occured" +e.getMessage());
        }
        return false;
    }

    public boolean deleteDoctor(int doctorId) {
        String query = "DELETE FROM doctor WHERE doctor_id = ?";
        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(query)) {
            ps.setInt(1, doctorId);
            return ps.executeUpdate() > 0;
        } catch (SQLException e) {
        	 System.out.println("Error Occured" +e.getMessage());
        }
        return false;
    }
}
