# HannakyPet - Sistema de Gestión Veterinaria

HannakyPet es una aplicación web para la gestión de información veterinaria, desarrollada como proyecto formativo del programa **Análisis y Desarrollo de Software del Servicio Nacional de Aprendizaje (SENA)**.

El sistema permite administrar mascotas, llevar el control de sus vacunas y gestionar citas veterinarias mediante una interfaz web.

---

## 1. Tecnologías utilizadas

### Backend
- Java 17 (LTS).
- Jakarta EE.
- Jakarta Servlets 6.0.
- JavaServer Pages (JSP).
- Apache Maven.
- Arquitectura MVC.
- Jackson para procesamiento de datos JSON.

### Frontend
- React.
- JavaScript.
- Vite.
- HTML5.
- CSS3.

### Base de datos
- MariaDB / MySQL.
- JDBC.
- MariaDB Java Client.

### Servidor de aplicaciones
- Apache Tomcat 10.1 o compatible con Jakarta Servlet 6.0.

---

## 2. Módulos del sistema

### 2.1. Gestión de mascotas

Permite administrar los pacientes veterinarios registrados en el sistema.

Funcionalidades:
- Registro de mascotas.
- Consulta de mascotas registradas.
- Edición de información.
- Eliminación de registros.
- Administración de datos como nombre, especie, raza y edad.

Tecnologías: Java, Servlets, JSP y MariaDB.

### 2.2. Gestión de vacunas

Permite llevar el control de las vacunas aplicadas a cada mascota.

Funcionalidades:
- Registro de vacunas.
- Asociación de vacunas con mascotas.
- Registro de fechas de aplicación.
- Programación de próximas dosis.
- Consulta de información de vacunación.

Tecnologías: Java, Servlets, JSP y MariaDB.

### 2.3. Agenda veterinaria

Módulo desarrollado con React y Vite, integrado con el backend Java mediante una API.

Componentes de la interfaz:
- Calendario de citas.
- Resumen de citas.
- Consulta de citas del día.
- Visualización de citas mediante tarjetas.
- Formulario para la gestión de citas.
- Mensajes de alerta y notificación.

Componentes del backend:
- `CitaDAO`: encargado de las operaciones de acceso a datos de las citas.
- `CitasApiServlet`: servlet encargado de atender las solicitudes de la API.

Rutas de acceso:

- Agenda: `/hannaky-pet/agenda/`
- API: `/hannaky-pet/api/`

---

## 3. Arquitectura del proyecto

El sistema utiliza una arquitectura MVC (Modelo - Vista - Controlador) en el backend y una aplicación React para la interfaz de agenda.

Sus principales componentes son:

- **Modelo:** representa las entidades y la información del sistema.
- **Vista:** utiliza JSP para los módulos de mascotas y vacunas, y React para la agenda veterinaria.
- **Controlador:** utiliza Jakarta Servlets para procesar las solicitudes.
- **DAO (Data Access Object):** centraliza las operaciones de acceso a la base de datos.
- **API:** permite la comunicación entre el frontend y el backend mediante datos JSON.

---

## 4. Estructura del proyecto

```text
hannaky-pet-base/
│
├── frontend/
│   └── src/
│       ├── components/
│       │   ├── Appointments/
│       │   ├── Calendar/
│       │   ├── Common/
│       │   ├── Forms/
│       │   └── Header/
│       │
│       ├── services/
│       │   └── citasService.js
│       │
│       ├── App.jsx
│       ├── App.css
│       ├── index.css
│       └── main.jsx
│
├── src/
│   └── main/
│       ├── java/
│       │   └── com/hannakypet/
│       │       ├── dao/
│       │       ├── model/
│       │       └── servlet/
│       │
│       └── webapp/
│           ├── WEB-INF/
│           │   ├── vistas/
│           │   └── web.xml
│           │
│           ├── agenda/
│           │   ├── assets/
│           │   └── index.html
│           │
│           ├── assets/
│           └── index.jsp
│
├── pom.xml
└── README.md
```

---

## 5. Requisitos previos

Para ejecutar el proyecto se necesitan las siguientes herramientas:

- Java JDK 17.
- Apache Maven.
- MariaDB o MySQL.
- Apache Tomcat 10.1.
- Node.js y npm para modificar y compilar el frontend.

---

## 6. Configuración de la base de datos

La base de datos utilizada por el proyecto se denomina:

`hannaky_pet_db`

Para crearla en MariaDB o MySQL, ejecutar:

```sql
CREATE DATABASE IF NOT EXISTS hannaky_pet_db
CHARACTER SET utf8mb4
COLLATE utf8mb4_unicode_ci;

USE hannaky_pet_db;
```

Tablas principales del sistema:

- `mascotas`: almacena la información de los pacientes veterinarios.
- `vacunas`: almacena los registros de vacunación asociados a las mascotas.

La estructura de las tablas debe corresponder a las consultas y operaciones definidas en los DAO del proyecto.

La conexión a la base de datos debe configurarse de acuerdo con los parámetros establecidos en la configuración del backend.

---

## 7. Compilación y despliegue

Desde el directorio raíz del proyecto, ejecutar:

```bash
mvn clean package
```

Maven compilará el proyecto y generará el archivo WAR.

Ubicación del archivo generado:

```text
target/hannaky-pet.war
```

Para desplegar la aplicación:

1. Verificar que MariaDB esté ejecutándose.
2. Verificar la configuración de conexión a la base de datos.
3. Compilar el proyecto mediante Maven.
4. Copiar el archivo WAR al directorio `webapps` de Apache Tomcat.
5. Iniciar el servidor Tomcat.
6. Acceder a la aplicación desde el navegador.

---

## 8. Acceso a la aplicación

Con Apache Tomcat ejecutándose localmente en el puerto 8080, las rutas de acceso son:

| Módulo | Dirección |
|---|---|
| Aplicación principal | `http://localhost:8080/hannaky-pet/` |
| Gestión de mascotas | `http://localhost:8080/hannaky-pet/mascotas` |
| Gestión de vacunas | `http://localhost:8080/hannaky-pet/vacunas` |
| Agenda veterinaria | `http://localhost:8080/hannaky-pet/agenda/` |

Ruta base de la API:

`http://localhost:8080/hannaky-pet/api/`

---

## 9. Estado del desarrollo

| Componente | Estado |
|---|---|
| Gestión de mascotas | Implementado |
| Gestión de vacunas | Implementado |
| Interfaz de agenda con React | Implementada |
| Componentes de calendario | Implementados |
| Servicio frontend de citas | Implementado |
| DAO de citas | Implementado |
| Servlet de API de citas | Implementado |
| Integración y validación funcional de agenda | En desarrollo |

---

## 10. Información del proyecto

**Nombre:** HannakyPet
**Tipo de proyecto:** Aplicación web de gestión veterinaria
**Programa de formación:** Análisis y Desarrollo de Software
**Institución:** Servicio Nacional de Aprendizaje (SENA)

---

## 11. Licencia

Proyecto desarrollado con fines académicos y formativos.