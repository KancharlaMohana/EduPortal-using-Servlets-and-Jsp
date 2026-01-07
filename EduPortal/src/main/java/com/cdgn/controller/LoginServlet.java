package com.cdgn.controller;

import java.io.IOException;
import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import javax.servlet.http.HttpSession;

import com.cdgn.dao.AdminDAO;
import com.cdgn.dao.FacultyDAO;
import com.cdgn.dao.StudentDAO;

@WebServlet("/login")
public class LoginServlet extends HttpServlet {

	protected void doGet(HttpServletRequest request, HttpServletResponse response)
			throws ServletException, IOException {

		String email = request.getParameter("email");
		String password = request.getParameter("password");
		String role = request.getParameter("role");

		HttpSession session = request.getSession();

		try {

			if ("student".equals(role)) {
				boolean flag = StudentDAO.login(email, password);

				if (flag) {
					session.setAttribute("studentEmail", email);
					response.sendRedirect("studentDashboard");
					return;
				}
				else {
					request.setAttribute("message", "Invalid Login Credentials!");
					request.getRequestDispatcher("login.jsp").forward(request, response);
				}
			}

			else if ("faculty".equals(role)) {
				boolean flag = FacultyDAO.login(email, password);

				if (flag) {
					session.setAttribute("facultyEmail", email);
					response.sendRedirect("facultyDashboard");
					return;
				}
				else {
					request.setAttribute("message", "Invalid Login Credentials!");
					request.getRequestDispatcher("login.jsp").forward(request, response);
				}
			}

			else if ("admin".equals(role)) {
				boolean flag = AdminDAO.login(email, password);

				if (flag) {
					session.setAttribute("adminEmail", email);
					response.sendRedirect("adminDashboard");
					return;
				}
				else {
					request.setAttribute("message", "Invalid Login Credentials!");
					request.getRequestDispatcher("login.jsp").forward(request, response);
				}
			}

			

		} catch (Exception e) {
			e.printStackTrace();
		}
	}
}
