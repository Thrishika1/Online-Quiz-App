package com.quizapp.ui;

import com.quizapp.model.User;

import javax.swing.*;

public class StudentDashboard extends JFrame {
    public StudentDashboard(User user) {
        setTitle("Student Dashboard");
        setSize(400, 300);
        add(new JLabel("Welcome " + user.getUsername(), SwingConstants.CENTER));
        setVisible(true);
    }
}