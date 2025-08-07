package com.jz.db;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;
import java.util.ArrayList;
import java.util.List;
import javax.swing.table.DefaultTableModel;

public class Database {

    private static final String URL = "jdbc:postgresql://localhost:5432/JZ";
    private static final String USER = "postgres";
    private static final String PASSWORD = "########";

    static {
        try (Connection conn = DriverManager.getConnection(URL, USER, PASSWORD); Statement stmt = conn.createStatement()) {

            String usersSql = "CREATE TABLE IF NOT EXISTS users ("
                    + "id SERIAL PRIMARY KEY, "
                    + "full_name VARCHAR(100) NOT NULL, "
                    + "email VARCHAR(100) UNIQUE NOT NULL, "
                    + "password VARCHAR(100) NOT NULL"
                    + ")";

            String questionsSql = "CREATE TABLE IF NOT EXISTS questions ("
                    + "id SERIAL PRIMARY KEY, "
                    + "category VARCHAR(50) NOT NULL, "
                    + "question TEXT NOT NULL, "
                    + "options TEXT[] NOT NULL, "
                    + "answer TEXT NOT NULL"
                    + ")";

            String resultsSql = "CREATE TABLE IF NOT EXISTS quiz_results ("
                    + "id SERIAL PRIMARY KEY, "
                    + "email VARCHAR(100) NOT NULL REFERENCES users(email) ON DELETE CASCADE, "
                    + "category VARCHAR(50) NOT NULL, "
                    + "attempted INT NOT NULL, "
                    + "correct INT NOT NULL, "
                    + "wrong INT NOT NULL, "
                    + "percentage DECIMAL(5,2) NOT NULL, "
                    + "taken_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP"
                    + ")";

            stmt.executeUpdate(usersSql);
            stmt.executeUpdate(questionsSql);
            stmt.executeUpdate(resultsSql);

            System.out.println("✅ Tables ready (users, questions, quiz_results).");

        } catch (SQLException e) {
            e.printStackTrace();
        }
    }

    // === USER OPERATIONS ===
    public static boolean createUser(String fullName, String email, String password) {
        String sql = "INSERT INTO users (full_name, email, password) VALUES (?, ?, ?)";
        try (Connection conn = DriverManager.getConnection(URL, USER, PASSWORD); PreparedStatement pstmt = conn.prepareStatement(sql)) {

            pstmt.setString(1, fullName);
            pstmt.setString(2, email);
            pstmt.setString(3, password);
            pstmt.executeUpdate();
            return true;
        } catch (SQLException e) {
            System.out.println("Error creating user: " + e.getMessage());
            return false;
        }
    }

    public static ResultSet findUserByEmail(String email) throws SQLException {
        String sql = "SELECT * FROM users WHERE email = ?";
        Connection conn = DriverManager.getConnection(URL, USER, PASSWORD);
        PreparedStatement pstmt = conn.prepareStatement(sql);
        pstmt.setString(1, email);
        return pstmt.executeQuery();
    }

    public static String getFullNameByEmail(String email) {
        String sql = "SELECT full_name FROM users WHERE email = ?";
        try (Connection conn = DriverManager.getConnection(URL, USER, PASSWORD); PreparedStatement pstmt = conn.prepareStatement(sql)) {
            pstmt.setString(1, email);
            try (ResultSet rs = pstmt.executeQuery()) {
                if (rs.next()) {
                    return rs.getString("full_name");
                }
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return "";
    }

    // === QUESTION OPERATIONS ===
    public static boolean addQuestion(String category, String question, String[] options, String answer) {
        String sql = "INSERT INTO questions (category, question, options, answer) VALUES (?, ?, ?, ?)";
        try (Connection conn = DriverManager.getConnection(URL, USER, PASSWORD); PreparedStatement pstmt = conn.prepareStatement(sql)) {

            pstmt.setString(1, category);
            pstmt.setString(2, question);
            pstmt.setArray(3, conn.createArrayOf("text", options));
            pstmt.setString(4, answer);
            pstmt.executeUpdate();
            return true;
        } catch (SQLException e) {
            System.out.println("Error adding question: " + e.getMessage());
            return false;
        }
    }

    public static ResultSet getQuestionsByCategory(String category, int limit) throws SQLException {
        String sql = "SELECT * FROM questions WHERE category = ? ORDER BY RANDOM() LIMIT ?";
        Connection conn = DriverManager.getConnection(URL, USER, PASSWORD);
        PreparedStatement pstmt = conn.prepareStatement(sql);
        pstmt.setString(1, category);
        pstmt.setInt(2, limit);
        return pstmt.executeQuery();
    }

    public static String[] getAllCategories() {
        String sql = "SELECT DISTINCT category FROM questions";
        try (Connection conn = DriverManager.getConnection(URL, USER, PASSWORD); PreparedStatement pstmt = conn.prepareStatement(sql); ResultSet rs = pstmt.executeQuery()) {

            List<String> categories = new ArrayList<>();
            while (rs.next()) {
                categories.add(rs.getString("category"));
            }
            return categories.toArray(new String[0]);
        } catch (SQLException e) {
            e.printStackTrace();
            return new String[0];
        }
    }

    public static boolean saveQuizResult(String email, String category, int attempted, int correct, int wrong, double percentage) {
        String sql = "INSERT INTO quiz_results (email, category, attempted, correct, wrong, percentage) VALUES (?, ?, ?, ?, ?, ?)";
        try (Connection conn = DriverManager.getConnection(URL, USER, PASSWORD); PreparedStatement stmt = conn.prepareStatement(sql)) {

            stmt.setString(1, email);
            stmt.setString(2, category);
            stmt.setInt(3, attempted);
            stmt.setInt(4, correct);
            stmt.setInt(5, wrong);
            stmt.setDouble(6, percentage);
            stmt.executeUpdate();
            return true;
        } catch (SQLException e) {
            System.out.println("Error saving quiz result: " + e.getMessage());
            return false;
        }
    }

    public static DefaultTableModel getAllQuizResults() {
        String[] columns = {"Name", "Category", "Attempted", "Correct", "Wrong", "Percentage", "Date"};
        DefaultTableModel model = new DefaultTableModel(columns, 0);

        String sql = "SELECT u.full_name, qr.category, qr.attempted, qr.correct, qr.wrong, qr.percentage, qr.taken_at "
                + "FROM quiz_results qr "
                + "JOIN users u ON qr.email = u.email "
                + "ORDER BY qr.taken_at DESC";

        try (Connection conn = DriverManager.getConnection(URL, USER, PASSWORD); Statement stmt = conn.createStatement(); ResultSet rs = stmt.executeQuery(sql)) {

            while (rs.next()) {
                model.addRow(new Object[]{
                    rs.getString("full_name"),
                    rs.getString("category"),
                    rs.getInt("attempted"),
                    rs.getInt("correct"),
                    rs.getInt("wrong"),
                    rs.getDouble("percentage"),
                    rs.getTimestamp("taken_at")
                });
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return model;
    }
}
