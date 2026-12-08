const API_URL = "../api";

/**
 * Realiza las solicitudes HTTP al backend de HannakyPet.
 */
async function solicitar(url, opciones = {}) {
    const respuesta = await fetch(url, {
        headers: {
            "Content-Type": "application/json",
            ...opciones.headers,
        },
        ...opciones,
    });

    if (!respuesta.ok) {
        const mensaje = await respuesta.text();

        throw new Error(
            mensaje || `Error en la solicitud: ${respuesta.status}`
        );
    }

    // Las respuestas HTTP 204 no contienen información.
    if (respuesta.status === 204) {
        return null;
    }

    return respuesta.json();
}

/**
 * Obtiene todas las citas registradas.
 */
export function obtenerCitas() {
    return solicitar(`${API_URL}/citas`);
}

/**
 * Obtiene las mascotas registradas.
 */
export function obtenerMascotas() {
    return solicitar(`${API_URL}/mascotas`);
}

/**
 * Registra una nueva cita.
 */
export function crearCita(cita) {
    return solicitar(`${API_URL}/citas`, {
        method: "POST",
        body: JSON.stringify(cita),
    });
}

/**
 * Actualiza una cita existente.
 */
export function actualizarCita(id, cita) {
    return solicitar(`${API_URL}/citas/${id}`, {
        method: "PUT",
        body: JSON.stringify(cita),
    });
}

/**
 * Elimina una cita por su identificador.
 */
export function eliminarCita(id) {
    return solicitar(`${API_URL}/citas/${id}`, {
        method: "DELETE",
    });
}