package com.jz.ui;

import com.jz.db.Database;
import java.awt.BorderLayout;
import javax.swing.JButton;
import javax.swing.JPanel;
import javax.swing.JScrollPane;
import javax.swing.JTable;

public class ResultHistoryPage extends JPanel {

    public ResultHistoryPage(MainFrame mainFrame) {
        setLayout(new BorderLayout());

        JTable table = new JTable(Database.getAllQuizResults());
        add(new JScrollPane(table), BorderLayout.CENTER);

        JButton backBtn = new JButton("Back");
        backBtn.addActionListener(e -> mainFrame.showPage(MainFrame.HOME));

        JPanel bottomPanel = new JPanel();
        bottomPanel.add(backBtn);
        add(bottomPanel, BorderLayout.SOUTH);
    }
}
