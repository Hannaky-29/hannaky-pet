
<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<!DOCTYPE html>
<html lang="es">
<head>
    <meta charset="UTF-8">
    <meta name="viewport" content="width=device-width, initial-scale=1.0">
    <title>Crear cuenta | HannakyPet</title>

    <style>
        * {
            box-sizing: border-box;
        }

        body {
            margin: 0;
            min-height: 100vh;
            display: flex;
            justify-content: center;
            align-items: center;
            padding: 20px;
            font-family: Arial, sans-serif;
            background: #f1f5f9;
        }

        .registro-container {
            width: 100%;
            max-width: 440px;
            padding: 38px;
            background: white;
            border-radius: 16px;
            box-shadow: 0 8px 30px rgba(0, 0, 0, 0.08);
        }

        h1 {
            margin-bottom: 8px;
            color: #2563eb;
            text-align: center;
        }

        .descripcion {
            margin-bottom: 28px;
            color: #64748b;
            text-align: center;
            font-size: 14px;
        }

        .form-group {
            margin-bottom: 20px;
        }

        label {
            display: block;
            margin-bottom: 8px;
            color: #334155;
            font-weight: bold;
        }

        input {
            width: 100%;
            padding: 13px;
            border: 1px solid #cbd5e1;
            border-radius: 8px;
            font-size: 15px;
        }

        input:focus {
            outline: none;
            border-color: #2563eb;
        }

        button {
            width: 100%;
            padding: 14px;
            border: none;
            border-radius: 8px;
            background: #2563eb;
            color: white;
            font-size: 16px;
            font-weight: bold;
            cursor: pointer;
        }

        button:hover {
            background: #1d4ed8;
        }

        .error {
            margin-bottom: 20px;
            padding: 12px;
            border-radius: 8px;
            background: #fee2e2;
            color: #991b1b;
            font-size: 14px;
        }

        .enlace {
            margin-top: 22px;
            text-align: center;
            font-size: 14px;
        }

        .enlace a {
            color: #2563eb;
            text-decoration: none;
        }
    </style>
</head>

<body>

    <main class="registro-container">

        <h1>HannakyPet</h1>
        <p class="descripcion">Crea tu cuenta para comenzar.</p>

        <% if (request.getAttribute("error") != null) { %>
            <div class="error" role="alert">
                <%= request.getAttribute("error") %>
            </div>
        <% } %>

        <form action="${pageContext.request.contextPath}/registro"
              method="POST">

            <div class="form-group">
                <label for="usuario">Nombre de usuario</label>
                <input
                    type="text"
                    id="usuario"
                    name="usuario"
                    maxlength="80"
                    autocomplete="username"
                    required>
            </div>

            <div class="form-group">
                <label for="contrasena">Contraseña</label>
                <input
                    type="password"
                    id="contrasena"
                    name="contrasena"
                    minlength="8"
                    autocomplete="new-password"
                    required>
            </div>

            <div class="form-group">
                <label for="confirmar">Confirmar contraseña</label>
                <input
                    type="password"
                    id="confirmar"
                    name="confirmar"
                    minlength="8"
                    autocomplete="new-password"
                    required>
            </div>

            <button type="submit">Crear cuenta</button>

        </form>

        <div class="enlace">
            ¿Ya tienes una cuenta?
            <a href="${pageContext.request.contextPath}/acceso">
                Iniciar sesión
            </a>
        </div>

    </main>

</body>
</html>
