package com.quizapp.ui;

import com.quizapp.dao.QuestionDAO;
import com.quizapp.model.Question;

import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.util.List;

public class ViewQuestionsFrame extends JFrame {

    JTable table;

    public ViewQuestionsFrame() {
        setTitle("All Questions");
        setSize(700, 400);

        String[] columns = {"ID", "Question", "Correct", "Topic", "Difficulty"};
        DefaultTableModel model = new DefaultTableModel(columns, 0);

        JTable table = new JTable(model);
        JScrollPane sp = new JScrollPane(table);
        add(sp);

        QuestionDAO dao = new QuestionDAO();
        List<Question> list = dao.getAllQuestions();

        for (Question q : list) {
            model.addRow(new Object[]{
                    q.getId(),
                    q.getQuestionText(),
                    q.getCorrectOption(),
                    q.getTopic(),
                    q.getDifficulty()
            });
        }

        setVisible(true);
    }
}