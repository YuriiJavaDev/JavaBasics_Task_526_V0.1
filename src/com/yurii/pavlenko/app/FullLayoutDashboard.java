package com.yurii.pavlenko.app;

import javax.swing.BorderFactory;
import javax.swing.JButton;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JPanel;
import javax.swing.JPasswordField;
import javax.swing.JTextField;
import javax.swing.SwingUtilities;
import java.awt.BorderLayout;
import java.awt.Color;
import java.awt.FlowLayout;
import java.awt.Font;
import java.awt.GridLayout;

/**
 * Custom frame architecture isolating complete multi-directional layout nesting combinations.
 */
public class FullLayoutDashboard extends JFrame {

    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> {
            FullLayoutDashboard app = new FullLayoutDashboard();
            app.setVisible(true);
        });
    }

    /**
     * Constructs the comprehensive master window layout and links nested directional component blocks.
     */
    public FullLayoutDashboard() {
        super("Complete Enterprise Dashboard Matrix");

        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setSize(850, 220);
        setLocationRelativeTo(null);

        // Enforce explicit BorderLayout onto the frame root layer
        setLayout(new BorderLayout());

        // Configuration for the NORTH zone: Header Text
        JLabel titleLabel = new JLabel("Login System", JLabel.CENTER);
        titleLabel.setFont(new Font("Arial", Font.BOLD, 18));
        add(titleLabel, BorderLayout.NORTH);

        // Configuration for the WEST zone: Vertical Control Toolbar Panel
        // Create a grid layout with exactly 2 rows, 1 column, and structural padding gaps
        JPanel navigationPanel = new JPanel(new GridLayout(2, 1, 0, 10));
        navigationPanel.setBorder(BorderFactory.createTitledBorder("Nav"));

        JButton upButton = new JButton("Up");
        JButton downButton = new JButton("Down");

        navigationPanel.add(upButton);
        navigationPanel.add(downButton);

        // Mount the toolbar into the western frame coordinate zone
        add(navigationPanel, BorderLayout.WEST);

        // Configuration for the CENTER zone: Inline FlowLayout Input Form
        JPanel formPanel = new JPanel(new FlowLayout(FlowLayout.CENTER, 10, 30));

        JLabel userLabel = new JLabel("Username");
        JTextField userField = new JTextField(10);

        JLabel passLabel = new JLabel("Password");
        JPasswordField passField = new JPasswordField(10);

        JButton loginButton = new JButton("Login");

        formPanel.add(userLabel);
        formPanel.add(userField);
        formPanel.add(passLabel);
        formPanel.add(passField);
        formPanel.add(loginButton);

        add(formPanel, BorderLayout.CENTER);

        // Configuration for the EAST zone: Aligned Telemetry Sidebar Panel
        JPanel sidebarPanel = new JPanel(new GridLayout(3, 2, 10, 5));
        sidebarPanel.setBorder(BorderFactory.createTitledBorder("System Status"));

        sidebarPanel.add(new JLabel("Server:"));
        JLabel serverValue = new JLabel("Active");
        serverValue.setForeground(new Color(0, 150, 0));
        sidebarPanel.add(serverValue);

        sidebarPanel.add(new JLabel("Users:"));
        sidebarPanel.add(new JLabel("5"));

        sidebarPanel.add(new JLabel("Mode:"));
        sidebarPanel.add(new JLabel("Admin"));

        add(sidebarPanel, BorderLayout.EAST);

        // Configuration for the SOUTH zone: Status Monitor
        JLabel statusLabel = new JLabel("Status: Not logged in", JLabel.LEFT);
        statusLabel.setFont(new Font("Arial", Font.PLAIN, 12));
        add(statusLabel, BorderLayout.SOUTH);
    }
}