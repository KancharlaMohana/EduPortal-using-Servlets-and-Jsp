package com.cdgn.dao;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;

import com.cdgn.model.Student;
import com.cdgn.connection.DBConnection;

public class StudentDAO {
	Connection con = null;
	public boolean registerStudent(Student s) throws SQLException, ClassNotFoundException {
		con = DBConnection.getConnection();
        con.setAutoCommit(false); 
        String sql = "INSERT INTO student(name,email,password,department,year,rollno,mobile) VALUES (?,?,?,?,?,?,?)";
        PreparedStatement ps = con.prepareStatement(sql);

        ps.setString(1, s.getName());
        ps.setString(2, s.getEmail());
        ps.setString(3, s.getPassword());
        ps.setString(4, s.getDepartment());
        ps.setString(5, s.getYear());
        ps.setString(6, s.getRollNo());
        ps.setString(7, s.getMobile());

        int status = ps.executeUpdate();
		if(status != -1) {
			return true;
		}
		return false;
    }

    public void commit() throws SQLException {
        con.commit();
    }

    public void rollback() throws SQLException {
        con.rollback();
    }

    public static Student getStudentByEmail(String email) {

        Student student = null;

        try {
            Connection con = DBConnection.getConnection();
            String sql = "SELECT * FROM student WHERE email = ?";
            PreparedStatement ps = con.prepareStatement(sql);
            ps.setString(1, email);

            ResultSet rs = ps.executeQuery();

            if (rs.next()) {
                student = new Student();
                student.setId(rs.getInt("id"));
                student.setName(rs.getString("name"));
                student.setEmail(rs.getString("email"));
                student.setPassword(rs.getString("password"));
                student.setDepartment(rs.getString("department"));
                student.setYear(rs.getString("year"));
                student.setRollNo(rs.getString("roll_no"));
                student.setMobile(rs.getString("mobile"));
            }

        } catch (Exception e) {
            e.printStackTrace();
        }

        return student;
    }


	public static boolean login(String email, String password) throws SQLException, ClassNotFoundException {
		Connection con = DBConnection.getConnection();
		PreparedStatement ps = con.prepareStatement("SELECT * FROM student WHERE email=? AND password=?");
		ps.setString(1, email);
		ps.setString(2, password);
		ResultSet set = ps.executeQuery();
		if (set.next()) {
			return true;
		}
		return false;
	}

	public static List<Student> getAllStudents() {
		List<Student> list = new ArrayList<>();
		try {
			Connection con = DBConnection.getConnection();
			PreparedStatement ps = con.prepareStatement("SELECT * FROM student");
			ResultSet rs = ps.executeQuery();
			while (rs.next()) {
				Student s = new Student();
				s.setId(rs.getInt("id"));
				s.setName(rs.getString("name"));
				s.setEmail(rs.getString("email"));
				s.setPassword(rs.getString("password"));
				s.setDepartment(rs.getString("department"));
				s.setYear(rs.getString("year"));
				s.setRollNo(rs.getString("rollNo"));
				s.setMobile(rs.getString("mobile"));
				list.add(s);
			}
		} catch (Exception e) {
			e.printStackTrace();
		}
		return list;
	}

	public static void deleteStudent(int id) {
		try {
			Connection con = DBConnection.getConnection();
			PreparedStatement ps = con.prepareStatement("DELETE FROM student WHERE id=?");
			ps.setInt(1, id);
			ps.executeUpdate();
		} catch (Exception e) {
			e.printStackTrace();
		}
	}

	public static Student getStudentById(int id) {
		Student s = null;
		try {
			Connection con = DBConnection.getConnection();
			PreparedStatement ps = con.prepareStatement("SELECT * FROM student WHERE id=?");
			ps.setInt(1, id);
			ResultSet rs = ps.executeQuery();
			if (rs.next()) {
				s = new Student();
				s.setId(rs.getInt("id"));
				s.setName(rs.getString("name"));
				s.setEmail(rs.getString("email"));
				s.setPassword(rs.getString("password"));
				s.setDepartment(rs.getString("department"));
				s.setYear(rs.getString("year"));
				s.setRollNo(rs.getString("rollNo"));
				s.setMobile(rs.getString("mobile"));
			}
		} catch (Exception e) {
			e.printStackTrace();
		}
		return s;
	}

	public static boolean updateStudent(Student student) {
		String sql = "UPDATE student SET name=?, email=?, department=?, year=?, rollNo=?, mobile=? WHERE id=?";
		try (Connection con = DBConnection.getConnection(); PreparedStatement ps = con.prepareStatement(sql)) {

			ps.setString(1, student.getName());
			ps.setString(2, student.getEmail());
			ps.setString(3, student.getDepartment());
			ps.setString(4, student.getYear());
			ps.setString(5, student.getRollNo());
			ps.setString(6, student.getMobile());
			ps.setInt(7, student.getId());

			return ps.executeUpdate() > 0;
		} catch (Exception e) {
			e.printStackTrace();
		}
		return false;
	}

}
