
package com.hannakypet.dao;

import java.sql.Connection;
import java.sql.Date;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Time;
import java.sql.Statement;
import java.util.ArrayList;
import java.util.List;

import com.hannakypet.conexion.ConexionBD;
import com.hannakypet.modelo.Cita;

/**
 * DAO encargado de gestionar las operaciones de persistencia
 * de las citas veterinarias de HannakyPet.
 */
public class CitaDAO {

    /**
     * Consulta todas las citas incluyendo el nombre de la mascota.
     */
    public List<Cita> consultarTodasLasCitas() throws SQLException {
        List<Cita> lista = new ArrayList<>();

        String sql = """
            SELECT c.id_cita, c.id_mascota, m.nombre_mascota,
                   c.fecha_cita, c.hora_cita, c.motivo,
                   c.estado, c.observaciones
            FROM citas c
            INNER JOIN mascotas m ON c.id_mascota = m.id_mascota
            ORDER BY c.fecha_cita ASC, c.hora_cita ASC
            """;

        try (Connection conn = ConexionBD.obtenerConexion();
             PreparedStatement stmt = conn.prepareStatement(sql);
             ResultSet rs = stmt.executeQuery()) {

            while (rs.next()) {
                Cita cita = new Cita();

                cita.setIdCita(rs.getInt("id_cita"));
                cita.setIdMascota(rs.getInt("id_mascota"));
                cita.setNombreMascota(rs.getString("nombre_mascota"));
                cita.setFechaCita(rs.getDate("fecha_cita").toString());
                cita.setHoraCita(rs.getTime("hora_cita").toString());
                cita.setMotivo(rs.getString("motivo"));
                cita.setEstado(rs.getString("estado"));
                cita.setObservaciones(rs.getString("observaciones"));

                lista.add(cita);
            }
        }

        return lista;
    }

    /**
     * Registra una nueva cita y recupera su identificador.
     */
    public boolean registrarCita(Cita cita) throws SQLException {
        String sql = """
            INSERT INTO citas
                (id_mascota, fecha_cita, hora_cita,
                 motivo, estado, observaciones)
            VALUES (?, ?, ?, ?, ?, ?)
            """;

        try (Connection conn = ConexionBD.obtenerConexion();
             PreparedStatement stmt = conn.prepareStatement(
                 sql, Statement.RETURN_GENERATED_KEYS)) {

            stmt.setInt(1, cita.getIdMascota());
            stmt.setDate(2, Date.valueOf(cita.getFechaCita()));
            stmt.setTime(3, convertirHora(cita.getHoraCita()));
            stmt.setString(4, cita.getMotivo());
            stmt.setString(5, cita.getEstado());
            stmt.setString(6, cita.getObservaciones());

            int filasAfectadas = stmt.executeUpdate();

            if (filasAfectadas > 0) {
                try (ResultSet claves = stmt.getGeneratedKeys()) {
                    if (claves.next()) {
                        cita.setIdCita(claves.getInt(1));
                    }
                }

                return true;
            }

            return false;
        }
    }

    /**
     * Actualiza los datos de una cita existente.
     */
    public boolean actualizarCita(Cita cita) throws SQLException {
        String sql = """
            UPDATE citas
            SET id_mascota = ?, fecha_cita = ?, hora_cita = ?,
                motivo = ?, estado = ?, observaciones = ?
            WHERE id_cita = ?
            """;

        try (Connection conn = ConexionBD.obtenerConexion();
             PreparedStatement stmt = conn.prepareStatement(sql)) {

            stmt.setInt(1, cita.getIdMascota());
            stmt.setDate(2, Date.valueOf(cita.getFechaCita()));
            stmt.setTime(3, convertirHora(cita.getHoraCita()));
            stmt.setString(4, cita.getMotivo());
            stmt.setString(5, cita.getEstado());
            stmt.setString(6, cita.getObservaciones());
            stmt.setInt(7, cita.getIdCita());

            return stmt.executeUpdate() > 0;
        }
    }

    /**
     * Elimina una cita por su identificador.
     */
    public boolean eliminarCita(int idCita) throws SQLException {
        String sql = "DELETE FROM citas WHERE id_cita = ?";

        try (Connection conn = ConexionBD.obtenerConexion();
             PreparedStatement stmt = conn.prepareStatement(sql)) {

            stmt.setInt(1, idCita);

            return stmt.executeUpdate() > 0;
        }
    }

    /**
     * Convierte la hora recibida desde React al formato SQL TIME.
     */
    private Time convertirHora(String hora) {
        if (hora != null && hora.matches("\\d{2}:\\d{2}")) {
            hora = hora + ":00";
        }

        return Time.valueOf(hora);
    }
}
