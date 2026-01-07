package com.cdgn.controller;

import java.io.IOException;
import java.sql.*;

import javax.servlet.RequestDispatcher;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.*;
import com.cdgn.dao.AdminDAO;
import com.cdgn.model.Admin;

@WebServlet("/registerAdmin")
public class RegisterAdminServlet extends HttpServlet {
    protected void doGet(HttpServletRequest request, HttpServletResponse response) throws IOException {
    	Admin admin = new Admin();

        admin.setName(request.getParameter("name"));
        admin.setEmail(request.getParameter("email"));
        admin.setPassword(request.getParameter("password"));
        admin.setMobile(request.getParameter("mobile"));

        AdminDAO dao = new AdminDAO();

        try {
            boolean status = dao.registerAdmin(admin);

            RequestDispatcher rd = request.getRequestDispatcher("login.jsp");

            if (status) {
                dao.commit();
                response.sendRedirect("login.jsp");
            } else {
                dao.rollback();
                response.sendRedirect("error.jsp");
            }

        } catch (SQLException e) {
			e.printStackTrace();
		} catch (ClassNotFoundException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
    }
}