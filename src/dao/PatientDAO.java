package dao;

import Model.Patient;
import java.sql.*;
import java.util.*;

public class PatientDAO {

    public boolean addPatient(Patient patient) {
        String query = "INSERT INTO patient(name, age, gender, address, phone, disease) VALUES (?, ?, ?, ?, ?, ?)";
        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(query)) {
            ps.setString(1, patient.getName());
            ps.setInt(2, patient.getAge());
            ps.setString(3, patient.getGender());
            ps.setString(4, patient.getAddress());
            ps.setString(5, patient.getPhone());
            ps.setString(6, patient.getDisease());
            return ps.executeUpdate() > 0;
        } catch (SQLException e) {
        	 System.out.println("Error Occured" +e.getMessage());
        }
        return false;
    }

    public List<Patient> getAllPatients() {
        List<Patient> list = new ArrayList<>();
        String query = "SELECT * FROM patient";
        try (Connection con = DBConnection.getConnection();
             Statement st = con.createStatement();
             ResultSet rs = st.executeQuery(query)) {
            while (rs.next()) {
                Patient p = new Patient(
                        rs.getInt("patient_id"),
                        rs.getString("name"),
                        rs.getInt("age"),
                        rs.getString("gender"),
                        rs.getString("address"),
                        rs.getString("phone"),
                        rs.getString("disease")
                );
                list.add(p);
            }
        } catch (SQLException e) {
        	 System.out.println("Error Occured" +e.getMessage());
        }
        return list;
    }

    public boolean updatePatient(Patient patient) {
        String query = "UPDATE patient SET name=?, age=?, gender=?, address=?, phone=?, disease=? WHERE patient_id=?";
        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(query)) {
            ps.setString(1, patient.getName());
            ps.setInt(2, patient.getAge());
            ps.setString(3, patient.getGender());
            ps.setString(4, patient.getAddress());
            ps.setString(5, patient.getPhone());
            ps.setString(6, patient.getDisease());
            ps.setInt(7, patient.getPatientId());
            return ps.executeUpdate() > 0;
        } catch (SQLException e) {
        	 System.out.println("Error Occured" +e.getMessage());
        }
        return false;
    }

    public boolean deletePatient(int patientId) {
        String query = "DELETE FROM patient WHERE patient_id=?";
        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(query)) {
            ps.setInt(1, patientId);
            return ps.executeUpdate() > 0;
        } catch (SQLException e) {
        	System.out.println("Error Occured" +e.getMessage());
        }
        return false;
    }
}
