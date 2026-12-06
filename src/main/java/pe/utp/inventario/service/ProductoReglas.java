package pe.utp.inventario.service;

import pe.utp.inventario.api.dto.ProductoEscritura;

/** Validaciones independientes de JDBC que pueden verificarse con JUnit. */
public final class ProductoReglas {
    private ProductoReglas(){}
    public static void validar(ProductoEscritura d){
        if(d==null || d.idCategoria<=0)throw new IllegalArgumentException("Selecciona una categoría válida.");
        if(d.nombre==null || d.nombre.isBlank() || d.nombre.strip().length()>120)
            throw new IllegalArgumentException("El nombre debe tener entre 1 y 120 caracteres.");
        if(d.descripcion!=null && d.descripcion.length()>200)
            throw new IllegalArgumentException("La descripción supera 200 caracteres.");
        if(d.stockMinimo<0 || d.stockMinimo>999999)
            throw new IllegalArgumentException("Stock mínimo fuera del rango 0-999999.");
        if(!("unidad".equals(d.unidadMedida)||"paquete".equals(d.unidadMedida)||"caja".equals(d.unidadMedida)))
            throw new IllegalArgumentException("Unidad de medida desconocida.");
    }
}
