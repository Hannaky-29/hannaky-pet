import { useCallback, useEffect, useState } from "react";

import AgendaHeader from "./components/Header/AgendaHeader";
import Calendario from "./components/Calendar/Calendario";
import ResumenCitas from "./components/Appointments/ResumenCitas";
import CitasDelDia from "./components/Appointments/CitasDelDia";
import CitaForm from "./components/Forms/CitaForm";
import AlertMessage from "./components/Common/AlertMessage";

import {
    obtenerCitas,
    obtenerMascotas,
    crearCita,
} from "./services/citasService";

import "./App.css";

// Obtiene automáticamente el contexto de la aplicación en Tomcat.
const contextoTomcat = window.location.pathname.replace(/\/agenda\/?$/, "");

function App() {
    const [citas, setCitas] = useState([]);
    const [mascotas, setMascotas] = useState([]);
    const [fechaSeleccionada, setFechaSeleccionada] = useState(new Date());

    const [mostrarFormulario, setMostrarFormulario] = useState(false);
    const [cargando, setCargando] = useState(true);
    const [error, setError] = useState("");
    const [mensaje, setMensaje] = useState("");

    const cargarDatos = useCallback(async () => {
        setCargando(true);
        setError("");

        try {
            const [citasObtenidas, mascotasObtenidas] = await Promise.all([
                obtenerCitas(),
                obtenerMascotas(),
            ]);

            setCitas(citasObtenidas);
            setMascotas(mascotasObtenidas);
        } catch (err) {
            setError(
                "No fue posible cargar la información. Verifica la conexión con la API."
            );
        } finally {
            setCargando(false);
        }
    }, []);

    useEffect(() => {
        cargarDatos();
    }, [cargarDatos]);

    const manejarNuevaCita = async (datosCita) => {
        try {
            setError("");
            await crearCita(datosCita);

            setMostrarFormulario(false);
            setMensaje("La cita se registró correctamente.");

            await cargarDatos();
        } catch (err) {
            setError(err.message || "No fue posible registrar la cita.");
        }
    };

    return (
        <div className="agenda-shell">
            <aside className="agenda-sidebar">
                <a
                    href={`${contextoTomcat}/`}
                    className="agenda-sidebar__brand"
                >
                    <span className="agenda-sidebar__logo">H</span>

                    <span className="agenda-sidebar__brand-text">
                        <strong>Hannaky Pet</strong>
                        <small>Salud y bienestar animal</small>
                    </span>
                </a>

                <span className="agenda-sidebar__label">
                    MÓDULOS DEL SISTEMA
                </span>

                <nav className="agenda-sidebar__navigation">
                    <a href={`${contextoTomcat}/`}>
                        Inicio
                    </a>

                    <a href={`${contextoTomcat}/mascotas`}>
                        Gestión de mascotas
                    </a>

                    <a href={`${contextoTomcat}/vacunas`}>
                        Calendario de vacunas
                    </a>

                    <a
                        href={`${contextoTomcat}/agenda/`}
                        className="agenda-sidebar__link--active"
                        aria-current="page"
                    >
                        Agenda de citas
                    </a>
                </nav>

                <div className="agenda-sidebar__footer">
                    <strong>Cuidado responsable</strong>
                    <p>
                        Administra las mascotas, sus vacunas y las citas
                        veterinarias.
                    </p>
                </div>
            </aside>

            <main className="agenda-main">
                <div className="agenda-container">
                    <AgendaHeader
                        onNewAppointment={() => {
                            setMensaje("");
                            setMostrarFormulario(true);
                        }}
                    />

                    <AlertMessage
                        type="success"
                        message={mensaje}
                        onClose={() => setMensaje("")}
                    />

                    <AlertMessage
                        type="error"
                        message={error}
                        onClose={() => setError("")}
                    />

                    {mostrarFormulario && (
                        <section className="appointment-form-container">
                            <CitaForm
                                mascotas={mascotas}
                                onSubmit={manejarNuevaCita}
                                onCancel={() => setMostrarFormulario(false)}
                            />
                        </section>
                    )}

                    <ResumenCitas citas={citas} />

                    {cargando ? (
                        <p className="agenda-loading">
                            Cargando información de la agenda...
                        </p>
                    ) : (
                        <div className="agenda-content">
                            <Calendario
                                onDateSelect={setFechaSeleccionada}
                            />

                            <CitasDelDia
                                citas={citas}
                                fechaSeleccionada={fechaSeleccionada}
                            />
                        </div>
                    )}
                </div>
            </main>
        </div>
    );
}

export default App;
