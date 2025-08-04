/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package lms;

import javax.swing.*;

public class AdminDashboard {
    private JFrame frame;

    public AdminDashboard() {
        frame = new JFrame("Admin Dashboard");
        JButton memberManagementButton = new JButton("Member Management");
        JButton bookManagementButton = new JButton("Book Management");
        JButton logoutButton = new JButton("Logout");

        JPanel panel = new JPanel();
        panel.add(memberManagementButton);
        panel.add(bookManagementButton);
        panel.add(logoutButton);

        frame.add(panel);
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        frame.pack();
        frame.setLocationRelativeTo(null);
        frame.setVisible(true);

        memberManagementButton.addActionListener(e -> {
            new MemberManagementView();
            frame.dispose();
        });

        bookManagementButton.addActionListener(e -> {
            new BookManagementView();
            frame.dispose();
        });

        logoutButton.addActionListener(e -> {
            new LoginView();
            frame.dispose();
        });
    }
}

