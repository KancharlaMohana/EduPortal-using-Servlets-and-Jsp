package com.cdgn.controller;

import java.io.IOException;
import javax.servlet.*;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.*;

import com.cdgn.dao.StudentDAO;
import com.cdgn.model.Student;

@WebServlet("/updateStudent")
public class UpdateStudentServlet extends HttpServlet {

    protected void doGet(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {

        int id = Integer.parseInt(request.getParameter("id"));
        String name = request.getParameter("name");
        String email = request.getParameter("email");
        String password = request.getParameter("password");
        String department = request.getParameter("department");
        String year = request.getParameter("year");
        String rollNo = request.getParameter("rollNo");
        String mobile = request.getParameter("mobile");

        Student s = new Student();
        s.setId(id);
        s.setName(name);
        s.setEmail(email);
        s.setPassword(password);
        s.setDepartment(department);
        s.setYear(year);
        s.setRollNo(rollNo);
        s.setMobile(mobile);

        StudentDAO dao = new StudentDAO();
        boolean flag = dao.updateStudent(s);

        if (flag) {
            response.sendRedirect("viewAllStudents");   // 🔥 redirect back
        } else {
            request.setAttribute("msg", "Update Failed!");
            request.getRequestDispatcher("updateStudent.jsp").forward(request, response);
        }
    }
}

