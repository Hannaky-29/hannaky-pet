
package com.hannakypet.seguridad;

import java.io.IOException;

import jakarta.servlet.Filter;
import jakarta.servlet.FilterChain;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebFilter;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.http.HttpSession;

@WebFilter(urlPatterns = "/*")
public class AutenticacionFilter implements Filter {

    @Override
    public void doFilter(
            jakarta.servlet.ServletRequest servletRequest,
            jakarta.servlet.ServletResponse servletResponse,
            FilterChain chain
    ) throws IOException, ServletException {

        HttpServletRequest request =
                (HttpServletRequest) servletRequest;

        HttpServletResponse response =
                (HttpServletResponse) servletResponse;

        String ruta = request.getRequestURI()
                .substring(request.getContextPath().length());

        // Rutas públicas necesarias para autenticación.
        if (esRutaPublica(ruta)) {
            chain.doFilter(request, response);
            return;
        }

        HttpSession sesion = request.getSession(false);

        boolean autenticado = sesion != null
                && Boolean.TRUE.equals(
                        sesion.getAttribute("usuarioAutenticado")
                );

        if (!autenticado) {

            // Las peticiones de la API reciben un 401.
            if (ruta.equals("/api") || ruta.startsWith("/api/")) {
                response.setStatus(
                        HttpServletResponse.SC_UNAUTHORIZED
                );
                response.setContentType("application/json");
                response.setCharacterEncoding("UTF-8");
                response.getWriter().write(
                        "{\"mensaje\":\"Debes iniciar sesión.\"}"
                );
                return;
            }

            // Las demás rutas redirigen al inicio de sesión.
            response.sendRedirect(
                    request.getContextPath() + "/acceso"
            );
            return;
        }

        // Evita conservar páginas protegidas en caché.
        response.setHeader(
                "Cache-Control",
                "no-cache, no-store, must-revalidate"
        );
        response.setHeader("Pragma", "no-cache");
        response.setDateHeader("Expires", 0);

        chain.doFilter(request, response);
    }

    // Identifica los recursos y servicios que no requieren sesión.
    private boolean esRutaPublica(String ruta) {

        return ruta.equals("/acceso")
                || ruta.equals("/registro")
                || ruta.equals("/auth")
                || ruta.startsWith("/auth/")
                || ruta.startsWith("/assets/")
                || ruta.startsWith("/agenda/assets/")
                || ruta.equals("/favicon.ico");
    }
}
