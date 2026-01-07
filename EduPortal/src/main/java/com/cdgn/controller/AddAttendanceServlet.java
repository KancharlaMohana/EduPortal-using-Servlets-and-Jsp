package com.cdgn.controller;

import java.io.IOException;
import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.*;

import com.cdgn.dao.AttendanceDAO;

@WebServlet("/addAttendance")
public class AddAttendanceServlet extends HttpServlet {

    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {

        String sid = request.getParameter("studentId");
        String date = request.getParameter("date");
        String status = request.getParameter("status");

        // Validation
        if (sid == null || date == null || status == null ||
            sid.isEmpty() || date.isEmpty() || status.isEmpty()) {

            request.setAttribute("msg", "All fields are required!");
            request.getRequestDispatcher("addAttendance.jsp").forward(request, response);
            return;
        }

        int studentId = Integer.parseInt(sid);

        boolean result = AttendanceDAO.addAttendance(studentId, date, status);

        if (result) {
            response.sendRedirect("facultyDashboard.jsp?msg=Attendance added successfully");
        } else {
            request.setAttribute("msg", "Failed to add attendance");
            request.getRequestDispatcher("addAttendance.jsp").forward(request, response);
        }
    }
}
