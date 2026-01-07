package com.cdgn.dao;

import java.sql.*;
import com.cdgn.model.Admin;
import com.cdgn.model.Student;
import com.cdgn.connection.DBConnection;

public class AdminDAO {
	Connection con = null;
	public boolean registerAdmin(Admin a) throws SQLException, ClassNotFoundException {
		String query = "INSERT INTO admin(name, email, password, mobile) VALUES (?,?,?,?)";
			con = DBConnection.getConnection();
			con.setAutoCommit(false);
			PreparedStatement ps = con.prepareStatement(query);
			ps.setString(1, a.getName());
			ps.setString(2, a.getEmail());
			ps.setString(3, a.getPassword());
			ps.setString(4, a.getMobile());
			
			int status = ps.executeUpdate();
			if(status != -1) {
				return true;
			}
			else {
				return false;
			}
	}

	    public void commit() throws SQLException {
	        con.commit();
	    }

	    public void rollback() throws SQLException {
	        con.rollback();
	    }

	public static boolean login(String email, String password) throws SQLException, ClassNotFoundException {
		Connection con = DBConnection.getConnection();
		PreparedStatement ps = con.prepareStatement("SELECT * FROM admin WHERE email=? AND password=?");
		ps.setString(1, email);
		ps.setString(2, password);
		ResultSet set = ps.executeQuery();
		if (set.next()) {
			return true;
		}
		return false;
	}

	public static Admin getAdminByEmail(String email) {
		Admin s = null;
        try {
            Connection con = DBConnection.getConnection();
            PreparedStatement ps = con.prepareStatement("SELECT * FROM admin WHERE email=?");
            ps.setString(1, email);
            ResultSet rs = ps.executeQuery();

            if (rs.next()) {
                s = new Admin();
                s.setId(rs.getInt("id"));
                s.setName(rs.getString("name"));
                s.setEmail(rs.getString("email"));
            }

        } catch (Exception e) {
            e.printStackTrace();
        }
        return s;
	}

}
