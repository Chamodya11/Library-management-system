
package lms;
import javax.swing.*;
import java.sql.*;

public class LMSMain {
    public static void main(String[] args) {
        // Try connecting to the database first
        try (Connection conn = DBConnection.getConnection()) {
            if (conn != null) {
                System.out.println("Connected to the database successfully.");
            } else {
                System.out.println("Failed to connect to the database.");
                JOptionPane.showMessageDialog(null, "Failed to connect to the database. Please check your connection settings.");
                return;  // Stop further execution if DB connection fails
            }
        } catch (SQLException e) {
            e.printStackTrace();
            JOptionPane.showMessageDialog(null, "Error: " + e.getMessage());
            return;  // Stop further execution if there's an exception
        }

        // If DB connection is successful, continue with the login screen
        SwingUtilities.invokeLater(() -> {
            LoginView loginView = new LoginView();
            new LoginController(loginView);
        });
    }
}
