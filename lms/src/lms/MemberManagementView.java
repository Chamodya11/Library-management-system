/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package lms;

import javax.swing.*;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;

public class MemberManagementView {
    private JFrame frame;

    public MemberManagementView() {
        frame = new JFrame("Member Management");

        JButton addMemberButton = new JButton("Add Member");
        JButton viewMembersButton = new JButton("View Members");
        JButton backButton = new JButton("Back");

        JPanel panel = new JPanel();
        panel.add(addMemberButton);
        panel.add(viewMembersButton);
        panel.add(backButton);

        frame.add(panel);
        frame.setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);
        frame.pack();
        frame.setLocationRelativeTo(null);
        frame.setVisible(true);

        addMemberButton.addActionListener(e -> {
            String memberID = JOptionPane.showInputDialog("Enter Member ID:");
            String name = JOptionPane.showInputDialog("Enter Name:");
            String contactInfo = JOptionPane.showInputDialog("Enter Contact Info:");
            String cardNumber = JOptionPane.showInputDialog("Enter Card Number:");
            String expirationDate = JOptionPane.showInputDialog("Enter Expiration Date (YYYY-MM-DD):");

            try (Connection connection = DBConnection.getConnection()) {
                String sql = "INSERT INTO members (memberID, name, contactInfo, cardNumber, expirationDate) VALUES (?, ?, ?, ?, ?)";
                PreparedStatement statement = connection.prepareStatement(sql);
                statement.setString(1, memberID);
                statement.setString(2, name);
                statement.setString(3, contactInfo);
                statement.setString(4, cardNumber);
                statement.setString(5, expirationDate);
                statement.executeUpdate();
                JOptionPane.showMessageDialog(frame, "Member added successfully!");
            } catch (Exception ex) {
                JOptionPane.showMessageDialog(frame, "Error: " + ex.getMessage());
            }
        });

        viewMembersButton.addActionListener(e -> {
            try (Connection connection = DBConnection.getConnection()) {
                String sql = "SELECT * FROM members";
                PreparedStatement statement = connection.prepareStatement(sql);
                ResultSet resultSet = statement.executeQuery();

                StringBuilder result = new StringBuilder();
                while (resultSet.next()) {
                    result.append("ID: ").append(resultSet.getString("memberID"))
                          .append(", Name: ").append(resultSet.getString("name"))
                          .append(", Contact: ").append(resultSet.getString("contactInfo"))
                          .append("\n");
                }

                JOptionPane.showMessageDialog(frame, result.length() > 0 ? result.toString() : "No members found!");
            } catch (Exception ex) {
                JOptionPane.showMessageDialog(frame, "Error: " + ex.getMessage());
            }
        });

        backButton.addActionListener(e -> {
            new AdminDashboard();
            frame.dispose();
        });
    }
}
