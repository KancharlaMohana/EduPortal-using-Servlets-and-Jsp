package com.cdgn.controller;

import java.io.IOException;
import java.util.List;

import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

import com.cdgn.dao.FacultyDAO;
import com.cdgn.model.Faculty;
@WebServlet("/viewAllFaculty")
public class ViewAllFacultyServlet extends HttpServlet {
    protected void doGet(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {

        FacultyDAO dao = new FacultyDAO();
        List<Faculty> list = dao.getAllFaculty();

        request.setAttribute("facultyList", list);
        request.getRequestDispatcher("viewAllFaculty.jsp").forward(request, response);
    }
}
