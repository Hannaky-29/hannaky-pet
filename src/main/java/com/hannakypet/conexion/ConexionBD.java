package com.hannakypet.conexion;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

public class ConexionBD {

    private static final String URL = obtenerVariable(
        "DB_URL",
        "jdbc:mariadb://localhost:3306/hannaky_pet_db"
    );

    private static final String USUARIO = obtenerVariableObligatoria("DB_USER");
    private static final String CONTRASENA = obtenerVariableObligatoria("DB_PASSWORD");

    static {
        try {
            Class.forName("org.mariadb.jdbc.Driver");
        } catch (ClassNotFoundException e) {
            throw new ExceptionInInitializerError(
                "No se encontró el driver de MariaDB."
            );
        }
    }

    private static String obtenerVariable(String nombre, String valorPorDefecto) {
        String valor = System.getenv(nombre);
        return (valor == null || valor.isBlank()) ? valorPorDefecto : valor;
    }

    private static String obtenerVariableObligatoria(String nombre) {
        String valor = System.getenv(nombre);

        if (valor == null || valor.isBlank()) {
            throw new IllegalStateException(
                "No está configurada la variable de entorno " + nombre
            );
        }

        return valor;
    }

    public static Connection obtenerConexion() throws SQLException {
        return DriverManager.getConnection(URL, USUARIO, CONTRASENA);
    }

    public static void cerrarConexion(Connection conn) {
        if (conn != null) {
            try {
                conn.close();
            } catch (SQLException e) {
                e.printStackTrace();
            }
        }
    }
}