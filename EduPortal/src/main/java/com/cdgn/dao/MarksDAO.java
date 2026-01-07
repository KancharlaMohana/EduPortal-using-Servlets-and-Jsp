package com.cdgn.dao;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.util.ArrayList;
import java.util.List;

import com.cdgn.connection.DBConnection;
import com.cdgn.model.Marks;

public class MarksDAO {

    /* ============================
       1. Add Marks
       ============================ */
    public static boolean addMarks(int studentId, String subject, int marks) {

        String sql =
            "INSERT INTO marks(student_id, subject, marks) VALUES (?, ?, ?)";

        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setInt(1, studentId);
            ps.setString(2, subject);
            ps.setInt(3, marks);

            return ps.executeUpdate() > 0;

        } catch (Exception e) {
            e.printStackTrace();
        }
        return false;
    }

    /* ============================
       2. View Marks by Student
       ============================ */
    public static List<Marks> getMarksByStudentId(int studentId) {

        List<Marks> list = new ArrayList<>();

        String sql =
            "SELECT subject, marks FROM marks WHERE student_id = ?";

        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setInt(1, studentId);
            ResultSet rs = ps.executeQuery();

            while (rs.next()) {
                Marks m = new Marks();
                m.setSubject(rs.getString("subject"));
                m.setMarks(rs.getInt("marks"));
                list.add(m);
            }

        } catch (Exception e) {
            e.printStackTrace();
        }
        return list;
    }
}
