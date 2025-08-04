package com.jz.ui;

import javax.swing.*;
import java.awt.*;

public class MainFrame extends JFrame {

    private CardLayout cardLayout;
    private JPanel mainPanel;

    public static final String HOME = "Home";
    public static final String SIGNUP = "SignUp";
    public static final String SIGNIN = "SignIn";
    public static final String ABOUT = "About";
    public static final String CATEGORY_SELECTION = "CategorySelection";
    public static final String QUIZ_PAGE = "QuizPage";
    public static final String RESULT_HISTORY = "ResultHistory";
    public static final String QUIZ_COMPLETION = "QuizCompletion";


    private QuizPage quizPage; // dynamically created

    public MainFrame() {
        setTitle("JZ Application");
        setSize(600, 500);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null);

        cardLayout = new CardLayout();
        mainPanel = new JPanel(cardLayout);

        // Add pages
        mainPanel.add(new HomePage(this), HOME);
        mainPanel.add(new SignUpPage(this), SIGNUP);
        mainPanel.add(new SignInPage(this), SIGNIN);
        mainPanel.add(new AboutPage(this), ABOUT);
        mainPanel.add(new CategorySelectionPage(this), CATEGORY_SELECTION);
        mainPanel.add(new ResultHistoryPage(this), RESULT_HISTORY);

        add(mainPanel);
        showPage(HOME);
    }

    public void showPage(String pageName) {
        cardLayout.show(mainPanel, pageName);
    }

    // ✅ Called from CategorySelectionPage when user presses PLAY
    public void startQuiz(String category, int questionCount) {
        if (quizPage != null) {
            mainPanel.remove(quizPage);
        }
        quizPage = new QuizPage(this, category, questionCount);
        mainPanel.add(quizPage, QUIZ_PAGE);
        showPage(QUIZ_PAGE);
    }

    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> new MainFrame().setVisible(true));
    }

    private QuizCompletionPage completionPage;

    public void showCompletionPage(String category, int attempted, int correct) {
        if (completionPage != null) {
            mainPanel.remove(completionPage);
        }
        completionPage = new QuizCompletionPage(this, category, attempted, correct);
        mainPanel.add(completionPage, "CompletionPage");
        showPage("CompletionPage");
    }

    private ResultHistoryPage historyPage;

    public void showResultHistoryPage() {
        if (historyPage != null) {
            mainPanel.remove(historyPage);
        }
        historyPage = new ResultHistoryPage(this);
        mainPanel.add(historyPage, "ResultHistory");
        showPage("ResultHistory");
    }

}
