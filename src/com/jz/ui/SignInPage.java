package com.jz.ui;

import com.jz.auth.Session;
import com.jz.db.Database;
import java.awt.Component;
import java.awt.Dimension;
import java.sql.ResultSet;
import java.sql.SQLException;
import javax.swing.BorderFactory;
import javax.swing.Box;
import javax.swing.BoxLayout;
import javax.swing.JButton;
import javax.swing.JLabel;
import javax.swing.JOptionPane;
import javax.swing.JPanel;
import javax.swing.JPasswordField;
import javax.swing.JTextField;

public class SignInPage extends JPanel {

    public SignInPage(MainFrame parent) {
        setLayout(new BoxLayout(this, BoxLayout.Y_AXIS));
        setBackground(Theme.BACKGROUND);
        setBorder(BorderFactory.createEmptyBorder(20, 30, 20, 30));

        JLabel heading = new JLabel("Sign In");
        heading.setFont(Theme.FONT_HEADING);
        heading.setForeground(Theme.FOREGROUND);
        heading.setAlignmentX(Component.CENTER_ALIGNMENT);

        JTextField emailField = createInput("Email");
        JPasswordField passwordField = createPassword("Password");

        JButton loginBtn = createButton("Login");
        JButton backBtn = createSecondaryButton("Back to Home");

        // === ACTIONS ===
        loginBtn.addActionListener(e -> {
            String email = emailField.getText().trim();
            String password = new String(passwordField.getPassword()).trim();

            if (email.isEmpty() || password.isEmpty()) {
                JOptionPane.showMessageDialog(this, "Please enter both email and password.", "Error", JOptionPane.ERROR_MESSAGE);
                return;
            }

            try (ResultSet rs = Database.findUserByEmail(email)) {
                if (rs != null && rs.next()) {
                    String storedPassword = rs.getString("password");
                    if (storedPassword.equals(password)) {
                        Session.setEmail(email);
                        JOptionPane.showMessageDialog(this, "Welcome back " + rs.getString("full_name") + "!", "Success", JOptionPane.INFORMATION_MESSAGE);
                        parent.showPage(MainFrame.CATEGORY_SELECTION);
                    } else {
                        JOptionPane.showMessageDialog(this, "Incorrect password.", "Error", JOptionPane.ERROR_MESSAGE);
                    }
                } else {
                    JOptionPane.showMessageDialog(this, "User not found.", "Error", JOptionPane.ERROR_MESSAGE);
                }
            } catch (SQLException ex) {
                JOptionPane.showMessageDialog(this, "Login failed: " + ex.getMessage(), "Error", JOptionPane.ERROR_MESSAGE);
            }
        });

        backBtn.addActionListener(e -> parent.showPage(MainFrame.HOME));

        add(heading);
        add(Box.createVerticalStrut(20));
        add(emailField);
        add(Box.createVerticalStrut(10));
        add(passwordField);
        add(Box.createVerticalStrut(20));
        add(loginBtn);
        add(Box.createVerticalStrut(10));
        add(backBtn);
    }

    private JTextField createInput(String placeholder) {
        JTextField field = new JTextField();
        field.setMaximumSize(new Dimension(Integer.MAX_VALUE, 40));
        field.setFont(Theme.FONT_SANS);
        field.setBorder(BorderFactory.createTitledBorder(placeholder));
        field.setBackground(Theme.INPUT);
        field.setForeground(Theme.FOREGROUND);
        return field;
    }

    private JPasswordField createPassword(String placeholder) {
        JPasswordField field = new JPasswordField();
        field.setMaximumSize(new Dimension(Integer.MAX_VALUE, 40));
        field.setFont(Theme.FONT_SANS);
        field.setBorder(BorderFactory.createTitledBorder(placeholder));
        field.setBackground(Theme.INPUT);
        field.setForeground(Theme.FOREGROUND);
        return field;
    }

    private JButton createButton(String text) {
        JButton btn = new JButton(text);
        btn.setFont(Theme.FONT_SANS);
        btn.setBackground(Theme.PRIMARY);
        btn.setForeground(Theme.PRIMARY_FOREGROUND);
        btn.setBorder(BorderFactory.createEmptyBorder(10, 16, 10, 16));
        btn.setFocusPainted(false);
        btn.setAlignmentX(Component.CENTER_ALIGNMENT);
        return btn;
    }

    private JButton createSecondaryButton(String text) {
        JButton btn = new JButton(text);
        btn.setFont(Theme.FONT_SANS);
        btn.setBackground(Theme.SECONDARY);
        btn.setForeground(Theme.SECONDARY_FOREGROUND);
        btn.setBorder(BorderFactory.createLineBorder(Theme.BORDER));
        btn.setFocusPainted(false);
        btn.setAlignmentX(Component.CENTER_ALIGNMENT);
        return btn;
    }
}
