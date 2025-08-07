package com.jz.ui;

import java.awt.BorderLayout;
import java.awt.FlowLayout;
import java.awt.Font;
import javax.swing.BorderFactory;
import javax.swing.JButton;
import javax.swing.JLabel;
import javax.swing.JPanel;
import javax.swing.JScrollPane;
import javax.swing.JTextArea;
import javax.swing.SwingConstants;

public class HomePage extends JPanel {

    public HomePage(MainFrame parent) {
        setLayout(new BorderLayout(10, 10));
        setBackground(Theme.BACKGROUND);

        JLabel titleLabel = new JLabel("JZ", SwingConstants.CENTER);
        titleLabel.setFont(new Font("Outfit", Font.BOLD, 32));
        titleLabel.setForeground(Theme.PRIMARY_FOREGROUND);

        JTextArea description = new JTextArea(
                """
            Welcome to JZ: A Quiz Application for Developers
            
            Choose a programming language, take a timed quiz, and test your skills.
            
            Available Categories: JavaScript, CSS, HTML, PHP, JSX, JSON,
            TypeScript, Node.js, Python, Java, Ruby, Dart, Bash""");
        description.setEditable(false);
        description.setWrapStyleWord(true);
        description.setLineWrap(true);
        description.setFont(Theme.FONT_SANS);
        description.setBackground(Theme.CARD);
        description.setForeground(Theme.FOREGROUND);
        description.setBorder(BorderFactory.createCompoundBorder(
                BorderFactory.createLineBorder(Theme.BORDER),
                BorderFactory.createEmptyBorder(10, 10, 10, 10)
        ));

        JButton loginBtn = createButton("Sign In");
        JButton signupBtn = createButton("Sign Up");
        JButton aboutBtn = createButton("About");

        JPanel buttonPanel = new JPanel(new FlowLayout());
        buttonPanel.setBackground(Theme.BACKGROUND);
        buttonPanel.add(loginBtn);
        buttonPanel.add(signupBtn);
        buttonPanel.add(aboutBtn);

        add(titleLabel, BorderLayout.NORTH);
        add(new JScrollPane(description), BorderLayout.CENTER);
        add(buttonPanel, BorderLayout.SOUTH);

        loginBtn.addActionListener(e -> parent.showPage(MainFrame.SIGNIN));
        signupBtn.addActionListener(e -> parent.showPage(MainFrame.SIGNUP));
        aboutBtn.addActionListener(e -> parent.showPage(MainFrame.ABOUT));
    }

    private JButton createButton(String text) {
        JButton btn = new JButton(text);
        btn.setFont(Theme.FONT_SANS);
        btn.setBackground(Theme.PRIMARY);
        btn.setForeground(Theme.PRIMARY_FOREGROUND);
        btn.setFocusPainted(false);
        btn.setBorder(BorderFactory.createCompoundBorder(
                BorderFactory.createLineBorder(Theme.BORDER),
                BorderFactory.createEmptyBorder(8, 16, 8, 16)
        ));
        return btn;
    }
}
