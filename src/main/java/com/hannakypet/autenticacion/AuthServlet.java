
package com.hannakypet.autenticacion;

import java.io.IOException;
import java.sql.SQLException;
import java.util.Map;
import java.util.Optional;

import com.fasterxml.jackson.databind.ObjectMapper;

import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

@WebServlet("/auth/*")
public class AuthServlet extends HttpServlet {

    private final ObjectMapper mapper = new ObjectMapper();
    private final AuthDAO authDAO = new AuthDAO();

    @Override
    protected void doPost(
            HttpServletRequest request,
            HttpServletResponse response
    ) throws IOException {

        response.setContentType("application/json");
        response.setCharacterEncoding("UTF-8");

        try {
            Map<String, String> datos =
                    mapper.readValue(
                            request.getInputStream(),
                            mapper.getTypeFactory().constructMapType(
                                    Map.class, String.class, String.class
                            )
                    );

            String ruta = request.getPathInfo();

            if (ruta == null) {
                responder(response, 404, "Ruta no encontrada.");
                return;
            }

            switch (ruta) {
                case "/register" -> registrar(datos, response);
                case "/login" -> iniciarSesion(datos, response);
                default -> responder(response, 404, "Ruta no encontrada.");
            }

        } catch (IOException e) {
            responder(response, 400, "Los datos enviados no son válidos.");
        } catch (SQLException e) {
            getServletContext().log("Error en la autenticación.", e);
            responder(response, 500, "Error interno del servidor.");
        }
    }

    private void registrar(
            Map<String, String> datos,
            HttpServletResponse response
    ) throws SQLException, IOException {

        String usuario = datos.get("usuario");
        String contrasena = datos.get("contrasena");

        if (usuario == null || contrasena == null
                || usuario.isBlank() || contrasena.isBlank()) {
            responder(response, 400, "Usuario y contraseña son obligatorios.");
            return;
        }

        usuario = usuario.trim();

        if (usuario.length() > 80 || contrasena.length() < 8) {
            responder(response, 400,
                    "El usuario no debe superar 80 caracteres y la contraseña debe tener al menos 8.");
            return;
        }

        if (authDAO.buscarPorUsuario(usuario).isPresent()) {
            responder(response, 409, "El usuario ya está registrado.");
            return;
        }

        AuthService.Credencial credencial =
                AuthService.generarHash(contrasena);

        authDAO.registrar(usuario, credencial);

        response.setStatus(201);
        responder(response, 201, "Usuario registrado correctamente.");
    }

    private void iniciarSesion(
            Map<String, String> datos,
            HttpServletResponse response
    ) throws SQLException, IOException {

        String usuario = datos.get("usuario");
        String contrasena = datos.get("contrasena");

        if (usuario == null || contrasena == null
                || usuario.isBlank() || contrasena.isBlank()) {
            responder(response, 400, "Usuario y contraseña son obligatorios.");
            return;
        }

        Optional<AuthDAO.Usuario> resultado =
                authDAO.buscarPorUsuario(usuario.trim());

        if (resultado.isEmpty()) {
            responder(response, 401, "Credenciales incorrectas.");
            return;
        }

        AuthDAO.Usuario registrado = resultado.get();

        boolean valido = AuthService.verificarContrasena(
                contrasena,
                registrado.hash(),
                registrado.salt(),
                registrado.iteraciones()
        );

        if (!valido) {
            responder(response, 401, "Credenciales incorrectas.");
            return;
        }

        response.setStatus(200);
        responder(response, 200, "Autenticación satisfactoria.");
    }

    private void responder(
            HttpServletResponse response,
            int estado,
            String mensaje
    ) throws IOException {

        response.setStatus(estado);
        mapper.writeValue(
                response.getOutputStream(),
                Map.of("mensaje", mensaje)
        );
    }
}
