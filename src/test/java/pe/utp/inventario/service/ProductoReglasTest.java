package pe.utp.inventario.service;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;
import pe.utp.inventario.api.dto.ProductoEscritura;

class ProductoReglasTest {
    private ProductoEscritura valido(){
        ProductoEscritura p=new ProductoEscritura();p.idCategoria=1;p.nombre="Agua mineral";
        p.unidadMedida="unidad";p.stockMinimo=5;return p;
    }
    @Test void aceptaProductoValido(){assertDoesNotThrow(()->ProductoReglas.validar(valido()));}
    @Test void rechazaCategoriaCero(){ProductoEscritura p=valido();p.idCategoria=0;
        assertThrows(IllegalArgumentException.class,()->ProductoReglas.validar(p));}
    @Test void rechazaNombreVacio(){ProductoEscritura p=valido();p.nombre=" ";
        assertThrows(IllegalArgumentException.class,()->ProductoReglas.validar(p));}
    @Test void rechazaStockNegativo(){ProductoEscritura p=valido();p.stockMinimo=-1;
        assertThrows(IllegalArgumentException.class,()->ProductoReglas.validar(p));}
    @Test void rechazaUnidadInvalida(){ProductoEscritura p=valido();p.unidadMedida="kilo";
        assertThrows(IllegalArgumentException.class,()->ProductoReglas.validar(p));}
}
