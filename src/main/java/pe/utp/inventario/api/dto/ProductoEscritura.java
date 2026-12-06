package pe.utp.inventario.api.dto;

/** Contrato de alta/edición. Stock se modifica SOLO mediante movimientos, no por PUT. */
public class ProductoEscritura {
    public int idCategoria;
    public String nombre;
    public String descripcion;
    public String unidadMedida;
    public int stockMinimo;
}
