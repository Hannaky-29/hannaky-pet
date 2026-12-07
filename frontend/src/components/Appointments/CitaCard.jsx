
function CitaCard({ cita }) {
    const hora = String(cita.hora_cita || "").slice(0, 5);

    const nombreMascota =
        cita.nombre_mascota ||
        cita.mascota?.nombre_mascota ||
        "Mascota";

    return (
        <article className="appointment-item">
            <div className="appointment-item__time">
                {hora}
            </div>

            <div className="appointment-item__information">
                <h3>{nombreMascota}</h3>
                <p>{cita.motivo}</p>
            </div>

            <span
                className={`appointment-item__status appointment-item__status--${cita.estado?.toLowerCase()}`}
            >
                {cita.estado}
            </span>
        </article>
    );
}

export default CitaCard;
