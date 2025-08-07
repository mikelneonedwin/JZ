package com.jz.ui;

import com.jz.auth.Session;
import com.jz.db.Database;
import java.awt.Component;
import java.awt.Dimension;
import javax.swing.BorderFactory;
import javax.swing.Box;
import javax.swing.BoxLayout;
import javax.swing.JButton;
import javax.swing.JLabel;
import javax.swing.JOptionPane;
import javax.swing.JPanel;
import javax.swing.JPasswordField;
import javax.swing.JTextField;

public class SignUpPage extends JPanel {

    public SignUpPage(MainFrame parent) {
        setLayout(new BoxLayout(this, BoxLayout.Y_AXIS));
        setBackground(Theme.BACKGROUND);
        setBorder(BorderFactory.createEmptyBorder(20, 30, 20, 30));

        JLabel heading = new JLabel("Create an Account");
        heading.setFont(Theme.FONT_HEADING);
        heading.setForeground(Theme.FOREGROUND);
        heading.setAlignmentX(Component.CENTER_ALIGNMENT);

        JTextField fullNameField = createInput("Full Name");
        JTextField emailField = createInput("Email");
        JPasswordField passwordField = createPassword("Password");
        JPasswordField confirmPasswordField = createPassword("Confirm Password");

        JButton registerBtn = createButton("Register");
        JButton backBtn = createSecondaryButton("Back to Home");

        // === ACTIONS ===
        registerBtn.addActionListener(e -> {
            String fullName = fullNameField.getText().trim();
            String email = emailField.getText().trim();
            String password = new String(passwordField.getPassword()).trim();
            String confirmPassword = new String(confirmPasswordField.getPassword()).trim();

            if (fullName.isEmpty() || email.isEmpty() || password.isEmpty() || confirmPassword.isEmpty()) {
                JOptionPane.showMessageDialog(this, "All fields are required.", "Error", JOptionPane.ERROR_MESSAGE);
                return;
            }

            if (!password.equals(confirmPassword)) {
                JOptionPane.showMessageDialog(this, "Passwords do not match.", "Error", JOptionPane.ERROR_MESSAGE);
                return;
            }

            boolean success = Database.createUser(fullName, email, password);
            if (success) {
//                TODO remove this
                JOptionPane.showMessageDialog(this, "Welcome to JZ " + fullName + "!", "Success", JOptionPane.INFORMATION_MESSAGE);
                Session.setEmail(email);
                parent.showPage(MainFrame.CATEGORY_SELECTION);
            } else {
                JOptionPane.showMessageDialog(this, "Error creating account. Email may already be in use.", "Error", JOptionPane.ERROR_MESSAGE);
            }
        });

        backBtn.addActionListener(e -> parent.showPage(MainFrame.HOME));

        add(heading);
        add(Box.createVerticalStrut(20));
        add(fullNameField);
        add(Box.createVerticalStrut(10));
        add(emailField);
        add(Box.createVerticalStrut(10));
        add(passwordField);
        add(Box.createVerticalStrut(10));
        add(confirmPasswordField);
        add(Box.createVerticalStrut(20));
        add(registerBtn);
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
