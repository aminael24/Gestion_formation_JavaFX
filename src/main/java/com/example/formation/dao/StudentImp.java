package com.example.formation.dao;

import com.example.formation.model.Student;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

public class StudentImp implements CRUD<Student, String> {

    @Override
    public void create(Student s) throws SQLException {

        validateMoyenne(s.getMoyenne());

        Connection conn = DBConnection.getInstance().getConnection();
        String sql = "INSERT INTO student (id, name, moyenne, formation_id) VALUES (?, ?, ?, ?)";

        try (PreparedStatement pst = conn.prepareStatement(sql)) {
            pst.setString(1, s.getId());
            pst.setString(2, s.getName());
            pst.setFloat(3, s.getMoyenne());
            pst.setString(4, s.getFormationId());
            pst.executeUpdate();
        }
    }

    @Override
    public Optional<Student> update(Student s) throws SQLException {

        validateMoyenne(s.getMoyenne());

        Connection conn = DBConnection.getInstance().getConnection();
        String sql = "UPDATE student SET name=?, moyenne=?, formation_id=? WHERE id=?";

        try (PreparedStatement pst = conn.prepareStatement(sql)) {
            pst.setString(1, s.getName());
            pst.setFloat(2, s.getMoyenne());
            pst.setString(3, s.getFormationId());
            pst.setString(4, s.getId());

            if (pst.executeUpdate() > 0)
                return Optional.of(s);
        }
        return Optional.empty();
    }

    @Override
    public Optional<Student> delete(String id) throws SQLException {
        Optional<Student> s = get(id);
        if (s.isEmpty()) return Optional.empty();

        Connection conn = DBConnection.getInstance().getConnection();
        String sql = "DELETE FROM student WHERE id=?";

        try (PreparedStatement pst = conn.prepareStatement(sql)) {
            pst.setString(1, id);
            pst.executeUpdate();
        }

        return s;
    }

    @Override
    public Optional<Student> get(String id) throws SQLException {
        Connection conn = DBConnection.getInstance().getConnection();
        String sql = "SELECT * FROM student WHERE id=?";

        try (PreparedStatement pst = conn.prepareStatement(sql)) {
            pst.setString(1, id);
            ResultSet rs = pst.executeQuery();

            if (rs.next()) {
                return Optional.of(
                        new Student(
                                rs.getString("id"),
                                rs.getString("name"),
                                rs.getFloat("moyenne"),
                                rs.getString("formation_id")
                        )
                );
            }
        }
        return Optional.empty();
    }

    @Override
    public Optional<List<Student>> getAll() throws SQLException {
        List<Student> list = new ArrayList<>();
        Connection conn = DBConnection.getInstance().getConnection();
        String sql = "SELECT * FROM student";

        try (Statement st = conn.createStatement()) {
            ResultSet rs = st.executeQuery(sql);

            while (rs.next()) {
                list.add(new Student(
                        rs.getString("id"),
                        rs.getString("name"),
                        rs.getFloat("moyenne"),
                        rs.getString("formation_id")
                ));
            }
        }
        return Optional.of(list);
    }

    public List<Student> getByFormation(String formationId) throws SQLException {
        List<Student> list = new ArrayList<>();
        Connection conn = DBConnection.getInstance().getConnection();
        String sql = "SELECT * FROM student WHERE formation_id=?";

        try (PreparedStatement pst = conn.prepareStatement(sql)) {
            pst.setString(1, formationId);
            ResultSet rs = pst.executeQuery();

            while (rs.next()) {
                list.add(new Student(
                        rs.getString("id"),
                        rs.getString("name"),
                        rs.getFloat("moyenne"),
                        rs.getString("formation_id")
                ));
            }
        }
        return list;
    }

    // 🔥 Pour Dashboard
    public int countAll() throws SQLException {
        Connection conn = DBConnection.getInstance().getConnection();
        String sql = "SELECT COUNT(*) FROM student";

        try (Statement st = conn.createStatement()) {
            ResultSet rs = st.executeQuery(sql);
            rs.next();
            return rs.getInt(1);
        }
    }

    private void validateMoyenne(Float m) {
        if (m < 0 || m > 20)
            throw new IllegalArgumentException("La moyenne doit être comprise entre 0 et 20.");
    }
}
