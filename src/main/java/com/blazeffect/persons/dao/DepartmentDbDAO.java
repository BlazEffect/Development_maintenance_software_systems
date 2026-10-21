package com.blazeffect.persons.dao;

import com.blazeffect.persons.domain.Department;
import com.blazeffect.persons.domain.Faculty;
import com.blazeffect.persons.excapltion.DAOException;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.LinkedList;
import java.util.List;


public class DepartmentDbDAO implements RepositoryDAO<Department> {
    private static final String select_all_department =
            "SELECT id, name, short_name, head, phone, id_faculty "
                    + "FROM department ORDER BY name ASC";
    private static final String select_department_ById =
            "SELECT id, name, short_name, head, phone, id_faculty "
                    + "FROM department WHERE id = ?";
    private static final String insert_department =
            "INSERT INTO department(name, short_name, head, phone, id_faculty)"
                    + "VALUES(?,?,?,?,?)";
    private static final String edit_department =
            "UPDATE department SET name = ?, short_name = ?, head = ?, phone = ?, id_faculty = ? "
                    + "WHERE id = ?";
    private static final String delete_department =
            "DELETE FROM department WHERE id = ?";

    private ConnectionBuilder builder = new DbConnectionBuilder();

    private Connection getConnection() throws SQLException {
        return builder.getConnection();
    }

    private FacultyDbDAO dao = new FacultyDbDAO();

    public DepartmentDbDAO() {
        // TODO Auto-generated constructor stub
    }

    @Override
    public Long insert(Department department) throws DAOException {
        try (Connection con = getConnection();
             PreparedStatement pst =
                     con.prepareStatement(insert_department, new String[] { "id" })) {
            Long Id = -1L;
            pst.setString(1, department.getName());
            pst.setString(2, department.getShortName());
            pst.setString(3, department.getHead());
            pst.setString(4, department.getPhone());
            if (department.getIdFaculty() != null) {
                pst.setLong(5, department.getIdFaculty());
            } else if (department.getFaculty() != null) {
                pst.setLong(5, department.getFaculty().getId());
            } else {
                pst.setNull(5, java.sql.Types.BIGINT);
            }
            pst.executeUpdate();
            ResultSet gk = pst.getGeneratedKeys();
            if (gk.next()) {
                Id = gk.getLong("id");
            }
            gk.close();
            return Id;
        } catch (Exception e) {
            throw new DAOException(e);
        }
    }

    @Override
    public void update(Department department) throws DAOException {
        try (Connection con = getConnection();
             PreparedStatement pst = con.prepareStatement(edit_department)) {
            pst.setString(1, department.getName());
            pst.setString(2, department.getShortName());
            pst.setString(3, department.getHead());
            pst.setString(4, department.getPhone());
            if (department.getIdFaculty() != null) {
                pst.setLong(5, department.getIdFaculty());
            } else if (department.getFaculty() != null) {
                pst.setLong(5, department.getFaculty().getId());
            } else {
                pst.setNull(5, java.sql.Types.BIGINT);
            }
            pst.setLong(6, department.getId());
            pst.executeUpdate();
        } catch (Exception e) {
            throw new DAOException(e);
        }
    }

    @Override
    public void delete(Long Id) throws DAOException {
        try (Connection con = getConnection();
             PreparedStatement pst = con.prepareStatement(delete_department)) {
            pst.setLong(1, Id);
            pst.executeUpdate();
        } catch (Exception e) {
            throw new DAOException(e);
        }
    }

    @Override
    public Department findById(Long Id) throws DAOException {
        Department department = null;
        try (Connection con = getConnection()) {
            PreparedStatement pst = con.prepareStatement(select_department_ById);
            pst.setLong(1, Id);
            ResultSet rs = pst.executeQuery();
            if (rs.next()) {
                department = fillDepartment(rs);
            }
            rs.close();
            pst.close();
        } catch (Exception e) {
            throw new DAOException(e);
        }
        return department;
    }

    @Override
    public List<Department> findAll() throws DAOException {
        List<Department> list = new LinkedList<>();
        try (Connection con = getConnection();
             PreparedStatement pst = con.prepareStatement(select_all_department);
             ResultSet rs = pst.executeQuery()) {
            while (rs.next()) {
                list.add(fillDepartment(rs));
            }
            rs.close();
        } catch (Exception e) {
            throw new DAOException(e);
        }
        return list;
    }

    private Department fillDepartment(ResultSet rs) throws SQLException, DAOException {
        Long idFaculty = rs.getLong("id_faculty");
        Department department = new Department();
        department.setId(rs.getLong("id"));
        department.setName(rs.getString("name"));
        department.setShortName(rs.getString("short_name"));
        department.setHead(rs.getString("head"));
        department.setPhone(rs.getString("phone"));
        department.setIdFaculty(idFaculty);

        if (!rs.wasNull()) {
            Faculty faculty = dao.findById(idFaculty);
            department.setFaculty(faculty);
        }
        return department;
    }
}