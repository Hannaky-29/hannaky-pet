
import { useState } from "react";

const nombresDias = ["Lun", "Mar", "Mié", "Jue", "Vie", "Sáb", "Dom"];

function Calendario({ onDateSelect }) {
    const [fechaActual, setFechaActual] = useState(new Date());
    const [fechaSeleccionada, setFechaSeleccionada] = useState(new Date());

    const primerDia = new Date(
        fechaActual.getFullYear(),
        fechaActual.getMonth(),
        1
    );

    const diasDelMes = new Date(
        fechaActual.getFullYear(),
        fechaActual.getMonth() + 1,
        0
    ).getDate();

    // Ajustamos la semana para que comience el lunes.
    const espaciosIniciales = (primerDia.getDay() + 6) % 7;

    const dias = [
        ...Array(espaciosIniciales).fill(null),
        ...Array.from({ length: diasDelMes }, (_, i) => i + 1),
    ];

    const cambiarMes = (cantidad) => {
        setFechaActual(
            new Date(
                fechaActual.getFullYear(),
                fechaActual.getMonth() + cantidad,
                1
            )
        );
    };

    const seleccionarDia = (dia) => {
        const nuevaFecha = new Date(
            fechaActual.getFullYear(),
            fechaActual.getMonth(),
            dia
        );

        setFechaSeleccionada(nuevaFecha);

        if (onDateSelect) {
            onDateSelect(nuevaFecha);
        }
    };

    const esSeleccionado = (dia) =>
        dia !== null &&
        fechaSeleccionada.getDate() === dia &&
        fechaSeleccionada.getMonth() === fechaActual.getMonth() &&
        fechaSeleccionada.getFullYear() === fechaActual.getFullYear();

    const mesAnio = fechaActual.toLocaleDateString("es-CO", {
        month: "long",
        year: "numeric",
    });

    const fechaTexto = fechaSeleccionada.toLocaleDateString("es-CO", {
        day: "numeric",
        month: "long",
        year: "numeric",
    });

    return (
        <section className="calendar">
            <div className="calendar__header">
                <div>
                    <h2>Calendario</h2>
                    <p>Selecciona una fecha para consultar las citas.</p>
                </div>

                <div className="calendar__navigation">
                    <button
                        type="button"
                        onClick={() => cambiarMes(-1)}
                        aria-label="Mes anterior"
                    >
                        ‹
                    </button>

                    <button
                        type="button"
                        onClick={() => cambiarMes(1)}
                        aria-label="Mes siguiente"
                    >
                        ›
                    </button>
                </div>
            </div>

            <h3 className="calendar__month">{mesAnio}</h3>

            <div className="calendar__grid">
                {nombresDias.map((dia) => (
                    <span className="calendar__weekday" key={dia}>
                        {dia}
                    </span>
                ))}

                {dias.map((dia, indice) => (
                    <div className="calendar__day-container" key={indice}>
                        {dia !== null && (
                            <button
                                type="button"
                                className={`calendar__day ${
                                    esSeleccionado(dia)
                                        ? "calendar__day--selected"
                                        : ""
                                }`}
                                onClick={() => seleccionarDia(dia)}
                                aria-pressed={esSeleccionado(dia)}
                            >
                                {dia}
                            </button>
                        )}
                    </div>
                ))}
            </div>

            <div className="calendar__selected">
                <span>Fecha seleccionada</span>
                <strong>{fechaTexto}</strong>
            </div>
        </section>
    );
}

export default Calendario;
