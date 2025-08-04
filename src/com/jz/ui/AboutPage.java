package com.jz.ui;

import javax.swing.*;
import javax.swing.border.EmptyBorder;
import java.awt.*;
import java.awt.image.BufferedImage;
import java.net.URL;

public class AboutPage extends JPanel {

    public AboutPage(MainFrame mainFrame) {
        setLayout(new BorderLayout());
        setBackground(Color.WHITE);

        JPanel container = new JPanel();
        container.setLayout(new BoxLayout(container, BoxLayout.Y_AXIS));
        container.setBorder(new EmptyBorder(20, 20, 20, 20));
        container.setBackground(Color.WHITE);

        // === Profile Section ===
        JPanel profilePanel = new JPanel(new FlowLayout(FlowLayout.LEFT, 20, 10));
        profilePanel.setBackground(Color.WHITE);

        JLabel avatarLabel = new JLabel();
        avatarLabel.setPreferredSize(new Dimension(80, 80));
        avatarLabel.setIcon(loadRoundedImage(
                "https://avatars.githubusercontent.com/u/113316417?v=4", 
                80, 80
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

        // === Intro Header ===
        JLabel introLabel = new JLabel("Hi, I’m Winner 👋🏾");
        introLabel.setFont(new Font("SansSerif", Font.BOLD, 26));
        introLabel.setAlignmentX(Component.LEFT_ALIGNMENT);
        container.add(introLabel);
        container.add(Box.createVerticalStrut(20));

        // === Info Grid ===
        JPanel infoGrid = new JPanel(new GridLayout(4, 2, 20, 8));
        infoGrid.setBackground(Color.WHITE);
        infoGrid.setBorder(new EmptyBorder(0, 20, 20, 20));

        addGridRow(infoGrid, "Full Name:", "Edwin, Winner Godswill");
        addGridRow(infoGrid, "Reg Number:", "22/SC/CO/1199");
        addGridRow(infoGrid, "Department:", "Computer Science");
        addGridRow(infoGrid, "Faculty:", "Computing");

        container.add(infoGrid);

        // === Paragraphs ===
        container.add(paragraph(
            "I’m a fullstack web developer passionate about building clean, scalable applications " +
            "while constantly exploring new technologies."
        ));

        container.add(paragraph(
            "I enjoy working on modern web stacks with tools like Zustand, Firestore, Prisma, and " +
            "Vite, and I’m big on writing structured, maintainable code (API facades, scoped " +
            "architecture, offline-first apps—you name it)."
        ));

        container.add(paragraph(
            "Being naturally introverted, I thrive on focused, deep work and love solving challenging " +
            "problems. Outside coding, I’m a music lover, anime fan, and a curious learner who’s " +
            "always experimenting with new ways to make software more efficient and user-friendly."
        ));

        container.add(paragraph(
            "Between my studies and personal projects, I’m steadily sharpening my skills as a " +
            "developer and problem-solver, aiming to transform ideas into functional, elegant " +
            "solutions—one project at a time."
        ));

        // === Back Button ===
        JButton backButton = new JButton("⬅ Back");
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

    private ImageIcon loadRoundedImage(String url, int width, int height) {
        try {
            ImageIcon icon = new ImageIcon(new URL(url));
            Image image = icon.getImage().getScaledInstance(width, height, Image.SCALE_SMOOTH);

            BufferedImage rounded = new BufferedImage(width, height, BufferedImage.TYPE_INT_ARGB);
            Graphics2D g2 = rounded.createGraphics();
            g2.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);

            g2.setClip(new java.awt.geom.Ellipse2D.Float(0, 0, width, height));
            g2.drawImage(image, 0, 0, null);
            g2.dispose();

            return new ImageIcon(rounded);
        } catch (Exception e) {
            return new ImageIcon();
        }
    }
}
