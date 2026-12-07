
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
        <main className="agenda-container">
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
        </main>
    );
}

export default App;
