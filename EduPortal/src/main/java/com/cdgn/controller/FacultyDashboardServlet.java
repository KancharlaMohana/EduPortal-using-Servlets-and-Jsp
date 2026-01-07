package com.cdgn.controller;

import java.io.IOException;
import javax.servlet.*;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.*;
import com.cdgn.dao.FacultyDAO;
import com.cdgn.model.Faculty;

@WebServlet("/facultyDashboard")
public class FacultyDashboardServlet extends HttpServlet {
    protected void doGet(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {

        HttpSession session = request.getSession(false);

        if (session == null || session.getAttribute("facultyEmail") == null) {
            response.sendRedirect("login.jsp");
            return;
        }

        String email = (String) session.getAttribute("facultyEmail");
        Faculty faculty = FacultyDAO.getFacultyByEmail(email);
        request.setAttribute("faculty", faculty);

        RequestDispatcher rd = request.getRequestDispatcher("facultyDashboard.jsp");
        rd.forward(request, response);
    }
}
