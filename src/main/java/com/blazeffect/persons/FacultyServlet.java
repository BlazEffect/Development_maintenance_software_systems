package com.blazeffect.persons;

import java.io.FileNotFoundException;
import java.io.IOException;
import java.util.List;

import com.blazeffect.persons.dao.ConnectionProperty;
import com.blazeffect.persons.dao.FacultyDbDAO;
import com.blazeffect.persons.domain.Faculty;
import com.blazeffect.persons.excapltion.DAOException;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

@WebServlet("/faculty")
public class FacultyServlet extends HttpServlet {

    private static final long serialVersionUID = 1L;

    ConnectionProperty prop;

    /**
     * @throws IOException
     * @throws FileNotFoundException
     * @see HttpServlet#HttpServlet()
     */
    public FacultyServlet() throws FileNotFoundException, IOException {
        super();
        // TODO Auto-generated constructor stub
        prop = new ConnectionProperty();
    }

    /**
     * @see HttpServlet#doGet(HttpServletRequest request, HttpServletResponse
     *      response)
     */
    protected void doGet(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        response.setContentType("text/html");

        String userPath;
        List<Faculty> faculties;
        FacultyDbDAO dao = new FacultyDbDAO();

        try {
            faculties = dao.findAll();
            request.setAttribute("faculties", faculties);
        } catch (DAOException e) {
            // TODO Auto-generated catch block
            e.printStackTrace();
        }

        userPath = request.getServletPath();
        if ("/faculty".equals(userPath)) {
            request.getRequestDispatcher("/views/faculty.jsp").forward(request, response);
        }
    }

    /**
     * @see HttpServlet#doPost(HttpServletRequest request, HttpServletResponse
     *      response)
     */
    protected void doPost(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        // TODO Auto-generated method stub
        doGet(request, response);
    }
}