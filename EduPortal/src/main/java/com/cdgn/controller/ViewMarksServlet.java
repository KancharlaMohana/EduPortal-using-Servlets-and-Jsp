package com.cdgn.controller;

import java.io.IOException;
import java.util.List;
import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.*;

import com.cdgn.dao.MarksDAO;
import com.cdgn.model.Marks;

@WebServlet("/viewMarks")
public class ViewMarksServlet extends HttpServlet {
    protected void doGet(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {

        HttpSession session = request.getSession(false);

        // getting student ID from session
        Integer studentId = (Integer) session.getAttribute("studentId");

        if (studentId == null) {
            response.sendRedirect("studentDashboard");
            return;
        }

        List<Marks> marksList = MarksDAO.getMarksByStudentId(studentId);

        request.setAttribute("marksList", marksList);
        request.getRequestDispatcher("viewMarks.jsp").forward(request, response);
    }
}
