
package com.hannakypet.seguridad;

import java.io.IOException;
import java.sql.SQLException;

import com.hannakypet.autenticacion.AuthDAO;
import com.hannakypet.autenticacion.AuthService;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

@WebServlet("/registro")
public class RegistroServlet extends HttpServlet {

    private final AuthDAO authDAO = new AuthDAO();

    // Muestra el formulario de registro.
    @Override
    protected void doGet(
            HttpServletRequest request,
            HttpServletResponse response
    ) throws ServletException, IOException {

        request.getRequestDispatcher(
                "/WEB-INF/vistas/autenticacion/registro.jsp"
        ).forward(request, response);
    }

    // Registra un usuario utilizando el servicio de autenticación existente.
    @Override
    protected void doPost(
            HttpServletRequest request,
            HttpServletResponse response
    ) throws ServletException, IOException {

        request.setCharacterEncoding("UTF-8");

        String usuario = request.getParameter("usuario");
        String contrasena = request.getParameter("contrasena");
        String confirmar = request.getParameter("confirmar");

        if (usuario == null || contrasena == null || confirmar == null
                || usuario.isBlank() || contrasena.isBlank()
                || confirmar.isBlank()) {

            mostrarError(request, response,
                    "Todos los campos son obligatorios.");
            return;
        }

        usuario = usuario.trim();

        if (usuario.length() > 80) {
            mostrarError(request, response,
                    "El usuario no puede superar 80 caracteres.");
            return;
        }

        if (contrasena.length() < 8) {
            mostrarError(request, response,
                    "La contraseña debe tener al menos 8 caracteres.");
            return;
        }

        if (!contrasena.equals(confirmar)) {
            mostrarError(request, response,
                    "Las contraseñas no coinciden.");
            return;
        }

        try {
            if (authDAO.buscarPorUsuario(usuario).isPresent()) {
                mostrarError(request, response,
                        "Este usuario ya se encuentra registrado.");
                return;
            }

            AuthService.Credencial credencial =
                    AuthService.generarHash(contrasena);

            boolean registrado =
                    authDAO.registrar(usuario, credencial);

            if (registrado) {
                response.sendRedirect(
                        request.getContextPath()
                        + "/acceso?registro=exitoso"
                );
            } else {
                mostrarError(request, response,
                        "No fue posible registrar el usuario.");
            }

        } catch (SQLException e) {
            getServletContext().log(
                    "Error al registrar usuario.", e
            );

            mostrarError(request, response,
                    "Ocurrió un error al registrar la cuenta.");
        }
    }

    // Regresa al formulario mostrando el mensaje de error.
    private void mostrarError(
            HttpServletRequest request,
            HttpServletResponse response,
            String mensaje
    ) throws ServletException, IOException {

        request.setAttribute("error", mensaje);

        request.getRequestDispatcher(
                "/WEB-INF/vistas/autenticacion/registro.jsp"
        ).forward(request, response);
    }
}
