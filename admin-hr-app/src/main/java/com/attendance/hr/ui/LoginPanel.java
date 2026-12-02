package com.attendance.hr.ui;

import javax.swing.BorderFactory;
import javax.swing.JButton;
import javax.swing.JLabel;
import javax.swing.JOptionPane;
import javax.swing.JPanel;
import javax.swing.JPasswordField;
import javax.swing.JTextField;
import java.awt.Color;
import java.awt.Cursor;
import java.awt.Dimension;
import java.awt.GridBagConstraints;
import java.awt.GridBagLayout;
import java.awt.Insets;

public class LoginPanel extends JPanel {

    private final JTextField usernameField = new JTextField();
    private final JPasswordField passwordField = new JPasswordField();
    private final JButton loginButton = new JButton("Login");
    private final JButton forgotButton = new JButton("Forgot Password?");

    public LoginPanel() {
        setLayout(new GridBagLayout());
        setBackground(new Color(245, 247, 250));

        // بطاقة بيضاء في وسط الشاشة
        JPanel card = new JPanel(new GridBagLayout());
        card.setBackground(Color.WHITE);
        card.setBorder(BorderFactory.createCompoundBorder(
                BorderFactory.createLineBorder(new Color(225, 228, 232)),
                BorderFactory.createEmptyBorder(30, 40, 30, 40)));
        card.setPreferredSize(new Dimension(400, 430));

        GridBagConstraints c = new GridBagConstraints();
        c.gridx = 0;
        c.fill = GridBagConstraints.HORIZONTAL;
        c.weightx = 1;
        c.insets = new Insets(6, 0, 6, 0);

        JLabel title = new JLabel("Employee Attendance System");
        title.setFont(title.getFont().deriveFont(java.awt.Font.BOLD, 20f));
        title.setHorizontalAlignment(JLabel.CENTER);
        c.gridy = 0;
        card.add(title, c);

        JLabel subtitle = new JLabel("Admin / HR Login");
        subtitle.setForeground(Color.GRAY);
        subtitle.setHorizontalAlignment(JLabel.CENTER);
        c.gridy = 1;
        c.insets = new Insets(0, 0, 24, 0);
        card.add(subtitle, c);

        c.insets = new Insets(6, 0, 2, 0);
        c.gridy = 2;
        card.add(new JLabel("Username"), c);

        usernameField.putClientProperty("JTextField.placeholderText", "Enter your username");
        c.gridy = 3;
        c.insets = new Insets(0, 0, 10, 0);
        card.add(usernameField, c);

        c.insets = new Insets(6, 0, 2, 0);
        c.gridy = 4;
        card.add(new JLabel("Password"), c);

        passwordField.putClientProperty("JTextField.placeholderText", "Enter your password");
        passwordField.putClientProperty("JPasswordField.showRevealButton", true);
        c.gridy = 5;
        c.insets = new Insets(0, 0, 16, 0);
        card.add(passwordField, c);

        loginButton.setBackground(new Color(37, 99, 235));
        loginButton.setForeground(Color.WHITE);
        loginButton.setFont(loginButton.getFont().deriveFont(java.awt.Font.BOLD, 14f));
        loginButton.setPreferredSize(new Dimension(100, 40));
        loginButton.setCursor(Cursor.getPredefinedCursor(Cursor.HAND_CURSOR));
        c.gridy = 6;
        card.add(loginButton, c);

        forgotButton.setBorderPainted(false);
        forgotButton.setContentAreaFilled(false);
        forgotButton.setForeground(new Color(37, 99, 235));
        forgotButton.setCursor(Cursor.getPredefinedCursor(Cursor.HAND_CURSOR));
        c.gridy = 7;
        c.insets = new Insets(8, 0, 0, 0);
        card.add(forgotButton, c);

        add(card);

        // ربط الأزرار بالأحداث
        loginButton.addActionListener(e -> handleLogin());
        passwordField.addActionListener(e -> handleLogin()); // زر Enter
        forgotButton.addActionListener(e -> JOptionPane.showMessageDialog(this,
                "Please contact the IT Department to reset your password.",
                "Forgot Password", JOptionPane.INFORMATION_MESSAGE));
    }

    private void handleLogin() {
        String username = usernameField.getText().trim();
        String password = new String(passwordField.getPassword());

        if (username.isEmpty() || password.isEmpty()) {
            JOptionPane.showMessageDialog(this,
                    "Please enter both username and password.",
                    "Missing information", JOptionPane.WARNING_MESSAGE);
            return;
        }

        // مؤقتاً: لا يوجد Backend بعد. لاحقاً نرسل طلب POST /api/auth/login
        JOptionPane.showMessageDialog(this,
                "Login form is valid.\n(Backend connection will be added later.)",
                "Login", JOptionPane.INFORMATION_MESSAGE);
    }
}
