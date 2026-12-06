package pe.utp.inventario.api.dto;

import java.util.List;
/** Resultado paginado de productos. */
public class PaginaProductos {
    public List<ProductoDTO> datos;
    public int pagina;
    public int tamano;
    public int total;
    public PaginaProductos(){}
    public PaginaProductos(List<ProductoDTO> datos,int pagina,int tamano,int total){
        this.datos=datos;this.pagina=pagina;this.tamano=tamano;this.total=total;
    }
}
