package com.cdgn.controller;

import java.io.IOException;
import javax.servlet.*;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.*;
import com.cdgn.dao.StudentDAO;
import com.cdgn.model.Student;

@WebServlet("/studentDashboard")
public class StudentDashboardServlet extends HttpServlet {
    protected void doGet(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {

        HttpSession session = request.getSession(false);

        // If session expired or not logged in
        if (session == null || session.getAttribute("studentEmail") == null) {
            response.sendRedirect("login.jsp");
            return;
        }

        String email = (String) session.getAttribute("studentEmail");

        // Get student object using email
        Student student = StudentDAO.getStudentByEmail(email);

        // Store studentId in session so attendance can use it later
        session.setAttribute("studentId", student.getId());

        // Store student object for dashboard display
        request.setAttribute("student", student);

        RequestDispatcher rd = request.getRequestDispatcher("studentDashboard.jsp");
        rd.forward(request, response);
    }
}
