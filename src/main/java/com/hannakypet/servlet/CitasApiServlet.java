
package com.hannakypet.servlet;

import java.io.IOException;
import java.sql.Date;
import java.sql.SQLException;
import java.sql.Time;
import java.util.List;
import java.util.Map;

import com.fasterxml.jackson.databind.ObjectMapper;
import com.fasterxml.jackson.databind.PropertyNamingStrategies;
import com.hannakypet.dao.CitaDAO;
import com.hannakypet.dao.MascotaDAO;
import com.hannakypet.modelo.Cita;
import com.hannakypet.modelo.Mascota;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

/**
 * API REST para la gestión de citas veterinarias.
 * Permite consultar mascotas y realizar operaciones CRUD sobre citas.
 */
@WebServlet("/api/*")
public class CitasApiServlet extends HttpServlet {

    private static final long serialVersionUID = 1L;

    private final CitaDAO citaDAO = new CitaDAO();
    private final MascotaDAO mascotaDAO = new MascotaDAO();

    private final ObjectMapper mapper = new ObjectMapper()
            .setPropertyNamingStrategy(PropertyNamingStrategies.SNAKE_CASE);

    @Override
    protected void doGet(HttpServletRequest request,
                         HttpServletResponse response)
            throws ServletException, IOException {

        configurarRespuesta(response);

        String ruta = request.getPathInfo();

        try {
            if ("/citas".equals(ruta)) {
                List<Cita> citas = citaDAO.consultarTodasLasCitas();
                responderJson(response, HttpServletResponse.SC_OK, citas);

            } else if ("/mascotas".equals(ruta)) {
                List<Mascota> mascotas =
                        mascotaDAO.consultarTodasLasMascotas();

                responderJson(response, HttpServletResponse.SC_OK, mascotas);

            } else {
                responderError(response, HttpServletResponse.SC_NOT_FOUND,
                        "Recurso no encontrado.");
            }

        } catch (SQLException e) {
            e.printStackTrace();
            responderError(response, HttpServletResponse.SC_INTERNAL_SERVER_ERROR,
                    "No fue posible consultar la información.");
        }
    }

    @Override
    protected void doPost(HttpServletRequest request,
                          HttpServletResponse response)
            throws ServletException, IOException {

        configurarRespuesta(response);

        if (!"/citas".equals(request.getPathInfo())) {
            responderError(response, HttpServletResponse.SC_NOT_FOUND,
                    "Recurso no encontrado.");
            return;
        }

        try {
            Cita cita = mapper.readValue(request.getInputStream(), Cita.class);
            validarCita(cita);

            if (citaDAO.registrarCita(cita)) {
                responderJson(response, HttpServletResponse.SC_CREATED, cita);
            } else {
                responderError(response, HttpServletResponse.SC_BAD_REQUEST,
                        "No fue posible registrar la cita.");
            }

        } catch (IllegalArgumentException e) {
            responderError(response, HttpServletResponse.SC_BAD_REQUEST,
                    e.getMessage());

        } catch (SQLException e) {
            e.printStackTrace();
            responderError(response, HttpServletResponse.SC_INTERNAL_SERVER_ERROR,
                    "Error al guardar la cita en la base de datos.");
        }
    }

    @Override
    protected void doPut(HttpServletRequest request,
                         HttpServletResponse response)
            throws ServletException, IOException {

        configurarRespuesta(response);

        Integer id = obtenerId(request.getPathInfo());

        if (id == null) {
            responderError(response, HttpServletResponse.SC_BAD_REQUEST,
                    "Identificador de cita inválido.");
            return;
        }

        try {
            Cita cita = mapper.readValue(request.getInputStream(), Cita.class);
            validarCita(cita);
            cita.setIdCita(id);

            if (citaDAO.actualizarCita(cita)) {
                responderJson(response, HttpServletResponse.SC_OK, cita);
            } else {
                responderError(response, HttpServletResponse.SC_NOT_FOUND,
                        "No se encontró la cita.");
            }

        } catch (IllegalArgumentException e) {
            responderError(response, HttpServletResponse.SC_BAD_REQUEST,
                    e.getMessage());

        } catch (SQLException e) {
            e.printStackTrace();
            responderError(response, HttpServletResponse.SC_INTERNAL_SERVER_ERROR,
                    "Error al actualizar la cita.");
        }
    }

    @Override
    protected void doDelete(HttpServletRequest request,
                            HttpServletResponse response)
            throws ServletException, IOException {

        configurarRespuesta(response);

        Integer id = obtenerId(request.getPathInfo());

        if (id == null) {
            responderError(response, HttpServletResponse.SC_BAD_REQUEST,
                    "Identificador de cita inválido.");
            return;
        }

        try {
            if (citaDAO.eliminarCita(id)) {
                response.setStatus(HttpServletResponse.SC_NO_CONTENT);
            } else {
                responderError(response, HttpServletResponse.SC_NOT_FOUND,
                        "No se encontró la cita.");
            }

        } catch (SQLException e) {
            e.printStackTrace();
            responderError(response, HttpServletResponse.SC_INTERNAL_SERVER_ERROR,
                    "Error al eliminar la cita.");
        }
    }

    /**
     * Valida los campos obligatorios y los formatos de fecha y hora.
     */
    private void validarCita(Cita cita) {
        if (cita == null) {
            throw new IllegalArgumentException("Los datos de la cita son obligatorios.");
        }

        if (cita.getIdMascota() <= 0) {
            throw new IllegalArgumentException("Debes seleccionar una mascota.");
        }

        if (cita.getFechaCita() == null || cita.getFechaCita().isBlank()) {
            throw new IllegalArgumentException("La fecha es obligatoria.");
        }

        if (cita.getHoraCita() == null || cita.getHoraCita().isBlank()) {
            throw new IllegalArgumentException("La hora es obligatoria.");
        }

        if (cita.getMotivo() == null || cita.getMotivo().isBlank()
                || cita.getMotivo().length() > 150) {
            throw new IllegalArgumentException(
                    "El motivo es obligatorio y no puede superar 150 caracteres.");
        }

        if (!List.of("Programada", "Atendida", "Cancelada")
                .contains(cita.getEstado())) {
            throw new IllegalArgumentException("El estado de la cita no es válido.");
        }

        try {
            Date.valueOf(cita.getFechaCita());
            String hora = cita.getHoraCita();

            if (hora.matches("\\d{2}:\\d{2}")) {
                hora += ":00";
            }

            Time.valueOf(hora);

        } catch (IllegalArgumentException e) {
            throw new IllegalArgumentException(
                    "La fecha o la hora tienen un formato inválido.");
        }
    }

    private Integer obtenerId(String ruta) {
        if (ruta == null || !ruta.matches("/citas/\\d+")) {
            return null;
        }

        try {
            int id = Integer.parseInt(ruta.substring("/citas/".length()));
            return id > 0 ? id : null;
        } catch (NumberFormatException e) {
            return null;
        }
    }

    private void configurarRespuesta(HttpServletResponse response) {
        response.setCharacterEncoding("UTF-8");
        response.setContentType("application/json");
    }

    private void responderJson(HttpServletResponse response,
                               int estado,
                               Object datos) throws IOException {
        response.setStatus(estado);
        mapper.writeValue(response.getOutputStream(), datos);
    }

    private void responderError(HttpServletResponse response,
                                int estado,
                                String mensaje) throws IOException {
        response.setStatus(estado);
        mapper.writeValue(response.getOutputStream(),
                Map.of("error", mensaje));
    }
}
