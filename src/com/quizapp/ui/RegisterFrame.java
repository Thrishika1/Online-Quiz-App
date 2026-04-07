package com.quizapp.ui;

import com.quizapp.dao.UserDAO;
import com.quizapp.model.User;

import javax.swing.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

public class RegisterFrame extends JFrame {

    JTextField usernameField;
    JPasswordField passwordField;
    JComboBox<String> roleBox;
    JButton registerBtn;

    public RegisterFrame() {
        setTitle("Register");
        setSize(350, 250);
        setLayout(null);

        JLabel userLabel = new JLabel("Username:");
        userLabel.setBounds(30, 30, 100, 25);
        add(userLabel);

        usernameField = new JTextField();
        usernameField.setBounds(120, 30, 150, 25);
        add(usernameField);

        JLabel passLabel = new JLabel("Password:");
        passLabel.setBounds(30, 70, 100, 25);
        add(passLabel);

        passwordField = new JPasswordField();
        passwordField.setBounds(120, 70, 150, 25);
        add(passwordField);

        JLabel roleLabel = new JLabel("Role:");
        roleLabel.setBounds(30, 110, 100, 25);
        add(roleLabel);

        roleBox = new JComboBox<>(new String[]{"ADMIN", "STUDENT"});
        roleBox.setBounds(120, 110, 150, 25);
        add(roleBox);

        registerBtn = new JButton("Register");
        registerBtn.setBounds(100, 160, 120, 30);
        add(registerBtn);

        registerBtn.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent e) {
                registerUser();
            }
        });

        setVisible(true);
    }

    private void registerUser() {
        String username = usernameField.getText();
        String password = new String(passwordField.getPassword());
        String role = (String) roleBox.getSelectedItem();

        User user = new User(username, password, role);
        UserDAO dao = new UserDAO();

        if (dao.registerUser(user)) {
            JOptionPane.showMessageDialog(this, "Registration Successful!");
            new LoginFrame();
            dispose();
        } else {
            JOptionPane.showMessageDialog(this, "Error registering user!");
        }
    }
}