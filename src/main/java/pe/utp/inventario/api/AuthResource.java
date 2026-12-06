package pe.utp.inventario.api;

import java.sql.SQLException;
import java.util.LinkedHashMap;
import java.util.Map;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpSession;
import javax.ws.rs.*;
import javax.ws.rs.core.*;
import pe.utp.inventario.api.dto.LoginDTO;
import pe.utp.inventario.dao.UsuarioDAO;
import pe.utp.inventario.model.Usuario;

@Path("/v1/auth")
@Consumes(MediaType.APPLICATION_JSON)
@Produces(MediaType.APPLICATION_JSON)
public class AuthResource {
    @Context private HttpServletRequest request;

    @POST @Path("/login")
    public Response login(LoginDTO entrada) throws SQLException {
        if(entrada==null || entrada.correo==null || entrada.clave==null)
            throw new ApiException(400,"Correo y contraseña son obligatorios.");
        // Limitar reintentos y utilizar HTTPS si la aplicación se publica fuera de localhost.
        Usuario usuario=new UsuarioDAO().autenticar(entrada.correo,entrada.clave);
        if(usuario==null)throw new ApiException(401,"Credenciales incorrectas.");
        HttpSession anterior=request.getSession(false);
        if(anterior!=null) anterior.invalidate(); // evita fijación de sesión
        HttpSession sesion=request.getSession(true);
        sesion.setAttribute("apiUsuario",usuario);
        Map<String,Object> r=new LinkedHashMap<>();
        r.put("usuario",usuario.getNombres());r.put("rol",usuario.getRol());
        r.put("csrfToken",ApiSeguridad.token(sesion));
        return Response.ok(r).header("Cache-Control","no-store").build();
    }

    @POST @Path("/logout")
    public Response salir(@HeaderParam("X-Nova-CSRF") String csrf){
        ApiSeguridad.usuario(request);
        ApiSeguridad.comprobarCsrf(request,csrf);
        HttpSession s=request.getSession(false);if(s!=null)s.invalidate();
        return Response.noContent().build();
    }
}
