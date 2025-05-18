package dataAcessLayer;

import model.Bill;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;

public class BillDAO {
    private Connection getConnection() throws Exception {
        return DriverManager.getConnection("jdbc:mysql://localhost:3306/warehouse", "root", "root");
    }

    public void insert(Bill bill) {
        String query = "INSERT INTO Log (clientName, productName, quantity, totalPrice) VALUES (?, ?, ?, ?)";
        try (Connection conn = getConnection();
             PreparedStatement stmt = conn.prepareStatement(query)) {
            stmt.setString(1, bill.clientName());
            stmt.setString(2, bill.productName());
            stmt.setInt(3, bill.quantity());
            stmt.setDouble(4, bill.totalPrice());
            stmt.executeUpdate();
        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}

