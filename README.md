# HannakyPet - Sistema de Gestión Veterinaria

HannakyPet es una aplicación web para la gestión de información veterinaria, desarrollada como proyecto formativo del programa **Análisis y Desarrollo de Software del Servicio Nacional de Aprendizaje (SENA)**.

El sistema permite administrar mascotas, llevar el control de sus vacunas, gestionar citas veterinarias y controlar el acceso de los usuarios mediante un sistema de autenticación.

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
- JDBC para conexión con la base de datos.

### Frontend
- React.
- JavaScript.
- Vite.
- HTML5.
- CSS3.

### Base de datos
- MariaDB / MySQL.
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

### 2.4. Autenticación y seguridad

Módulo encargado de gestionar el acceso de los usuarios a la aplicación.

Funcionalidades:
- Inicio de sesión.
- Registro de nuevos usuarios.
- Validación de credenciales.
- Protección de rutas mediante filtros de autenticación.
- Administración de sesiones de usuario.
- Cierre de sesión.
- Validación de contraseñas mediante PBKDF2WithHmacSHA256.
- Generación de salt aleatorio para el almacenamiento seguro de contraseñas.

Componentes principales:
- `AuthDAO`: gestiona las operaciones de autenticación y registro en la base de datos.
- `AuthService`: implementa los mecanismos de generación y verificación de contraseñas.
- `AuthServlet`: proporciona los servicios web de registro e inicio de sesión mediante JSON.
- `LoginServlet`: procesa el inicio de sesión de la aplicación web.
- `RegistroServlet`: procesa el registro de usuarios desde el formulario.
- `AutenticacionFilter`: controla el acceso a las rutas protegidas.
- `LogoutServlet`: gestiona el cierre de sesión.

Vistas:
- `login.jsp`: formulario de inicio de sesión.
- `registro.jsp`: formulario de registro de usuarios.

---

## 3. Servicios web de autenticación

El sistema incorpora servicios web para el registro y la autenticación de usuarios, utilizando solicitudes HTTP POST y respuestas en formato JSON.

| Método | Endpoint | Función |
|---|---|---|
| POST | `/auth/register` | Registrar un usuario mediante la API |
| POST | `/auth/login` | Validar las credenciales mediante la API |

Los servicios permiten:
- Recibir el usuario y la contraseña.
- Validar los datos suministrados.
- Consultar las credenciales almacenadas.
- Verificar la contraseña mediante el mecanismo criptográfico implementado.
- Retornar respuestas HTTP según el resultado de la operación.

### Seguridad de las contraseñas

Las contraseñas no se almacenan directamente en texto plano.

El sistema utiliza:
- PBKDF2WithHmacSHA256.
- Salt aleatorio.
- 210.000 iteraciones.
- Hash de 256 bits.

Las credenciales se almacenan en la tabla `hannaky_pet_usuarios`.

---

## 4. Arquitectura del proyecto

El sistema utiliza una arquitectura MVC (Modelo - Vista - Controlador) en el backend y una aplicación React para la interfaz de agenda.

Sus principales componentes son:

- **Modelo:** representa las entidades y la información del sistema.
- **Vista:** utiliza JSP para los módulos de mascotas, vacunas y autenticación, y React para la agenda veterinaria.
- **Controlador:** utiliza Jakarta Servlets para procesar las solicitudes.
- **DAO (Data Access Object):** centraliza las operaciones de acceso a la base de datos.
- **API:** permite la comunicación entre el frontend y el backend mediante datos JSON.
- **Seguridad:** utiliza filtros y sesiones para controlar el acceso a las funcionalidades protegidas.

---

## 5. Estructura del proyecto

