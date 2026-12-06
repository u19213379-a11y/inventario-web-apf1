package pe.utp.inventario.model;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;
class ProductoTest {
    @Test void reponeCuandoStockIgualMinimo(){Producto p=new Producto();p.setStockActual(5);p.setStockMinimo(5);assertTrue(p.isBajo());}
    @Test void noReponeSiStockMayorAlMinimo(){Producto p=new Producto();p.setStockActual(9);p.setStockMinimo(5);assertFalse(p.isBajo());}
    @Test void reponeSiStockCero(){Producto p=new Producto();p.setStockActual(0);p.setStockMinimo(5);assertTrue(p.isBajo());}
}
