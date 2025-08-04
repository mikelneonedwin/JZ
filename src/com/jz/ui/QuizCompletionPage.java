package com.jz.ui;

import com.jz.auth.Session;
import com.jz.db.Database;
import javax.swing.*;
import java.awt.*;

public class QuizCompletionPage extends JPanel {

    public QuizCompletionPage(MainFrame mainFrame, String category, int attempted, int correct) {
        setLayout(new GridLayout(7, 1, 10, 10));

        int wrong = attempted - correct;
        double percentage = (attempted == 0) ? 0 : ((double) correct / attempted) * 100;

        Database.saveQuizResult(Session.getEmail(), category, attempted, correct, wrong, percentage);

        String fullName = Database.getFullNameByEmail(Session.getEmail());

        add(new JLabel("Name: " + fullName, SwingConstants.CENTER));
        add(new JLabel("Category: " + category, SwingConstants.CENTER));
        add(new JLabel("Total Attempted: " + attempted, SwingConstants.CENTER));
        add(new JLabel("Correct: " + correct, SwingConstants.CENTER));
        add(new JLabel("Wrong: " + wrong, SwingConstants.CENTER));
        add(new JLabel("Score: " + String.format("%.2f", percentage) + "%", SwingConstants.CENTER));

        JButton historyBtn = new JButton("View History");
        historyBtn.addActionListener(e -> mainFrame.showPage(MainFrame.RESULT_HISTORY));

        JButton homeBtn = new JButton("Back to Home");
        homeBtn.addActionListener(e -> mainFrame.showPage(MainFrame.HOME));

        JPanel btnPanel = new JPanel();
        btnPanel.add(historyBtn);
        btnPanel.add(homeBtn);
        add(btnPanel);
    }
}
