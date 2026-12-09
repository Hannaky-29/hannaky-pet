
package com.hannakypet.seguridad;

import java.io.IOException;
import java.sql.SQLException;
import java.util.Optional;

import com.hannakypet.autenticacion.AuthDAO;
import com.hannakypet.autenticacion.AuthService;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.http.HttpSession;

@WebServlet("/acceso")
public class LoginServlet extends HttpServlet {

    private final AuthDAO authDAO = new AuthDAO();

    // Muestra la pantalla de inicio de sesión.
    @Override
    protected void doGet(
            HttpServletRequest request,
            HttpServletResponse response
    ) throws ServletException, IOException {

        HttpSession sesion = request.getSession(false);

        if (sesion != null
                && Boolean.TRUE.equals(sesion.getAttribute("usuarioAutenticado"))) {
            response.sendRedirect(request.getContextPath() + "/");
            return;
        }

        request.getRequestDispatcher(
                "/WEB-INF/vistas/autenticacion/login.jsp"
        ).forward(request, response);
    }

    // Valida las credenciales e inicia la sesión.
    @Override
    protected void doPost(
            HttpServletRequest request,
            HttpServletResponse response
    ) throws ServletException, IOException {

        request.setCharacterEncoding("UTF-8");

        String usuario = request.getParameter("usuario");
        String contrasena = request.getParameter("contrasena");

        if (usuario == null || contrasena == null
                || usuario.isBlank() || contrasena.isBlank()) {

            mostrarError(request, response,
                    "Ingresa tu usuario y contraseña.");
            return;
        }

        try {
            Optional<AuthDAO.Usuario> resultado =
                    authDAO.buscarPorUsuario(usuario.trim());

            if (resultado.isEmpty()) {
                mostrarError(request, response,
                        "Usuario o contraseña incorrectos.");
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
                mostrarError(request, response,
                        "Usuario o contraseña incorrectos.");
                return;
            }

            HttpSession sesion = request.getSession(true);
            request.changeSessionId();

            sesion.setAttribute("usuarioAutenticado", true);
            sesion.setAttribute("usuario", registrado.usuario());

            response.sendRedirect(request.getContextPath() + "/");

        } catch (SQLException e) {
            getServletContext().log(
                    "Error al iniciar sesión.", e
            );

            mostrarError(request, response,
                    "No fue posible iniciar sesión. Inténtalo nuevamente.");
        }
    }

    // Regresa a la pantalla mostrando el mensaje correspondiente.
    private void mostrarError(
            HttpServletRequest request,
            HttpServletResponse response,
            String mensaje
    ) throws ServletException, IOException {

        request.setAttribute("error", mensaje);

        request.getRequestDispatcher(
                "/WEB-INF/vistas/autenticacion/login.jsp"
        ).forward(request, response);
    }
}
