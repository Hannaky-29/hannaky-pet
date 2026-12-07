
function AgendaHeader({ onNewAppointment }) {
    return (
        <header className="agenda-header">
            <div className="agenda-header__information">
                <p className="agenda-header__eyebrow">
                    HANNKY PET · CONTROL VETERINARIO
                </p>

                <h1>Agenda de citas</h1>

                <p className="agenda-header__description">
                    Organiza las consultas y el seguimiento de tus pacientes.
                </p>
            </div>

            <button
                type="button"
                className="agenda-header__button"
                onClick={onNewAppointment}
            >
                <span aria-hidden="true">＋</span>
                Nueva cita
            </button>
        </header>
    );
}

export default AgendaHeader;
