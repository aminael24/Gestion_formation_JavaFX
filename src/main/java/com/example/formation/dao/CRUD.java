package com.example.formation.dao;

import java.sql.SQLException;
import java.util.List;
import java.util.Optional;

public interface CRUD<T, PK> {

    void create(T obj) throws SQLException;

    Optional<T> update(T obj) throws SQLException;

    Optional<T> delete(PK id) throws SQLException;

    Optional<T> get(PK id) throws SQLException;

    Optional<List<T>> getAll() throws SQLException;
}
