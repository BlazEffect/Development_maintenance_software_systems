package com.blazeffect.persons;

import com.blazeffect.persons.dao.ConnectionProperty;
import com.blazeffect.persons.dao.FacultyDbDAO;
import com.blazeffect.persons.excapltion.DAOException;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

import java.io.FileNotFoundException;
import java.io.IOException;

@WebServlet("/deletefaculty")
public class DeleteFacultyServlet extends HttpServlet {

    private static final long serialVersionUID = 1L;

    ConnectionProperty prop;

    public DeleteFacultyServlet() throws FileNotFoundException, IOException {
        super();
        prop = new ConnectionProperty();
    }

    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {

        FacultyDbDAO dao = new FacultyDbDAO();

        String strId = request.getParameter("id");
        Long deleteId = null;
        if (strId != null && !strId.isEmpty()) {
            try {
                deleteId = Long.parseLong(strId);
            } catch (NumberFormatException e) {
                e.printStackTrace();
            }
        }

        if (deleteId == null) {
            response.sendRedirect(request.getContextPath() + "/faculty");
            return;
        }

        try {
            dao.delete(deleteId);
        } catch (DAOException e) {
            e.printStackTrace();
            request.getSession().setAttribute("flashError",
                    "Не удалось удалить факультет id=" + deleteId
                            + ": " + e.getMessage());
        }

        response.sendRedirect(request.getContextPath() + "/faculty");
    }
}