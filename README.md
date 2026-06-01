# Component Event Interaction: Complete Multi-Panel Layout (JavaBasics_Task_526_V0.1)

## 📖 Description
In advanced enterprise desktop client designs, achieving a symmetrical, feature-rich interface requires utilizing all primary directional domains of a root layout canvas. This project finalizes the composite dashboard design by populating the unallocated **`BorderLayout.WEST`** boundary. By nesting a dedicated navigation toolbar panel operating on a vertical **`GridLayout(2, 1)`** matrix, the frame integrates explicit navigation triggers ("Up" and "Down" buttons) directly opposite the eastern telemetry tracker. This configuration completes a balanced, fully responsive user control dashboard, proving the scalability of structured layout nesting within Java Swing.

## 📋 Requirements Compliance
- **Left Navigation Integration (`WEST`)**: Mounted a new navigation control layout into the western boundary.
- **Vertical Grid Alignment**: Structured control commands inside a strict `2x1` column cell grid layout.
- **Independent Layout Nesting**: Maintained three separate sub-panels (`WEST`, `CENTER`, `EAST`) operating under unique, independent layout rules inside a singular root window.
- **Symmetrical UI Balancing**: Achieved stable scaling proportions across all compass fields during screen resize operations.

## 🚀 Architectural Stack
- Java 17+ (Java AWT Layout Managers, Java Swing)

## 🏗️ Implementation Details
- **FullLayoutDashboard**: Master execution frame orchestrating layout zones, setting border paddings, and wiring independent UI blocks.

## 📋 Expected result
- **NORTH**: Centered app title.
- **WEST**: Vertical block with "Up" and "Down" buttons.
- **CENTER**: Horizontal user authentication form rows.
- **EAST**: Aligned system status parameters table.
- **SOUTH**: Active session connection status monitor tracking text.

## 💻 Code Example

Project Structure:

    JavaBasics_Task_526/
    ├── src/
    │   └── com/yurii/pavlenko/
    │                 └── app/
    │                     └── FullLayoutDashboard.java
    ├── LICENSE
    ├── TASK.md
    ├── THEORY.md
    └── README.md

Code
```java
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

public class FullLayoutDashboard extends JFrame {

    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> {
            FullLayoutDashboard app = new FullLayoutDashboard();
            app.setVisible(true);
        });
    }

    public FullLayoutDashboard() {
        super("Complete Enterprise Dashboard Matrix");

        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setSize(850, 220);
        setLocationRelativeTo(null);

        setLayout(new BorderLayout());

        JLabel titleLabel = new JLabel("Login System", JLabel.CENTER);
        titleLabel.setFont(new Font("Arial", Font.BOLD, 18));
        add(titleLabel, BorderLayout.NORTH);

        JPanel navigationPanel = new JPanel(new GridLayout(2, 1, 0, 10));
        navigationPanel.setBorder(BorderFactory.createTitledBorder("Nav"));

        JButton upButton = new JButton("Up");
        JButton downButton = new JButton("Down");

        navigationPanel.add(upButton);
        navigationPanel.add(downButton);

        add(navigationPanel, BorderLayout.WEST);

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

        JLabel statusLabel = new JLabel("Status: Not logged in", JLabel.LEFT);
        statusLabel.setFont(new Font("Arial", Font.PLAIN, 12));
        add(statusLabel, BorderLayout.SOUTH);
    }
}
```

## ⚖️ License
This project is licensed under the **MIT License**.

Copyright (c) 2026 Yurii Pavlenko

Permission is hereby granted, free of charge, to any person obtaining a copy of this software and associated documentation files...

License: [MIT](LICENSE)
