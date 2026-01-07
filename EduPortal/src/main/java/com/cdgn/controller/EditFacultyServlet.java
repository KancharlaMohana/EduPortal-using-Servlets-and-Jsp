package com.cdgn.controller;

import java.io.IOException;
import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

import com.cdgn.dao.FacultyDAO;
import com.cdgn.model.Faculty;

@WebServlet("/editFaculty")
public class EditFacultyServlet extends HttpServlet {

    protected void doGet(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {

        int id = Integer.parseInt(request.getParameter("id"));

        FacultyDAO dao = new FacultyDAO();
        Faculty s = dao.getFacultyById(id);

        request.setAttribute("student", s);
        request.getRequestDispatcher("updateFaculty").forward(request, response);
    }
}
