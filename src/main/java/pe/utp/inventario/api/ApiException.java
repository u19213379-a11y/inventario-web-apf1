package pe.utp.inventario.api;

/** Errores controlados traducidos a estado HTTP y respuesta tipo problem+json. */
public class ApiException extends RuntimeException {
    private final int status;
    public ApiException(int status, String mensaje) { super(mensaje); this.status=status; }
    public int getStatus() { return status; }
}
