package com.quizapp.ui;

import javax.swing.*;

public class AdminDashboard extends JFrame {
    public AdminDashboard() {
        setTitle("Admin Dashboard");
        setSize(400, 300);
        setLayout(null);
        add(new JLabel("Welcome Admin!", SwingConstants.CENTER));
        setVisible(true);

        JButton addQ = new JButton("Add Question");
        addQ.setBounds(100, 50, 200, 30);
        add(addQ);

        JButton viewQ = new JButton("View Questions");
        viewQ.setBounds(100, 100, 200, 30);
        add(viewQ);

        addQ.addActionListener(e -> new AddQuestionFrame());
        viewQ.addActionListener(e -> new ViewQuestionsFrame());
    }
}