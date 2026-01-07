package com.cdgn.controller;

import java.io.IOException;
import java.util.List;

import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import com.cdgn.dao.AttendanceDAO;
import com.cdgn.model.Attendance;

@WebServlet("/viewAttendance")
public class ViewAttendanceServlet extends HttpServlet {
    protected void doGet(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {

        Integer studentId = (Integer) request.getSession().getAttribute("studentId");

        if (studentId == null) {
            response.sendRedirect("studentDashboard");
            return;
        }

        List<Attendance> list = AttendanceDAO.getAttendanceByStudentId(studentId);
        request.setAttribute("attendanceList", list);
        request.getRequestDispatcher("viewAttendence.jsp").forward(request, response);
    }
}

