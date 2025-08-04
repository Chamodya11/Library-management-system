/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package lms;
import javax.swing.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

public class LoginView {
    private JFrame frame;
    private JTextField usernameField;
    private JPasswordField passwordField;
    private JButton adminButton;
    private JButton memberButton;

    public LoginView() {
        frame = new JFrame("Library Management System Login");
        usernameField = new JTextField(15);
        passwordField = new JPasswordField(15);
        adminButton = new JButton("Admin Login");
        memberButton = new JButton("Member Login");

        JPanel panel = new JPanel();
        panel.add(new JLabel("Username:"));
        panel.add(usernameField);
        panel.add(new JLabel("Password:"));
        panel.add(passwordField);
        panel.add(adminButton);
        panel.add(memberButton);

        frame.add(panel);
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        frame.pack();
        frame.setLocationRelativeTo(null);
        frame.setVisible(true);

        adminButton.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent e) {
                String username = usernameField.getText();
                String password = new String(passwordField.getPassword());
                if (LoginController.authenticateUser(username, password, "admin")) {
                    new AdminDashboard();
                    frame.dispose();
                } else {
                    JOptionPane.showMessageDialog(frame, "Invalid Admin Credentials");
                }
            }
        });

        memberButton.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent e) {
                String username = usernameField.getText();
                String password = new String(passwordField.getPassword());
                if (LoginController.authenticateUser(username, password, "member")) {
                    new MemberManagementView();
                    frame.dispose();
                } else {
                    JOptionPane.showMessageDialog(frame, "Invalid Member Credentials");
                }
            }
        });
    }
}
