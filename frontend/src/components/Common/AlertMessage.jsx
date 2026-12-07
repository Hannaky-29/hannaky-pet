
function AlertMessage({ type = "info", message, onClose }) {
    if (!message) {
        return null;
    }

    return (
        <div
            className={`alert-message alert-message--${type}`}
            role={type === "error" ? "alert" : "status"}
        >
            <p>{message}</p>

            {onClose && (
                <button
                    type="button"
                    onClick={onClose}
                    aria-label="Cerrar mensaje"
                >
                    ×
                </button>
            )}
        </div>
    );
}

export default AlertMessage;
