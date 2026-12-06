package pe.utp.inventario.api;

import java.security.SecureRandom;
import java.util.Base64;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpSession;
import pe.utp.inventario.bean.SesionBean;
import pe.utp.inventario.model.Usuario;

/** Autorización en servidor y token para operaciones con cambios de estado. */
public final class ApiSeguridad {
    private static final SecureRandom RANDOM=new SecureRandom();
    private ApiSeguridad(){}
    public static Usuario usuario(HttpServletRequest request) {
        HttpSession session=request.getSession(false);
        if(session==null)throw new ApiException(401,"Inicia sesión para utilizar la API.");
        Object usuario=session.getAttribute("apiUsuario");
        if(usuario instanceof Usuario) return (Usuario)usuario;
        Object bean=session.getAttribute("sesionBean");
        if(bean instanceof SesionBean && ((SesionBean)bean).isAutenticado())return ((SesionBean)bean).getUsuario();
        throw new ApiException(401,"Inicia sesión para utilizar la API.");
    }
    public static void admin(Usuario usuario) {
        if(!"ADMIN".equals(usuario.getRol()))throw new ApiException(403,"Operación exclusiva del administrador.");
    }
    public static String token(HttpSession session){
        String csrf=(String)session.getAttribute("apiCsrf");
        if(csrf==null){byte[] bytes=new byte[24];RANDOM.nextBytes(bytes);
            csrf=Base64.getUrlEncoder().withoutPadding().encodeToString(bytes);
            session.setAttribute("apiCsrf",csrf);
        }return csrf;
    }
    public static void comprobarCsrf(HttpServletRequest request, String recibido){
        HttpSession session=request.getSession(false);
        String esperado=session==null?null:(String)session.getAttribute("apiCsrf");
        if(esperado==null || recibido==null || !esperado.equals(recibido))
            throw new ApiException(403,"Falta el token X-Nova-CSRF de la sesión.");
    }
}
