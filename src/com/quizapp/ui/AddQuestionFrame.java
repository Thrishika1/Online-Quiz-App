package com.quizapp.ui;

import com.quizapp.dao.QuestionDAO;
import com.quizapp.model.Question;

import javax.swing.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

public class AddQuestionFrame extends JFrame {

    JTextField questionField, opt1, opt2, opt3, opt4, correct, topic, difficulty;
    JButton addBtn;

    public AddQuestionFrame() {
        setTitle("Add Question");
        setSize(400, 500);
        setLayout(null);

        int y = 20;

        add(new JLabel("Question:")).setBounds(20, y, 100, 25);
        questionField = new JTextField();
        questionField.setBounds(120, y, 200, 25);
        add(questionField);

        y += 40;
        opt1 = addField("Option 1:", y);
        y += 40;
        opt2 = addField("Option 2:", y);
        y += 40;
        opt3 = addField("Option 3:", y);
        y += 40;
        opt4 = addField("Option 4:", y);
        y += 40;
        correct = addField("Correct (1-4):", y);
        y += 40;
        topic = addField("Topic:", y);
        y += 40;
        difficulty = addField("Difficulty:", y);

        addBtn = new JButton("Add Question");
        addBtn.setBounds(120, y + 50, 150, 30);
        add(addBtn);

        addBtn.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent e) {
                addQuestion();
            }
        });

        setVisible(true);
    }

    private JTextField addField(String label, int y) {
        JLabel l = new JLabel(label);
        l.setBounds(20, y, 120, 25);
        add(l);

        JTextField tf = new JTextField();
        tf.setBounds(140, y, 180, 25);
        add(tf);

        return tf;
    }

    private void addQuestion() {
        Question q = new Question();
        q.setQuestionText(questionField.getText());

        String[] options = {
                opt1.getText(),
                opt2.getText(),
                opt3.getText(),
                opt4.getText()
        };

        q.setOptions(options);
        q.setCorrectOption(Integer.parseInt(correct.getText()));
        q.setTopic(topic.getText());
        q.setDifficulty(difficulty.getText());

        QuestionDAO dao = new QuestionDAO();

        if (dao.addQuestion(q)) {
            JOptionPane.showMessageDialog(this, "Question Added!");
        } else {
            JOptionPane.showMessageDialog(this, "Error!");
        }
    }
}