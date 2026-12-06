package pe.utp.inventario.api;

import javax.ws.rs.core.Application;
import java.util.Set;

/** Registro explícito de los recursos de la API /api/v1 para Jersey 2 y Tomcat 9. */
public class ApiApplication extends Application {
    @Override public Set<Class<?>> getClasses() {
        return Set.of(AuthResource.class, ProductoResource.class, ApiExceptionMapper.class);
    }
}
