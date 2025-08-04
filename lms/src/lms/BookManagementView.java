
package lms;

import javax.swing.*;
import java.awt.*;
import java.awt.event.*;
import java.sql.*;

public class BookManagementView {
    private JFrame frame;
    private JTextField titleField, authorField, yearField;
    private JButton addBookButton, backButton;

    public BookManagementView() {
        frame = new JFrame("Book Management");
        frame.setLayout(new FlowLayout());

        JLabel titleLabel = new JLabel("Title:");
        titleField = new JTextField(20);
        JLabel authorLabel = new JLabel("Author:");
        authorField = new JTextField(20);
        JLabel yearLabel = new JLabel("Year Published:");
        yearField = new JTextField(20);

        addBookButton = new JButton("Add Book");
        backButton = new JButton("Back");

        frame.add(titleLabel);
        frame.add(titleField);
        frame.add(authorLabel);
        frame.add(authorField);
        frame.add(yearLabel);
        frame.add(yearField);
        frame.add(addBookButton);
        frame.add(backButton);

        addBookButton.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent e) {
                addBook();
            }
        });

        backButton.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent e) {
                frame.dispose();  // Close the current frame
                new AdminDashboard();  // Go back to the admin dashboard
            }
        });

        frame.setSize(300, 300);
        frame.setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);
        frame.setLocationRelativeTo(null); // Center the frame
        frame.setVisible(true);
    }

    private void addBook() {
        String title = titleField.getText();
        String author = authorField.getText();
        String year = yearField.getText();

        if (title.isEmpty() || author.isEmpty() || year.isEmpty()) {
            JOptionPane.showMessageDialog(frame, "Please fill in all fields");
            return;
        }

        // Insert book into database
        try {
            Connection conn = DBConnection.getConnection();
            String sql = "INSERT INTO books (title, author, year_published) VALUES (?, ?, ?)";
            PreparedStatement stmt = conn.prepareStatement(sql);
            stmt.setString(1, title);
            stmt.setString(2, author);
            stmt.setInt(3, Integer.parseInt(year));
            stmt.executeUpdate();
            JOptionPane.showMessageDialog(frame, "Book added successfully");
            titleField.setText("");
            authorField.setText("");
            yearField.setText("");
        } catch (SQLException ex) {
            ex.printStackTrace();
            JOptionPane.showMessageDialog(frame, "Error adding book: " + ex.getMessage());
        }
    }
}
