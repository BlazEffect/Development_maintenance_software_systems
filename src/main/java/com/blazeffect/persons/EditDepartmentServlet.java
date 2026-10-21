package com.blazeffect.persons;

import com.blazeffect.persons.dao.ConnectionProperty;
import com.blazeffect.persons.dao.DepartmentDbDAO;
import com.blazeffect.persons.dao.FacultyDbDAO;
import com.blazeffect.persons.domain.Department;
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

@WebServlet("/editdepartment")
public class EditDepartmentServlet extends HttpServlet {

    private static final long serialVersionUID = 1L;

    ConnectionProperty prop;

    public EditDepartmentServlet() throws FileNotFoundException, IOException {
        super();
        prop = new ConnectionProperty();
    }

    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {

        response.setContentType("text/html");

        String userPath;
        List<Department> departments;
        List<Faculty> faculties;
        Department editDepartment = null;

        DepartmentDbDAO dao = new DepartmentDbDAO();
        FacultyDbDAO daoFaculty = new FacultyDbDAO();

        try {
            departments = dao.findAll();
            faculties = daoFaculty.findAll();

            for (Department d : departments) {
                d.setFaculty(daoFaculty.FindById(d.getIdFaculty(), faculties));
            }

            request.setAttribute("departments", departments);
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
                editDepartment = dao.findById(id);
            } catch (DAOException e) {
                e.printStackTrace();
            }
        }

        request.setAttribute("departmentEdit", editDepartment);

        userPath = request.getServletPath();
        if ("/editdepartment".equals(userPath)) {
            request.getRequestDispatcher("/views/editdepartment.jsp")
                    .forward(request, response);
        }
    }

    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {

        DepartmentDbDAO dao = new DepartmentDbDAO();
        FacultyDbDAO daoFaculty = new FacultyDbDAO();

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
        String head = request.getParameter("inputHead");
        String phone = request.getParameter("inputPhone");
        String idFacultyStr = request.getParameter("inputFacultyId");

        if (id == null || isBlank(name) || isBlank(shortName) || isBlank(idFacultyStr)) {
            request.setAttribute("error",
                    "id, название, сокращение и факультет обязательны");
            doGet(request, response);
            return;
        }

        try {
            Long idFaculty = Long.valueOf(idFacultyStr);

            Faculty faculty = daoFaculty.findById(idFaculty);
            if (faculty == null) {
                request.setAttribute("error",
                        "Факультет с id=" + idFaculty + " не найден");
                doGet(request, response);
                return;
            }

            Department editDepartment = new Department(
                    id,
                    name.trim(),
                    shortName.trim(),
                    head == null ? null : head.trim(),
                    phone == null ? null : phone.trim(),
                    idFaculty,
                    faculty
            );

            dao.update(editDepartment);
        } catch (DAOException | NumberFormatException e) {
            e.printStackTrace();
            request.setAttribute("error",
                    "Не удалось обновить кафедру: " + e.getMessage());
            doGet(request, response);
            return;
        }

        response.sendRedirect(request.getContextPath() + "/department");
    }

    private static boolean isBlank(String s) {
        return s == null || s.trim().isEmpty();
    }
}