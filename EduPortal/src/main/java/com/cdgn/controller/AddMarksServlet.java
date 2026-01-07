package com.cdgn.controller;

import java.io.IOException;
import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.*;
import com.cdgn.dao.MarksDAO;

@WebServlet("/addMarks")
public class AddMarksServlet extends HttpServlet {

    protected void doGet(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {

        try {
            int studentId = Integer.parseInt(request.getParameter("studentId"));
            String subject = request.getParameter("subject");
            int marks = Integer.parseInt(request.getParameter("marks"));

            boolean status = MarksDAO.addMarks(studentId, subject, marks);

            if (status) {
                request.setAttribute("message", "Marks Added Successfully!");
                request.getRequestDispatcher("facultyDashboard").forward(request, response);
            } else {
                request.setAttribute("message", "Failed to Add Marks!");
                request.getRequestDispatcher("addMarks.jsp").forward(request, response);
            }

        } catch (Exception e) {
            e.printStackTrace();
            request.setAttribute("message", "Error: " + e.getMessage());
            request.getRequestDispatcher("addMarks.jsp").forward(request, response);
        }
    }
}