```text
hannaky-pet/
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
│       │       ├── autenticacion/
│       │       │   ├── AuthDAO.java
│       │       │   ├── AuthService.java
│       │       │   └── AuthServlet.java
│       │       │
│       │       ├── seguridad/
│       │       │   ├── AutenticacionFilter.java
│       │       │   ├── LoginServlet.java
│       │       │   ├── RegistroServlet.java
│       │       │   └── LogoutServlet.java
│       │       │
│       │       ├── dao/
│       │       ├── model/
│       │       └── servlet/
│       │
│       └── webapp/
│           ├── WEB-INF/
│           │   ├── vistas/
│           │   │   └── autenticacion/
│           │   │       ├── login.jsp
│           │   │       └── registro.jsp
│           │   │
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

## 6. Requisitos previos

Para ejecutar el proyecto se necesitan las siguientes herramientas:

- Java JDK 17.
- Apache Maven.
- MariaDB o MySQL.
- Apache Tomcat 10.1.
- Node.js y npm para modificar y compilar el frontend.

---

## 7. Configuración de la base de datos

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
- `hannaky_pet_usuarios`: almacena los usuarios y las credenciales protegidas para la autenticación.

La tabla de usuarios contiene los siguientes campos:

| Campo | Descripción |
|---|---|
| `id_usuario` | Identificador del usuario |
| `usuario` | Nombre de usuario |
| `hash_contrasena` | Hash de la contraseña |
| `salt` | Valor aleatorio utilizado en la protección de la contraseña |
| `iteraciones` | Número de iteraciones del algoritmo |
| `fecha_creacion` | Fecha de creación del registro |

La conexión a la base de datos se configura mediante las variables de entorno:

- `DB_URL`
- `DB_USER`
- `DB_PASSWORD`

La URL de conexión predeterminada es:

`jdbc:mariadb://localhost:3306/hannaky_pet_db`

---

## 8. Compilación y despliegue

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

## 9. Acceso a la aplicación

Con Apache Tomcat ejecutándose localmente en el puerto 8080, las rutas de acceso son:

| Módulo | Dirección |
|---|---|
| Aplicación principal | `http://localhost:8080/hannaky-pet/` |
| Inicio de sesión | `http://localhost:8080/hannaky-pet/acceso` |
| Registro de usuarios | `http://localhost:8080/hannaky-pet/registro` |
| Gestión de mascotas | `http://localhost:8080/hannaky-pet/mascotas` |
| Gestión de vacunas | `http://localhost:8080/hannaky-pet/vacunas` |
| Agenda veterinaria | `http://localhost:8080/hannaky-pet/agenda/` |

Ruta base de la API de citas:

`http://localhost:8080/hannaky-pet/api/`

Servicios de autenticación:

- `http://localhost:8080/hannaky-pet/auth/register`
- `http://localhost:8080/hannaky-pet/auth/login`

El cierre de sesión se realiza mediante una solicitud POST a `/logout`.

---

## 10. Estado del desarrollo

| Componente | Estado |
|---|---|
| Gestión de mascotas | Implementado |
| Gestión de vacunas | Implementado |
| Interfaz de agenda con React | Implementada |
| Componentes de calendario | Implementados |
| Servicio frontend de citas | Implementado |
| DAO de citas | Implementado |
| Servlet de API de citas | Implementado |
| Registro de usuarios | Implementado |
| Inicio de sesión | Implementado |
| Servicios web de autenticación | Implementados |
| Protección de rutas | Implementada |
| Administración de sesiones | Implementada |
| Cierre de sesión | Implementado |
| Integración y validación funcional de agenda | En desarrollo |

---

## 11. Versionamiento

El proyecto utiliza Git como sistema de control de versiones y GitHub como plataforma de alojamiento del repositorio.

Repositorio oficial:

https://github.com/Hannaky-29/hannaky-pet

---

## 12. Información del proyecto

**Nombre:** HannakyPet  
**Tipo de proyecto:** Aplicación web de gestión veterinaria  
**Programa de formación:** Análisis y Desarrollo de Software  
**Institución:** Servicio Nacional de Aprendizaje (SENA)  
**Ficha:** 3336213

---

## 13. Licencia

Proyecto desarrollado con fines académicos y formativos en el marco del programa de Análisis y Desarrollo de Software del SENA.