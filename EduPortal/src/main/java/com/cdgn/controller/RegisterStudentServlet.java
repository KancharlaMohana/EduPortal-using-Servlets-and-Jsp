package com.cdgn.controller;

import java.io.IOException;
import java.sql.SQLException;

import javax.servlet.RequestDispatcher;
import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

import com.cdgn.dao.StudentDAO;
import com.cdgn.model.Student;

@WebServlet("/registerStudent")
public class RegisterStudentServlet extends HttpServlet {

    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {

        Student student = new Student();

        student.setName(request.getParameter("name"));
        student.setEmail(request.getParameter("email"));
        student.setPassword(request.getParameter("password"));
        student.setDepartment(request.getParameter("department"));
        student.setYear(request.getParameter("year"));
        student.setRollNo(request.getParameter("rollNo"));
        student.setMobile(request.getParameter("mobile"));

        StudentDAO dao = new StudentDAO();

        try {
            boolean status = dao.registerStudent(student);

            RequestDispatcher rd = request.getRequestDispatcher("login.jsp");

            if (status) {
                dao.commit();
                response.sendRedirect("login.jsp");
            } else {
                dao.rollback();
                response.sendRedirect("error.jsp");
            }

        } catch (ClassNotFoundException e) {
			e.printStackTrace();
		} catch (SQLException e) {
			e.printStackTrace();
		}
    }
}
