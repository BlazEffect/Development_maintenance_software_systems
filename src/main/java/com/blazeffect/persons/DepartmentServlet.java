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

    protected void doPost(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        // TODO Auto-generated method stub
        doGet(request, response);
    }
}