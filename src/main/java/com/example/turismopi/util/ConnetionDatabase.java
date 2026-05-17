package com.example.turismopi.util;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

public class ConnetionDatabase {
    private static final String url = "jdbc:postgresql://localhost:5432/ProyectoIntegrador"; //Nombre de su base de datos
    private static final String username = "postgres";

    private ConnetionDatabase() {}

    public static Connection getConnection() {
        try {
            Class.forName("org.postgresql.Driver");
        } catch (ClassNotFoundException e) {
            e.printStackTrace();
        }

        try {
            return DriverManager.getConnection(url, username, "");//Contraseña postgres
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return null;
    }
}
