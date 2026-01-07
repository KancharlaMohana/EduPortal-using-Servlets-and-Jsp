package com.cdgn.controller;

import java.io.IOException;
import java.util.List;
import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.*;
import com.cdgn.dao.StudentDAO;
import com.cdgn.model.Student;

@WebServlet("/viewAllStudents")
public class ViewAllStudentsServlet extends HttpServlet {

    protected void doGet(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {

        try {
            List<Student> list = StudentDAO.getAllStudents();
            request.setAttribute("students", list);
            request.getRequestDispatcher("viewAllStudents.jsp").forward(request, response);
        } 
        catch (Exception e) {
            e.printStackTrace();
            response.sendRedirect("error.jsp");
        }
    }
}
