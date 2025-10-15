package dao;

import Model.Billing;
import java.sql.*;
import java.util.*;

public class BillingDAO {

    public boolean generateBill(Billing billing) {
        String query = "INSERT INTO billing(patient_id, app_id, total_amount, payment_status) VALUES (?, ?, ?, ?)";
        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(query)) {
            ps.setInt(1, billing.getPatientId());
            ps.setInt(2, billing.getAppId());
            ps.setDouble(3, billing.getTotalAmount());
            ps.setString(4, billing.getPayment_status());
            return ps.executeUpdate() > 0;
        } catch (SQLException e) {
        	 System.out.println("Error Occured " +e.getMessage());
        }
        return false;
    }

    public List<Billing> getAllBills() {
        List<Billing> list = new ArrayList<>();
        String query = "SELECT * FROM billing";
        try (Connection con = DBConnection.getConnection();
             Statement st = con.createStatement();
             ResultSet rs = st.executeQuery(query)) {
            while (rs.next()) {
                Billing b = new Billing(
                        rs.getInt("bill_id"),
                        rs.getInt("patient_id"),
                        rs.getInt("app_id"),
                        rs.getDouble("total_amount"),
                        rs.getString("payment_status")
                );
                list.add(b);
            }
        } catch (SQLException e) {
        	 System.out.println("Error Occured " +e.getMessage());
        }
        return list;
    }

    public boolean deleteBill(int billId) {
        String query = "DELETE FROM billing WHERE bill_id=?";
        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(query)) {
            ps.setInt(1, billId);
            return ps.executeUpdate() > 0;
        } catch (SQLException e) {
        	 System.out.println("Error Occured " +e.getMessage());
        }
        return false;
    }
}
