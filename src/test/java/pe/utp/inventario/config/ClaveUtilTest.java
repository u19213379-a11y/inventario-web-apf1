package pe.utp.inventario.config;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;
class ClaveUtilTest {
  @Test void rechazaTextoPlano(){assertFalse(ClaveUtil.verificar("123456","123456"));}
  @Test void rechazaContraseñaNula(){assertFalse(ClaveUtil.verificar(null,"pbkdf2:sha256:150000:a:b"));}
  @Test void rechazaHashMalformado(){assertFalse(ClaveUtil.verificar("clave","pbkdf2:sha256:xx:a:b"));}
}
