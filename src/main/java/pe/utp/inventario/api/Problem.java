package pe.utp.inventario.api;

/** Formato inspirado en RFC 7807; sin trazas ni datos sensibles. */
public class Problem {
    private String type = "about:blank";
    private String title;
    private int status;
    private String detail;
    public Problem() {}
    public Problem(int status, String detail) {
        this.status=status;this.detail=detail;
        switch(status){case 400:title="Solicitud inválida";break;case 401:title="No autenticado";break;
            case 403:title="Acceso denegado";break;case 404:title="No encontrado";break;
            case 409:title="Conflicto";break;default:title="Error del servidor";}
    }
    public String getType(){return type;}
    public String getTitle(){return title;}
    public int getStatus(){return status;}
    public String getDetail(){return detail;}
}
