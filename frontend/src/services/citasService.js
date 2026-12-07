
const API_URL = "/api";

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

    if (respuesta.status === 204) {
        return null;
    }

    return respuesta.json();
}

// Consultar todas las citas.
export function obtenerCitas() {
    return solicitar(`${API_URL}/citas`);
}

// Consultar las mascotas registradas.
export function obtenerMascotas() {
    return solicitar(`${API_URL}/mascotas`);
}

// Registrar una nueva cita.
export function crearCita(cita) {
    return solicitar(`${API_URL}/citas`, {
        method: "POST",
        body: JSON.stringify(cita),
    });
}

// Actualizar una cita existente.
export function actualizarCita(id, cita) {
    return solicitar(`${API_URL}/citas/${id}`, {
        method: "PUT",
        body: JSON.stringify(cita),
    });
}

// Eliminar una cita.
export function eliminarCita(id) {
    return solicitar(`${API_URL}/citas/${id}`, {
        method: "DELETE",
    });
}
