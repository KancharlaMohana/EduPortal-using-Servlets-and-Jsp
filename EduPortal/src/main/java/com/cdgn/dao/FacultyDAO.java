package com.cdgn.dao;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;

import com.cdgn.model.Faculty;
import com.cdgn.connection.DBConnection;

public class FacultyDAO {
	Connection con = null;
	public boolean registerFaculty(Faculty s) throws SQLException, ClassNotFoundException {
		con = DBConnection.getConnection();
        con.setAutoCommit(false); 
        String sql = "INSERT INTO faculty(name,email,password,department,subject,mobile) VALUES (?,?,?,?,?,?)";
        PreparedStatement ps = con.prepareStatement(sql);

        ps.setString(1, s.getName());
        ps.setString(2, s.getEmail());
        ps.setString(3, s.getPassword());
        ps.setString(4, s.getDepartment());
        ps.setString(5, s.getSubject());
        ps.setString(6, s.getMobile());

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

	public static boolean login(String email, String password) throws SQLException, ClassNotFoundException {
		Connection con = DBConnection.getConnection();
		PreparedStatement ps = con.prepareStatement("SELECT * FROM faculty WHERE email=? AND password=?");
		ps.setString(1, email);
		ps.setString(2, password);
		ResultSet set = ps.executeQuery();
		if (set.next()) {
			return true;
		}
		return false;
	}

	public static Faculty getFacultyByEmail(String email) {
		Faculty s = null;
		try {
			Connection con = DBConnection.getConnection();
			PreparedStatement ps = con.prepareStatement("SELECT * FROM faculty WHERE email=?");
			ps.setString(1, email);
			ResultSet rs = ps.executeQuery();

			if (rs.next()) {
				s = new Faculty();
				s.setId(rs.getInt("id"));
				s.setName(rs.getString("name"));
				s.setEmail(rs.getString("email"));
				s.setDepartment(rs.getString("department"));
				s.setSubject(rs.getString("subject"));
				s.setMobile(rs.getString("mobile"));
			}

		} catch (Exception e) {
			e.printStackTrace();
		}
		return s;
	}

	public List<Faculty> getAllFaculty() {
		List<Faculty> list = new ArrayList<>();
		try {
			Connection con = DBConnection.getConnection();
			String sql = "SELECT * FROM faculty";
			PreparedStatement ps = con.prepareStatement(sql);
			ResultSet rs = ps.executeQuery();

			while (rs.next()) {
				Faculty f = new Faculty();
				f.setId(rs.getInt("id"));
				f.setName(rs.getString("name"));
				f.setEmail(rs.getString("email"));
				f.setPassword(rs.getString("password"));
				f.setDepartment(rs.getString("department"));
				f.setSubject(rs.getString("subject"));
				f.setMobile(rs.getString("mobile"));
				list.add(f);
			}

			rs.close();
			ps.close();
			con.close(); // very important

		} catch (Exception e) {
			e.printStackTrace();
		}
		return list;
	}

	public boolean deleteFaculty(int id) {
		String sql = "DELETE FROM faculty WHERE id = ?";
		try (Connection con = DBConnection.getConnection(); PreparedStatement ps = con.prepareStatement(sql)) {

			ps.setInt(1, id);
			return ps.executeUpdate() > 0;

		} catch (Exception e) {
			e.printStackTrace();
			return false;
		}
	}

	public boolean updateFaculty(Faculty s) {
		// TODO Auto-generated method stub
		return false;
	}

	public Faculty getFacultyById(int id) {
		// TODO Auto-generated method stub
		return null;
	}

}
