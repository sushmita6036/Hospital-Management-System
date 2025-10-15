package dao;

import Model.Admin;
import java.sql.*;
import java.util.*;

public class AdminDAO {

    public boolean addAdmin(Admin admin) {
        String query = "INSERT INTO admin(name, username, password) VALUES (?, ?, ?)";
        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(query)) {
            ps.setString(1, admin.getName());
            ps.setString(2, admin.getUsername());
            ps.setString(3, admin.getPassword());
            return ps.executeUpdate() > 0;
        } catch (SQLException e) {
        	 System.out.println("Error Occured" +e.getMessage());
        }
        return false;
    }

    public List<Admin> getAllAdmins() {
        List<Admin> list = new ArrayList<>();
        String query = "SELECT * FROM admin";
        try (Connection con = DBConnection.getConnection();
             Statement st = con.createStatement();
             ResultSet rs = st.executeQuery(query)) {
            while (rs.next()) {
                Admin a = new Admin(rs.getInt("admin_id"), rs.getString("name"),
                                    rs.getString("username"), rs.getString("password"));
                list.add(a);
            }
        } catch (SQLException e) {
        	System.out.println("Error Occured" +e.getMessage());
        }
        return list;
    }

    public boolean deleteAdmin(int adminId) {
        String query = "DELETE FROM admin WHERE admin_id = ?";
        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(query)) {
            ps.setInt(1, adminId);
            return ps.executeUpdate() > 0;
        } catch (SQLException e) {
        	System.out.println("Error Occured" +e.getMessage());
        }
        return false;
    }
}
