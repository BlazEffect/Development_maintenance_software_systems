package com.blazeffect.persons.dao;

import com.blazeffect.persons.domain.Faculty;
import com.blazeffect.persons.excapltion.DAOException;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.LinkedList;
import java.util.List;

public class FacultyDbDAO implements RepositoryDAO<Faculty> {

    public FacultyDbDAO() {
        // TODO Auto-generated constructor stub
    }

    private static final String select_all_faculty =
            "SELECT id, name, short_name, dean, phone FROM faculty ORDER BY name ASC";
    private static final String select_faculty_ById =
            "SELECT id, name, short_name, dean, phone FROM faculty WHERE id = ?";
    private static final String insert_faculty =
            "INSERT INTO faculty(name, short_name, dean, phone) VALUES(?, ?, ?, ?)";
    private static final String edit_faculty =
            "UPDATE faculty SET name = ?, short_name = ?, dean = ?, phone = ? WHERE id = ?";
    private static final String delete_faculty =
            "DELETE FROM faculty WHERE id = ?";

    private ConnectionBuilder builder = new DbConnectionBuilder();

    private Connection getConnection() throws SQLException {
        return builder.getConnection();
    }

    @Override
    public Long insert(Faculty faculty) throws DAOException {
        try (Connection con = getConnection();
             PreparedStatement pst =
                     con.prepareStatement(insert_faculty, new String[]{"id"})) {
            Long Id = -1L;
            pst.setString(1, faculty.getName());
            pst.setString(2, faculty.getShortName());
            pst.setString(3, faculty.getDean());
            pst.setString(4, faculty.getPhone());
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
    public void update(Faculty faculty) throws DAOException {
        try (Connection con = getConnection();
             PreparedStatement pst = con.prepareStatement(edit_faculty)) {
            pst.setString(1, faculty.getName());
            pst.setString(2, faculty.getShortName());
            pst.setString(3, faculty.getDean());
            pst.setString(4, faculty.getPhone());
            pst.setLong(5, faculty.getId());
            pst.executeUpdate();
        } catch (Exception e) {
            throw new DAOException(e);
        }
    }

    @Override
    public void delete(Long Id) throws DAOException {
        try (Connection con = getConnection();
             PreparedStatement pst = con.prepareStatement(delete_faculty)) {
            pst.setLong(1, Id);
            pst.executeUpdate();
        } catch (Exception e) {
            throw new DAOException(e);
        }
    }

    @Override
    public Faculty findById(Long Id) throws DAOException {
        Faculty faculty = null;
        try (Connection con = getConnection()) {
            PreparedStatement pst = con.prepareStatement(select_faculty_ById);
            pst.setLong(1, Id);
            ResultSet rs = pst.executeQuery();
            if (rs.next()) {
                faculty = fillFaculty(rs);
            }
            rs.close();
            pst.close();
        } catch (Exception e) {
            throw new DAOException(e);
        }
        return faculty;
    }

    @Override
    public List<Faculty> findAll() throws DAOException {
        List<Faculty> list = new LinkedList<>();
        try (Connection con = getConnection();
             PreparedStatement pst = con.prepareStatement(select_all_faculty);
             ResultSet rs = pst.executeQuery()) {
            while (rs.next()) {
                list.add(fillFaculty(rs));
            }
            rs.close();
        } catch (Exception e) {
            throw new DAOException(e);
        }
        return list;
    }

    private Faculty fillFaculty(ResultSet rs) throws SQLException {
        Faculty faculty = new Faculty();
        faculty.setId(rs.getLong("id"));
        faculty.setName(rs.getString("name"));
        faculty.setShortName(rs.getString("short_name"));
        faculty.setDean(rs.getString("dean"));
        faculty.setPhone(rs.getString("phone"));
        return faculty;
    }

    public Faculty FindById(Long id, List<Faculty> faculties) {
        if (faculties != null) {
            for (Faculty f : faculties) {
                if ((f.getId()).equals(id)) {
                    return f;
                }
            }
        } else {
            return null;
        }
        return null;
    }

    private Faculty FindById(Long id, ArrayList<Faculty> faculties) {
        if (faculties != null) {
            for (Faculty f : faculties) {
                if ((f.getId()).equals(id)) {
                    return f;
                }
            }
        } else {
            return null;
        }
        return null;
    }
}