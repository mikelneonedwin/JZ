package com.jz.ui;

import java.awt.BorderLayout;
import java.awt.Color;
import java.awt.Component;
import java.awt.Dimension;
import java.awt.Font;
import java.awt.Graphics;
import java.awt.GridLayout;
import java.awt.Insets;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

import javax.swing.BorderFactory;
import javax.swing.ButtonGroup;
import javax.swing.JButton;
import javax.swing.JLabel;
import javax.swing.JOptionPane;
import javax.swing.JPanel;
import javax.swing.JToggleButton;
import javax.swing.SwingConstants;

import com.jz.db.Database;

public class CategorySelectionPage extends JPanel {

    private String selectedCategory = null;
    private int selectedQuestionCount = 0;

    public CategorySelectionPage(MainFrame parent) {
        setLayout(new BorderLayout(20, 20));
        setBackground(Color.decode("#fcfcfc"));
        setBorder(BorderFactory.createEmptyBorder(20, 20, 20, 20));

        // SECTION CATEGORY SELECTION
        JPanel categorySection = new JPanel(new BorderLayout());
        categorySection.setBackground(Color.decode("#fcfcfc"));

        JLabel categoryLabel = new JLabel("Pick your category", SwingConstants.CENTER);
        categoryLabel.setFont(new Font("Outfit", Font.BOLD, 20));
        categorySection.add(categoryLabel, BorderLayout.NORTH);

        String[] categories = Database.getAllCategories();
        if (categories.length == 0) {
            categories = new String[]{
                "Bash", "CSS", "Dart", "HTML", "JSON", "JSX", "Java",
                "JavaScript", "Node.js", "PHP", "Python", "Ruby", "TypeScript"
            };
        }

        JPanel categoryButtonsPanel = new JPanel(new GridLayout(2, 7, 10, 10));
        categoryButtonsPanel.setBackground(Color.decode("#fcfcfc"));

        ButtonGroup categoryGroup = new ButtonGroup();
        for (String cat : categories) {
            JToggleButton button = createStyledButton(cat);
            button.addActionListener(e -> selectedCategory = cat);

            categoryGroup.add(button);
            categoryButtonsPanel.add(button);
        }
        categorySection.add(categoryButtonsPanel, BorderLayout.CENTER);

        // === Question Count Section ===
        JPanel countSection = new JPanel(new BorderLayout());
        countSection.setBackground(Color.decode("#fcfcfc"));

        JLabel countLabel = new JLabel("Select your preferred number of questions", SwingConstants.CENTER);
        countLabel.setFont(new Font("Outfit", Font.BOLD, 20));
        countSection.add(countLabel, BorderLayout.NORTH);

        JPanel countButtonsPanel = new JPanel(new GridLayout(4, 10, 5, 5));
        countButtonsPanel.setBackground(Color.decode("#fcfcfc"));

        ButtonGroup countGroup = new ButtonGroup();
        for (int i = 1; i <= 40; i++) {
            JToggleButton button = createStyledButton(String.format("%02d", i));
            int count = i;
            button.addActionListener(_ -> selectedQuestionCount = count);

            countGroup.add(button);
            countButtonsPanel.add(button);
        }
        countSection.add(countButtonsPanel, BorderLayout.CENTER);

        // === Play Button ===
        JButton playButton = new JButton("PLAY");
        playButton.setFont(new Font("Outfit", Font.BOLD, 16));
        playButton.setBackground(Color.WHITE);
        playButton.setForeground(Color.decode("#00DC82"));
        playButton.setFocusPainted(false);
        playButton.setPreferredSize(new Dimension(200, 40));
        playButton.setBorder(new RoundedBorder(10));
        playButton.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseEntered(java.awt.event.MouseEvent evt) {
                playButton.setBackground(Color.decode("#ededed"));
            }

            public void mouseExited(java.awt.event.MouseEvent evt) {
                playButton.setBackground(Color.WHITE);
            }
        });
        playButton.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                if (selectedCategory == null) {
                    JOptionPane.showMessageDialog(CategorySelectionPage.this,
                            "Please select a category first.", "Error",
                            JOptionPane.ERROR_MESSAGE);
                    return;
                }
                if (selectedQuestionCount < 1 || selectedQuestionCount > 40) {
                    JOptionPane.showMessageDialog(CategorySelectionPage.this,
                            "Please select a valid number of questions (1-40).", "Error",
                            JOptionPane.ERROR_MESSAGE);
                    return;
                }

                // Pass selection back to parent MainFrame
                parent.startQuiz(selectedCategory, selectedQuestionCount);
            }
        });

        JPanel playButtonPanel = new JPanel();
        playButtonPanel.setBackground(Color.decode("#fcfcfc"));
        playButtonPanel.add(playButton);

        // Add sections to this panel
        add(categorySection, BorderLayout.NORTH);
        add(countSection, BorderLayout.CENTER);
        add(playButtonPanel, BorderLayout.SOUTH);
    }

    // Creates rounded, styled toggle buttons with hover and selected state
    private JToggleButton createStyledButton(String text) {
        JToggleButton button = new JToggleButton(text);
        button.setPreferredSize(new Dimension(80, 35));
        button.setBorder(new RoundedBorder(10));
        button.setFocusPainted(false);
        button.setContentAreaFilled(false);
        button.setOpaque(true);
        button.setBackground(Color.WHITE);
        button.setFont(new Font("Outfit", Font.PLAIN, 14));

        // Hover effect
        button.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseEntered(java.awt.event.MouseEvent evt) {
                if (!button.isSelected()) {
                    button.setBackground(Color.decode("#ededed"));
                }
            }

            public void mouseExited(java.awt.event.MouseEvent evt) {
                if (!button.isSelected()) {
                    button.setBackground(Color.WHITE);
                }
            }
        });

        // Selected state
        button.addItemListener(e -> {
            if (button.isSelected()) {
                button.setBackground(Color.decode("#72e3ad"));
                button.setForeground(Color.decode("#1e2723"));
            } else {
                button.setBackground(Color.WHITE);
                button.setForeground(Color.BLACK);
            }
        });

        return button;
    }

    // Custom rounded border class
    static class RoundedBorder implements javax.swing.border.Border {

        private int radius;

        RoundedBorder(int radius) {
            this.radius = radius;
        }

        public Insets getBorderInsets(Component c) {
            return new Insets(this.radius + 1, this.radius + 1, this.radius + 2, this.radius);
        }

        public boolean isBorderOpaque() {
            return true;
        }

        public void paintBorder(Component c, Graphics g, int x, int y, int width, int height) {
            g.drawRoundRect(x, y, width - 1, height - 1, radius, radius);
        }
    }
}
