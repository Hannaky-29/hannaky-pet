<%@ page contentType="text/html; charset=UTF-8" pageEncoding="UTF-8" %>
<!-- Menú lateral unificado para todos los módulos -->
<aside class="sidebar">
    <a class="brand" href="${pageContext.request.contextPath}/">
        <span class="logo">H</span>
        <span>
            <b>Hannaky Pet</b>
            <small>Salud y bienestar animal</small>
        </span>
    </a>

    <p class="side-label">MÓDULOS DEL SISTEMA</p>

    <!-- Gestión de mascotas -->
    <a class="nav ${pageContext.request.requestURI.contains('mascotas') ? 'active' : ''}"
       href="${pageContext.request.contextPath}/mascotas">
        Gestión de mascotas
    </a>

    <!-- Calendario de vacunas -->
    <a class="nav ${pageContext.request.requestURI.contains('vacunas') ? 'active' : ''}"
       href="${pageContext.request.contextPath}/vacunas">
        Calendario de vacunas
    </a>

    <!-- Agenda de citas -->
    <a class="nav ${pageContext.request.requestURI.contains('/agenda') ? 'active' : ''}"
       href="${pageContext.request.contextPath}/agenda/">
        Agenda de citas
    </a>

    <!-- Cierre de sesión -->
    <form action="${pageContext.request.contextPath}/logout"
          method="post"
          class="logout-form">
        <button type="submit" class="logout-button">
            Cerrar sesión
        </button>
    </form>

    <div class="side-bottom">
        <strong>Cuidado responsable</strong>
        <p>Administra las mascotas, sus vacunas y las citas veterinarias.</p>
    </div>
</aside>
