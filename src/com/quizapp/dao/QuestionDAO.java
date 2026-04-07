package com.quizapp.dao;

import com.quizapp.model.Question;
import com.quizapp.util.DBConnection;

import java.sql.*;
import java.util.*;

public class QuestionDAO {

    // 🔹 Add Question
    public boolean addQuestion(Question q) {
        String query = "INSERT INTO questions (question_text, option1, option2, option3, option4, correct_option, topic, difficulty) VALUES (?, ?, ?, ?, ?, ?, ?, ?)";

        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(query)) {

            ps.setString(1, q.getQuestionText());
            ps.setString(2, q.getOptions()[0]);
            ps.setString(3, q.getOptions()[1]);
            ps.setString(4, q.getOptions()[2]);
            ps.setString(5, q.getOptions()[3]);
            ps.setInt(6, q.getCorrectOption());
            ps.setString(7, q.getTopic());
            ps.setString(8, q.getDifficulty());

            return ps.executeUpdate() > 0;

        } catch (Exception e) {
            e.printStackTrace();
            return false;
        }
    }

    // 🔹 Get All Questions
    public List<Question> getAllQuestions() {
        List<Question> list = new ArrayList<>();
        String query = "SELECT * FROM questions";

        try (Connection con = DBConnection.getConnection();
             Statement st = con.createStatement();
             ResultSet rs = st.executeQuery(query)) {

            while (rs.next()) {
                Question q = new Question();
                q.setId(rs.getInt("id"));
                q.setQuestionText(rs.getString("question_text"));

                String[] options = {
                        rs.getString("option1"),
                        rs.getString("option2"),
                        rs.getString("option3"),
                        rs.getString("option4")
                };

                q.setOptions(options);
                q.setCorrectOption(rs.getInt("correct_option"));
                q.setTopic(rs.getString("topic"));
                q.setDifficulty(rs.getString("difficulty"));

                list.add(q);
            }

        } catch (Exception e) {
            e.printStackTrace();
        }

        return list;
    }
}