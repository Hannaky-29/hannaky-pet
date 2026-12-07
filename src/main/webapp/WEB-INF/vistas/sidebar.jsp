<%@ page contentType="text/html; charset=UTF-8" pageEncoding="UTF-8" %>
<!-- Menú lateral unificado para todos los módulos del sistema -->
<aside class="sidebar">
    <a class="brand" href="${pageContext.request.contextPath}/">
        <span class="logo">H</span>
        <span><b>Hannaky Pet</b><small>Salud y bienestar animal</small></span>
    </a>
    
    <p class="side-label">MÓDULOS DEL SISTEMA</p>
    
    <!-- Botón de Mascotas (sin emoji) -->
    <a class="nav ${pageContext.request.requestURI.contains('mascotas') ? 'active' : ''}" 
       href="${pageContext.request.contextPath}/mascotas" 
       style="${pageContext.request.requestURI.contains('mascotas') ? '' : 'background:transparent;margin-bottom:6px;'}">
       Gestión de mascotas
    </a>
    
    <!-- Botón de Vacunas (sin emoji) -->
    <a class="nav ${pageContext.request.requestURI.contains('vacunas') ? 'active' : ''}" 
       href="${pageContext.request.contextPath}/vacunas"
       style="${pageContext.request.requestURI.contains('vacunas') ? '' : 'background:transparent;'}">
       Calendario de vacunas
    </a>
    
    <div class="side-bottom">
        <strong>Cuidado responsable</strong>
        <p>Administra el directorio de pacientes y su calendario de vacunación.</p>
    </div>
</aside>