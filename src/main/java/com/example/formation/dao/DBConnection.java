package com.example.formation.dao;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

public class DBConnection {
    private static DBConnection instance;
    private Connection connection;
    private final String url = "jdbc:mysql://localhost:3306/gestion_formation";
    private final String user = "root";
    private final String password = "12345";

    private DBConnection() throws SQLException {
        try {

            this.connection = DriverManager.getConnection(url, user, password);
            System.out.println("Connected to database.");
        } catch (SQLException e) {
            System.out.println("Erreur lors de la connexion à la DB");
            throw e;
        }
    }

    public static DBConnection getInstance() throws SQLException {
        if (instance == null) {
            instance = new DBConnection();
        }
        return instance;
    }

    // Getter pour la connection
    public Connection getConnection() {
        return connection;
    }
}
