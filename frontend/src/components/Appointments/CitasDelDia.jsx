
import CitaCard from "./CitaCard";

function CitasDelDia({ citas = [], fechaSeleccionada = new Date() }) {
    const fechaLocal = [
        fechaSeleccionada.getFullYear(),
        String(fechaSeleccionada.getMonth() + 1).padStart(2, "0"),
        String(fechaSeleccionada.getDate()).padStart(2, "0"),
    ].join("-");

    const citasDelDia = citas
        .filter((cita) => cita.fecha_cita === fechaLocal)
        .sort((a, b) =>
            a.hora_cita.localeCompare(b.hora_cita)
        );

    const fechaTexto = fechaSeleccionada.toLocaleDateString("es-CO", {
        weekday: "long",
        day: "numeric",
        month: "long",
        year: "numeric",
    });

    return (
        <section className="appointments-day">
            <div className="appointments-day__header">
                <div>
                    <h2>Citas del día</h2>
                    <p>{fechaTexto}</p>
                </div>

                <span className="appointments-day__count">
                    {citasDelDia.length} citas
                </span>
            </div>

            {citasDelDia.length === 0 ? (
                <div className="appointments-day__empty">
                    <span aria-hidden="true">📅</span>
                    <h3>No hay citas programadas</h3>
                    <p>
                        No encontramos citas registradas para esta fecha.
                    </p>
                </div>
            ) : (
                <div className="appointments-day__list">
                    {citasDelDia.map((cita) => (
                        <CitaCard
                            cita={cita}
                            key={cita.id_cita}
                        />
                    ))}
                </div>
            )}
        </section>
    );
}

export default CitasDelDia;
