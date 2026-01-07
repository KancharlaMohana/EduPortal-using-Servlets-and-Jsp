package com.cdgn.dao;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.util.ArrayList;
import java.util.List;

import com.cdgn.connection.DBConnection;
import com.cdgn.model.Attendance;

public class AttendanceDAO {
    public static boolean addAttendance(int studentId, String date, String status) {

        String sql =
            "INSERT INTO attendance(student_id, attendance_date, status) VALUES (?,?,?)";

        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setInt(1, studentId);
            ps.setString(2, date);     // yyyy-MM-dd
            ps.setString(3, status);   // Present / Absent

            return ps.executeUpdate() > 0;

        } catch (Exception e) {
            e.printStackTrace();
        }
        return false;
    }
    public static List<Attendance> getAttendanceByStudentId(int studentId) {

        List<Attendance> list = new ArrayList<>();

        String sql =
            "SELECT attendance_date, status FROM attendance " +
            "WHERE student_id = ? ORDER BY attendance_date DESC";

        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setInt(1, studentId);
            ResultSet rs = ps.executeQuery();

            while (rs.next()) {
                Attendance a = new Attendance();
                a.setDate(rs.getString("attendance_date"));
                a.setStatus(rs.getString("status"));
                list.add(a);
            }

        } catch (Exception e) {
            e.printStackTrace();
        }
        return list;
    }
    public static boolean attendanceExists(int studentId, String date) {

        String sql =
            "SELECT id FROM attendance WHERE student_id = ? AND attendance_date = ?";

        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setInt(1, studentId);
            ps.setString(2, date);

            ResultSet rs = ps.executeQuery();
            return rs.next();

        } catch (Exception e) {
            e.printStackTrace();
        }
        return false;
    }
    public static int getTotalClasses(int studentId) {

        String sql =
            "SELECT COUNT(*) FROM attendance WHERE student_id = ?";

        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setInt(1, studentId);
            ResultSet rs = ps.executeQuery();

            if (rs.next()) {
                return rs.getInt(1);
            }

        } catch (Exception e) {
            e.printStackTrace();
        }
        return 0;
    }
    public static int getPresentCount(int studentId) {

        String sql =
            "SELECT COUNT(*) FROM attendance WHERE student_id = ? AND status = 'Present'";

        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setInt(1, studentId);
            ResultSet rs = ps.executeQuery();

            if (rs.next()) {
                return rs.getInt(1);
            }

        } catch (Exception e) {
            e.printStackTrace();
        }
        return 0;
    }
}
