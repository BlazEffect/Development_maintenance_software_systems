package com.blazeffect.persons;

import java.io.FileNotFoundException;
import java.io.IOException;
import java.util.List;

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

@WebServlet("/department")
public class DepartmentServlet extends HttpServlet {

    private static final long serialVersionUID = 1L;

    ConnectionProperty prop;

    public DepartmentServlet() throws FileNotFoundException, IOException {
        super();
        prop = new ConnectionProperty();
    }

    protected void doGet(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        response.setContentType("text/html");

        String userPath;
        List<Department> departments;
        List<Faculty> faculties;

        FacultyDbDAO daoFaculty = new FacultyDbDAO();
        DepartmentDbDAO dao = new DepartmentDbDAO();

        try {
            departments = dao.findAll();
            faculties = daoFaculty.findAll();

            for (Department department : departments) {
                department.setFaculty(
                        daoFaculty.FindById(department.getIdFaculty(), faculties));
            }

            request.setAttribute("departments", departments);
            request.setAttribute("faculties", faculties);
        } catch (DAOException e) {
            // TODO Auto-generated catch block
            e.printStackTrace();
        }

        userPath = request.getServletPath();
        if ("/department".equals(userPath)) {
            request.getRequestDispatcher("/views/department.jsp").forward(request, response);
        }
    }

    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {

        DepartmentDbDAO dao = new DepartmentDbDAO();
        FacultyDbDAO daoFaculty = new FacultyDbDAO();

        String name = request.getParameter("inputName");
        String shortName = request.getParameter("inputShortName");
        String head = request.getParameter("inputHead");
        String phone = request.getParameter("inputPhone");
        String idFacultyStr = request.getParameter("inputFacultyId"); // из <select>

        if (isBlank(name) || isBlank(shortName) || isBlank(idFacultyStr)) {
            request.setAttribute("error", "Название, сокращение и факультет обязательны");
            doGet(request, response);
            return;
        }

        Long idFaculty;
        try {
            idFaculty = Long.valueOf(idFacultyStr);
        } catch (NumberFormatException e) {
            request.setAttribute("error", "Некорректный идентификатор факультета");
            doGet(request, response);
            return;
        }

        try {
            Faculty faculty = daoFaculty.findById(idFaculty);
            if (faculty == null) {
                request.setAttribute("error", "Факультет с id=" + idFaculty + " не найден");
                doGet(request, response);
                return;
            }

            Department newDepartment = new Department(
                    name.trim(),
                    shortName.trim(),
                    head == null ? null : head.trim(),
                    phone == null ? null : phone.trim(),
                    idFaculty,
                    faculty
            );

            Long index = dao.insert(newDepartment);
            System.out.println("Adding result: " + index);

        } catch (DAOException e) {
            e.printStackTrace();
            request.setAttribute("error", "Не удалось сохранить кафедру: " + e.getMessage());
        }

        doGet(request, response);
    }

    private static boolean isBlank(String s) {
        return s == null || s.trim().isEmpty();
    }
}