
import { useState } from "react";

function CitaForm({ mascotas = [], onSubmit, onCancel }) {
    const [formulario, setFormulario] = useState({
        id_mascota: "",
        fecha_cita: "",
        hora_cita: "",
        motivo: "",
        estado: "Programada",
        observaciones: "",
    });

    const manejarCambio = (evento) => {
        const { name, value } = evento.target;

        setFormulario((anterior) => ({
            ...anterior,
            [name]: value,
        }));
    };

    const manejarEnvio = (evento) => {
        evento.preventDefault();

        if (!formulario.id_mascota) {
            return;
        }

        onSubmit?.({
            ...formulario,
            id_mascota: Number(formulario.id_mascota),
        });
    };

    return (
        <form className="appointment-form" onSubmit={manejarEnvio}>
            <div className="appointment-form__header">
                <h2>Nueva cita</h2>
                <p>Completa la información de la consulta veterinaria.</p>
            </div>

            <div className="appointment-form__field">
                <label htmlFor="id_mascota">Mascota</label>

                <select
                    id="id_mascota"
                    name="id_mascota"
                    value={formulario.id_mascota}
                    onChange={manejarCambio}
                    required
                >
                    <option value="">Selecciona una mascota</option>

                    {mascotas.map((mascota) => (
                        <option
                            key={mascota.id_mascota}
                            value={mascota.id_mascota}
                        >
                            {mascota.nombre_mascota}
                        </option>
                    ))}
                </select>
            </div>

            <div className="appointment-form__row">
                <div className="appointment-form__field">
                    <label htmlFor="fecha_cita">Fecha</label>

                    <input
                        type="date"
                        id="fecha_cita"
                        name="fecha_cita"
                        value={formulario.fecha_cita}
                        onChange={manejarCambio}
                        required
                    />
                </div>

                <div className="appointment-form__field">
                    <label htmlFor="hora_cita">Hora</label>

                    <input
                        type="time"
                        id="hora_cita"
                        name="hora_cita"
                        value={formulario.hora_cita}
                        onChange={manejarCambio}
                        required
                    />
                </div>
            </div>

            <div className="appointment-form__field">
                <label htmlFor="motivo">Motivo de la consulta</label>

                <input
                    type="text"
                    id="motivo"
                    name="motivo"
                    value={formulario.motivo}
                    onChange={manejarCambio}
                    placeholder="Ej. Control general"
                    maxLength={150}
                    required
                />
            </div>

            <div className="appointment-form__field">
                <label htmlFor="estado">Estado</label>

                <select
                    id="estado"
                    name="estado"
                    value={formulario.estado}
                    onChange={manejarCambio}
                >
                    <option value="Programada">Programada</option>
                    <option value="Atendida">Atendida</option>
                    <option value="Cancelada">Cancelada</option>
                </select>
            </div>

            <div className="appointment-form__field">
                <label htmlFor="observaciones">Observaciones</label>

                <textarea
                    id="observaciones"
                    name="observaciones"
                    value={formulario.observaciones}
                    onChange={manejarCambio}
                    placeholder="Información adicional de la consulta"
                    rows={3}
                />
            </div>

            <div className="appointment-form__actions">
                <button type="button" onClick={onCancel}>
                    Cancelar
                </button>

                <button type="submit">
                    Guardar cita
                </button>
            </div>
        </form>
    );
}

export default CitaForm;
