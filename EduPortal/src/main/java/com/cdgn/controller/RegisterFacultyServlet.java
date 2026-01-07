package com.cdgn.controller;

import java.io.IOException;
import java.sql.SQLException;

import javax.servlet.RequestDispatcher;
import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.*;
import com.cdgn.dao.FacultyDAO;
import com.cdgn.dao.StudentDAO;
import com.cdgn.model.Faculty;

@WebServlet("/registerFaculty")
public class RegisterFacultyServlet extends HttpServlet {

    protected void doGet(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
    	
            String name = request.getParameter("name");
            String email = request.getParameter("email");
            String password = request.getParameter("password");
            String department = request.getParameter("department");
            String subject = request.getParameter("subject");
            String mobile = request.getParameter("mobile");

            Faculty faculty = new Faculty();
            faculty.setName(name);
            faculty.setEmail(email);
            faculty.setPassword(password);
            faculty.setDepartment(department);
            faculty.setSubject(subject);
            faculty.setMobile(mobile);

            FacultyDAO dao = new FacultyDAO();

            try {
                boolean status = dao.registerFaculty(faculty);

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