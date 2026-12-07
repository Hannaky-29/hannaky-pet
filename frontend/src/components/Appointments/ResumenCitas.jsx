
function ResumenCitas({ citas = [] }) {
    const totalCitas = citas.length;

    const citasProgramadas = citas.filter(
        (cita) => cita.estado === "Programada"
    ).length;

    const citasAtendidas = citas.filter(
        (cita) => cita.estado === "Atendida"
    ).length;

    const indicadores = [
        {
            titulo: "Total de citas",
            cantidad: totalCitas,
            descripcion: "Citas registradas",
            icono: "▦",
            estilo: "total",
        },
        {
            titulo: "Programadas",
            cantidad: citasProgramadas,
            descripcion: "Pendientes de atención",
            icono: "◷",
            estilo: "programadas",
        },
        {
            titulo: "Atendidas",
            cantidad: citasAtendidas,
            descripcion: "Consultas realizadas",
            icono: "✓",
            estilo: "atendidas",
        },
    ];

    return (
        <section className="appointment-summary">
            {indicadores.map((indicador) => (
                <article
                    className={`summary-card summary-card--${indicador.estilo}`}
                    key={indicador.estilo}
                >
                    <div className="summary-card__information">
                        <p>{indicador.titulo}</p>
                        <strong>{indicador.cantidad}</strong>
                        <span>{indicador.descripcion}</span>
                    </div>

                    <div
                        className="summary-card__icon"
                        aria-hidden="true"
                    >
                        {indicador.icono}
                    </div>
                </article>
            ))}
        </section>
    );
}

export default ResumenCitas;
