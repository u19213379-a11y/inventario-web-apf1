package pe.utp.inventario.api.dto;

import pe.utp.inventario.model.Producto;

/** Contrato público de producto: no revela entidades ni columnas internas. */
public class ProductoDTO {
    public int idProducto;
    public int idCategoria;
    public String categoria;
    public String nombre;
    public String descripcion;
    public String unidadMedida;
    public int stockActual;
    public int stockMinimo;
    public boolean bajoStock;
    public ProductoDTO() {}
    public static ProductoDTO desde(Producto p){
        ProductoDTO d=new ProductoDTO(); d.idProducto=p.getIdProducto();d.idCategoria=p.getIdCategoria();
        d.categoria=p.getCategoriaNombre();d.nombre=p.getNombre();d.descripcion=p.getDescripcion();
        d.unidadMedida=p.getUnidadMedida();d.stockActual=p.getStockActual();
        d.stockMinimo=p.getStockMinimo();d.bajoStock=p.isBajo();return d;
    }
}
