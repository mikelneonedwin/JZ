package com.jz;

import com.jz.db.Database;
import com.jz.ui.MainFrame;

import javax.swing.*;

public class App {
    public static void main(String[] args) {
        // ✅ Ensure DB tables are created
        Database dbInit = new Database();

        // ✅ Set a nicer look and feel (optional)
        try {
            UIManager.setLookAndFeel(UIManager.getSystemLookAndFeelClassName());
        } catch (Exception ignored) {}

        // ✅ Start the UI
        SwingUtilities.invokeLater(() -> {
            MainFrame mainFrame = new MainFrame();
            mainFrame.setVisible(true);
        });
    }
}
