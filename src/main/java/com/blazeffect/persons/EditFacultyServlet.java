package com.blazeffect.persons;

import com.blazeffect.persons.dao.ConnectionProperty;
import com.blazeffect.persons.dao.FacultyDbDAO;
import com.blazeffect.persons.domain.Faculty;
import com.blazeffect.persons.excapltion.DAOException;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

import java.io.FileNotFoundException;
import java.io.IOException;
import java.util.List;

@WebServlet("/editfaculty")
public class EditFacultyServlet extends HttpServlet {

    private static final long serialVersionUID = 1L;

    ConnectionProperty prop;

    public EditFacultyServlet() throws FileNotFoundException, IOException {
        super();
        prop = new ConnectionProperty();
    }

    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {

        response.setContentType("text/html");

        String userPath;
        List<Faculty> faculties;
        Faculty editFaculty = null;
        FacultyDbDAO dao = new FacultyDbDAO();

        try {
            faculties = dao.findAll();
            request.setAttribute("faculties", faculties);
        } catch (DAOException e) {
            e.printStackTrace();
        }

        String strId = request.getParameter("id");
        Long id = null;
        if (strId != null && !strId.isEmpty()) {
            try {
                id = Long.parseLong(strId);
            } catch (NumberFormatException e) {
                e.printStackTrace();
            }
        }

        if (id != null) {
            try {
                editFaculty = dao.findById(id);
            } catch (DAOException e) {
                e.printStackTrace();
            }
        }

        request.setAttribute("facultyEdit", editFaculty);

        userPath = request.getServletPath();
        if ("/editfaculty".equals(userPath)) {
            request.getRequestDispatcher("/views/editfaculty.jsp")
                    .forward(request, response);
        }
    }

    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {

        FacultyDbDAO dao = new FacultyDbDAO();

        String strId = request.getParameter("inputId");
        if (strId == null || strId.isEmpty()) {
            strId = request.getParameter("id");
        }

        Long id = null;
        if (strId != null && !strId.isEmpty()) {
            try {
                id = Long.parseLong(strId);
            } catch (NumberFormatException e) {
                e.printStackTrace();
            }
        }

        String name = request.getParameter("inputName");
        String shortName = request.getParameter("inputShortName");
        String dean = request.getParameter("inputDean");
        String phone = request.getParameter("inputPhone");

        if (id == null || isBlank(name) || isBlank(shortName)) {
            request.setAttribute("error",
                    "id, название и сокращение обязательны");
            doGet(request, response);
            return;
        }

        Faculty editFaculty = new Faculty(
                id,
                name.trim(),
                shortName.trim(),
                dean == null ? null : dean.trim(),
                phone == null ? null : phone.trim()
        );

        try {
            dao.update(editFaculty);
        } catch (DAOException e) {
            e.printStackTrace();
            request.setAttribute("error", "Не удалось обновить факультет: " + e.getMessage());
            doGet(request, response);
            return;
        }

        response.sendRedirect(request.getContextPath() + "/faculty");
    }

    private static boolean isBlank(String s) {
        return s == null || s.trim().isEmpty();
    }
}