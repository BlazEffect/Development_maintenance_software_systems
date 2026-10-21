package com.blazeffect.persons;

import com.blazeffect.persons.dao.ConnectionProperty;
import com.blazeffect.persons.dao.DepartmentDbDAO;
import com.blazeffect.persons.excapltion.DAOException;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

import java.io.FileNotFoundException;
import java.io.IOException;

@WebServlet("/deletedepartment")
public class DeleteDepartmentServlet extends HttpServlet {

    private static final long serialVersionUID = 1L;

    ConnectionProperty prop;

    public DeleteDepartmentServlet() throws FileNotFoundException, IOException {
        super();
        prop = new ConnectionProperty();
    }

    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {

        DepartmentDbDAO dao = new DepartmentDbDAO();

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
            response.sendRedirect(request.getContextPath() + "/department");
            return;
        }

        try {
            dao.delete(deleteId);
        } catch (DAOException e) {
            e.printStackTrace();
            request.getSession().setAttribute("flashError",
                    "Не удалось удалить кафедру id=" + deleteId
                            + ": " + e.getMessage());
        }

        response.sendRedirect(request.getContextPath() + "/department");
    }
}