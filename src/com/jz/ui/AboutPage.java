package com.jz.ui;

import java.awt.BorderLayout;
import java.awt.Color;
import java.awt.Component;
import java.awt.Dimension;
import java.awt.FlowLayout;
import java.awt.Font;
import java.awt.GridLayout;
import java.awt.Image;
import javax.swing.Box;
import javax.swing.BoxLayout;
import javax.swing.ImageIcon;
import javax.swing.JButton;
import javax.swing.JLabel;
import javax.swing.JPanel;
import javax.swing.JScrollPane;
import javax.swing.JTextArea;
import javax.swing.border.EmptyBorder;

public class AboutPage extends JPanel {

    public AboutPage(MainFrame mainFrame) {
        setLayout(new BorderLayout());
        setBackground(Color.WHITE);

        JPanel container = new JPanel();
        container.setLayout(new BoxLayout(container, BoxLayout.Y_AXIS));
        container.setBorder(new EmptyBorder(20, 20, 20, 20));
        container.setBackground(Color.WHITE);

        // SECTION PROFILE
        JPanel profilePanel = new JPanel(new FlowLayout(FlowLayout.LEFT, 20, 10));
        profilePanel.setBackground(Color.WHITE);

        JLabel avatarLabel = new JLabel();
        avatarLabel.setPreferredSize(new Dimension(80, 80));
        avatarLabel.setIcon(new ImageIcon(
                new ImageIcon("/home/winner/Downloads/Snapchat-172684640.jpg").getImage().getScaledInstance(80, 80, Image.SCALE_SMOOTH)
        ));

        JPanel namePanel = new JPanel();
        namePanel.setLayout(new BoxLayout(namePanel, BoxLayout.Y_AXIS));
        namePanel.setBackground(Color.WHITE);

        JLabel nameLabel = new JLabel("Winner Edwin");
        nameLabel.setFont(new Font("SansSerif", Font.BOLD, 24));

        JLabel roleLabel = new JLabel("Fullstack Website Developer");
        roleLabel.setFont(new Font("SansSerif", Font.PLAIN, 14));

        namePanel.add(nameLabel);
        namePanel.add(roleLabel);

        profilePanel.add(avatarLabel);
        profilePanel.add(namePanel);

        container.add(profilePanel);
        container.add(Box.createVerticalStrut(20));

        // SECTION INTRODUCTION
        JLabel introLabel = new JLabel("Hi, I’m Winner 👋🏾");
        introLabel.setFont(new Font("SansSerif", Font.BOLD, 26));
        introLabel.setAlignmentX(Component.LEFT_ALIGNMENT);
        container.add(introLabel);
        container.add(Box.createVerticalStrut(20));

        // SECTION INFO GRID
        JPanel infoGrid = new JPanel(new GridLayout(4, 2, 20, 8));
        infoGrid.setBackground(Color.WHITE);
        infoGrid.setBorder(new EmptyBorder(0, 20, 20, 20));

        addGridRow(infoGrid, "Full Name:", "Edwin, Winner Godswill");
        addGridRow(infoGrid, "Reg Number:", "22/SC/CO/1199");
        addGridRow(infoGrid, "Department:", "Computer Science");
        addGridRow(infoGrid, "Faculty:", "Computing");

        container.add(infoGrid);

        // SECTION PARAGRAPHS
        container.add(paragraph(
                "I’m a fullstack web developer passionate about building clean, scalable applications "
                + "while constantly exploring new technologies."
        ));

        container.add(paragraph(
                "I enjoy working on modern web stacks with tools like Zustand, Firestore, Prisma, and "
                + "Vite, and I’m big on writing structured, maintainable code (API facades, scoped "
                + "architecture, offline-first apps you name it)."
        ));

        container.add(paragraph(
                "Being naturally introverted, I thrive on focused, deep work and love solving challenging "
                + "problems. Outside coding, I’m a music lover, anime fan, and a curious learner who’s "
                + "always experimenting with new ways to make software more efficient and user-friendly."
        ));

        container.add(paragraph(
                "Between my studies and personal projects, I’m steadily sharpening my skills as a "
                + "developer and problem-solver, aiming to transform ideas into functional, elegant "
                + "solutions, one project at a time."
        ));

        // SECTION BACK BUTTON
        JButton backButton = new JButton("Back");
        backButton.setFont(new Font("SansSerif", Font.PLAIN, 14));
        backButton.setFocusPainted(false);
        backButton.setBackground(Color.WHITE);
        backButton.addActionListener(e -> mainFrame.showPage(MainFrame.HOME));

        JPanel buttonPanel = new JPanel(new FlowLayout(FlowLayout.LEFT));
        buttonPanel.setBackground(Color.WHITE);
        buttonPanel.add(backButton);

        container.add(Box.createVerticalStrut(10));
        container.add(buttonPanel);

        JScrollPane scrollPane = new JScrollPane(container);
        scrollPane.setBorder(null);

        add(scrollPane, BorderLayout.CENTER);
    }

    private void addGridRow(JPanel grid, String label, String value) {
        JLabel lbl = new JLabel(label);
        lbl.setFont(new Font("Monospaced", Font.PLAIN, 14));

        JLabel val = new JLabel(value);
        val.setFont(new Font("Monospaced", Font.PLAIN, 14));

        grid.add(lbl);
        grid.add(val);
    }

    private JTextArea paragraph(String text) {
        JTextArea area = new JTextArea(text);
        area.setFont(new Font("SansSerif", Font.PLAIN, 14));
        area.setLineWrap(true);
        area.setWrapStyleWord(true);
        area.setEditable(false);
        area.setBackground(Color.WHITE);
        area.setBorder(new EmptyBorder(0, 0, 10, 0));
        return area;
    }
}
