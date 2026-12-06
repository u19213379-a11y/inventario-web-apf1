package pe.utp.inventario.api;

import javax.ws.rs.WebApplicationException;
import javax.ws.rs.core.MediaType;
import javax.ws.rs.core.Response;
import javax.ws.rs.ext.ExceptionMapper;
import javax.ws.rs.ext.Provider;
import java.sql.SQLException;

/** Impide retornar stacktraces HTML a clientes REST. */
@Provider
public class ApiExceptionMapper implements ExceptionMapper<Exception> {
    @Override public Response toResponse(Exception e) {
        int status=500;
        String mensaje="Ocurrió un error interno. Revisa los registros del servidor.";
        if(e instanceof ApiException){status=((ApiException)e).getStatus();mensaje=e.getMessage();}
        else if(e instanceof IllegalArgumentException){status=400;mensaje=e.getMessage();}
        else if(e instanceof WebApplicationException){
            status=((WebApplicationException)e).getResponse().getStatus();
            mensaje=status==404?"Recurso inexistente.":"La solicitud no pudo completarse.";
        }else if(e instanceof SQLException){
            // Fallas de SQL se registran en el servidor, no se exponen al consumidor.
            System.err.println("API SQL error: "+((SQLException)e).getSQLState());
        }
        return Response.status(status).type("application/problem+json;charset=UTF-8")
            .entity(new Problem(status,mensaje)).build();
    }
}
