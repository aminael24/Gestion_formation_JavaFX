package com.example.formation.dao;

import com.example.formation.model.Formation;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

public class FormationImp implements CRUD<Formation, String> {

    @Override
    public void create(Formation f) throws SQLException {
        Connection conn = DBConnection.getInstance().getConnection();
        String sql = "INSERT INTO formation (id, name) VALUES (?, ?)";

        try (PreparedStatement pst = conn.prepareStatement(sql)) {
            pst.setString(1, f.getId());
            pst.setString(2, f.getName());
            pst.executeUpdate();
        }
    }

    @Override
    public Optional<Formation> update(Formation f) throws SQLException {
        Connection conn = DBConnection.getInstance().getConnection();
        String sql = "UPDATE formation SET name=? WHERE id=?";

        try (PreparedStatement pst = conn.prepareStatement(sql)) {
            pst.setString(1, f.getName());
            pst.setString(2, f.getId());
            if (pst.executeUpdate() > 0) return Optional.of(f);
        }
        return Optional.empty();
    }

    @Override
    public Optional<Formation> delete(String id) throws SQLException {

        // Vérifier si formation contient des étudiants ❗
        Connection conn = DBConnection.getInstance().getConnection();
        String sqlCheck = "SELECT COUNT(*) FROM student WHERE formation_id=?";

        try (PreparedStatement pst = conn.prepareStatement(sqlCheck)) {
            pst.setString(1, id);
            ResultSet rs = pst.executeQuery();
            rs.next();
            if (rs.getInt(1) > 0) {
                throw new SQLException("Impossible de supprimer : formation non vide.");
            }
        }

        Optional<Formation> f = get(id);
        if (f.isEmpty()) return Optional.empty();

        String sql = "DELETE FROM formation WHERE id=?";
        try (PreparedStatement pst = conn.prepareStatement(sql)) {
            pst.setString(1, id);
            pst.executeUpdate();
        }
        return f;
    }

    @Override
    public Optional<Formation> get(String id) throws SQLException {
        Connection conn = DBConnection.getInstance().getConnection();
        String sql = "SELECT * FROM formation WHERE id=?";

        try (PreparedStatement pst = conn.prepareStatement(sql)) {
            pst.setString(1, id);
            ResultSet rs = pst.executeQuery();

            if (rs.next())
                return Optional.of(new Formation(rs.getString("id"), rs.getString("name")));
        }
        return Optional.empty();
    }

    @Override
    public Optional<List<Formation>> getAll() throws SQLException {
        List<Formation> list = new ArrayList<>();
        Connection conn = DBConnection.getInstance().getConnection();
        String sql = "SELECT * FROM formation";

        try (Statement st = conn.createStatement()) {
            ResultSet rs = st.executeQuery(sql);
            while (rs.next()) {
                list.add(new Formation(
                        rs.getString("id"),
                        rs.getString("name")
                ));
            }
        }
        return Optional.of(list);
    }

    public int countAll() throws SQLException {
        Connection conn = DBConnection.getInstance().getConnection();
        String sql = "SELECT COUNT(*) FROM formation";

        try (Statement st = conn.createStatement()) {
            ResultSet rs = st.executeQuery(sql);
            rs.next();
            return rs.getInt(1);
        }
    }
}
