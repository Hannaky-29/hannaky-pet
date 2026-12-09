package com.hannakypet.seguridad;

import java.io.IOException;

import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.http.HttpSession;

@WebServlet("/logout")
public class LogoutServlet extends HttpServlet {

    @Override
    protected void doPost(
            HttpServletRequest request,
            HttpServletResponse response
    ) throws IOException {

        // Recupera la sesión actual sin crear una nueva.
        HttpSession sesion = request.getSession(false);

        // Invalida la sesión para cerrar el acceso al sistema.
        if (sesion != null) {
            sesion.invalidate();
        }

        // Redirige al usuario a la pantalla de inicio de sesión.
        response.sendRedirect(
                request.getContextPath() + "/acceso"
        );
    }
}
