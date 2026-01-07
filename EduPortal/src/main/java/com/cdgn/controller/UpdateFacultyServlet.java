package com.cdgn.controller;

import java.io.IOException;
import javax.servlet.*;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.*;

import com.cdgn.dao.FacultyDAO;
import com.cdgn.dao.StudentDAO;
import com.cdgn.model.Faculty;
import com.cdgn.model.Student;

@WebServlet("/updateFaculty")
public class UpdateFacultyServlet extends HttpServlet {

    protected void doGet(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {

        int id = Integer.parseInt(request.getParameter("id"));
        String name = request.getParameter("name");
        String email = request.getParameter("email");
        String password = request.getParameter("password");
        String department = request.getParameter("department");
        String subject = request.getParameter("subject");
        String mobile = request.getParameter("mobile");

        Faculty s = new Faculty();
        s.setId(id);
        s.setName(name);
        s.setEmail(email);
        s.setPassword(password);
        s.setDepartment(department);
        s.setSubject(subject);
        s.setMobile(mobile);

        FacultyDAO dao = new FacultyDAO();
        boolean flag = dao.updateFaculty(s);

        if (flag) {
            response.sendRedirect("viewAllStudents");   // 🔥 redirect back
        } else {
            request.setAttribute("msg", "Update Failed!");
            request.getRequestDispatcher("updateFaculty.jsp").forward(request, response);
        }
    }
}

