package com.jz.ui;

import java.awt.BorderLayout;
import java.awt.Color;
import java.awt.Font;
import java.awt.GridLayout;
import java.awt.event.ActionEvent;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;
import java.util.Timer;
import java.util.TimerTask;
import java.util.Collections;

import javax.swing.JButton;
import javax.swing.JLabel;
import javax.swing.JPanel;
import javax.swing.JScrollPane;
import javax.swing.JTextArea;
import javax.swing.SwingConstants;
import javax.swing.SwingUtilities;

import com.jz.auth.Session;
import com.jz.db.Database;

public class QuizPage extends JPanel {

    private final MainFrame parent;
    private final String category;
    private final int totalQuestions;
    private final List<Question> questions = new ArrayList<>();
    private int currentQuestionIndex = 0;
    private int correctAnswers = 0;
    private int wrongAnswers = 0;

    private JLabel headerLabel;
    private JTextArea questionText;
    private JPanel optionsPanel;

    private final Color green = Color.decode("#72e3ad");
    private final Color red = Color.decode("#ca3214");

    public QuizPage(MainFrame parent, String category, int totalQuestions) {
        this.parent = parent;
        this.category = category;
        this.totalQuestions = totalQuestions;

        setLayout(new BorderLayout(20, 20));
        loadQuestions();
        setupUI();
        displayQuestion();
    }

    private void loadQuestions() {
        try (ResultSet rs = Database.getQuestionsByCategory(category, totalQuestions)) {
            while (rs != null && rs.next()) {
                String qText = rs.getString("question");
                String correctAns = rs.getString("answer");
                String[] options = (String[]) rs.getArray("options").getArray();
                questions.add(new Question(qText, options, correctAns));
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
    }

    private void setupUI() {
        headerLabel = new JLabel("", SwingConstants.CENTER);
        headerLabel.setFont(new Font("Outfit", Font.BOLD, 18));

        questionText = new JTextArea();
        questionText.setFont(new Font("Outfit", Font.PLAIN, 16));
        questionText.setLineWrap(true);
        questionText.setWrapStyleWord(true);
        questionText.setEditable(false);

        optionsPanel = new JPanel(new GridLayout(0, 1, 10, 10));

        add(headerLabel, BorderLayout.NORTH);
        add(new JScrollPane(questionText), BorderLayout.CENTER);
        add(optionsPanel, BorderLayout.SOUTH);
    }

    private void displayQuestion() {
        if (currentQuestionIndex >= questions.size()) {
            showCompletionPage();
            return;
        }

        Question currentQ = questions.get(currentQuestionIndex);
        headerLabel.setText(String.format("Question %d of %d in %s",
                currentQuestionIndex + 1, totalQuestions, category));
        questionText.setText(currentQ.question);

        optionsPanel.removeAll();

        List<String> shuffledOptions = new ArrayList<>(List.of(currentQ.options));
        Collections.shuffle(shuffledOptions);

        for (String opt : shuffledOptions) {
            JButton btn = new JButton(opt);
            btn.setFont(new Font("Outfit", Font.PLAIN, 14));
            btn.setBackground(Color.WHITE);
            btn.setFocusPainted(false);
            btn.addActionListener((ActionEvent e) -> handleAnswer(btn, currentQ.correctAnswer.equals(opt)));

            optionsPanel.add(btn);
        }

        optionsPanel.revalidate();
        optionsPanel.repaint();
    }

    private void handleAnswer(JButton button, boolean isCorrect) {
        button.setBackground(isCorrect ? green : red);

        if (isCorrect) {
            correctAnswers++;
        } else {
            wrongAnswers++;
        }

        Timer timer = new Timer();
        timer.schedule(new TimerTask() {
            @Override
            public void run() {
                currentQuestionIndex++;
                SwingUtilities.invokeLater(() -> displayQuestion());
            }
        }, 2000);
    }

    private void showCompletionPage() {
        int attempted = correctAnswers + wrongAnswers;
        double percentage = ((double) correctAnswers / attempted) * 100;

        Database.saveQuizResult(Session.getEmail(), category, attempted, correctAnswers, wrongAnswers, percentage);

        parent.showCompletionPage(category, attempted, correctAnswers);
    }

    private static class Question {

        String question;
        String[] options;
        String correctAnswer;

        Question(String question, String[] options, String correctAnswer) {
            this.question = question;
            this.options = options;
            this.correctAnswer = correctAnswer;
        }
    }
}
