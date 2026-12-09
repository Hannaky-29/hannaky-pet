
package com.hannakypet.autenticacion;

import com.hannakypet.conexion.ConexionBD;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;
import java.util.Optional;

public class AuthDAO {

    public record Usuario(
            int id,
            String usuario,
            String hash,
            String salt,
            int iteraciones
    ) {}

    // Busca un usuario por su nombre de usuario.
    public Optional<Usuario> buscarPorUsuario(String nombreUsuario)
            throws SQLException {

        String sql = """
                SELECT id_usuario, usuario, hash_contrasena,
                       salt, iteraciones
                FROM hannaky_pet_usuarios
                WHERE usuario = ?
                """;

        try (Connection conn = ConexionBD.obtenerConexion();
             PreparedStatement stmt = conn.prepareStatement(sql)) {

            stmt.setString(1, nombreUsuario);

            try (ResultSet rs = stmt.executeQuery()) {
                if (rs.next()) {
                    return Optional.of(new Usuario(
                            rs.getInt("id_usuario"),
                            rs.getString("usuario"),
                            rs.getString("hash_contrasena"),
                            rs.getString("salt"),
                            rs.getInt("iteraciones")
                    ));
                }
            }
        }

        return Optional.empty();
    }

    // Guarda un usuario con su contraseña protegida.
    public boolean registrar(
            String nombreUsuario,
            AuthService.Credencial credencial
    ) throws SQLException {

        String sql = """
                INSERT INTO hannaky_pet_usuarios
                (usuario, hash_contrasena, salt, iteraciones)
                VALUES (?, ?, ?, ?)
                """;

        try (Connection conn = ConexionBD.obtenerConexion();
             PreparedStatement stmt = conn.prepareStatement(
                     sql, Statement.RETURN_GENERATED_KEYS)) {

            stmt.setString(1, nombreUsuario);
            stmt.setString(2, credencial.hash());
            stmt.setString(3, credencial.salt());
            stmt.setInt(4, credencial.iteraciones());

            return stmt.executeUpdate() > 0;
        }
    }
}
