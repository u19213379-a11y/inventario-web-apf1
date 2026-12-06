package pe.utp.inventario.api;

import java.net.URI;
import java.sql.SQLException;
import java.util.List;
import java.util.stream.Collectors;
import javax.servlet.http.HttpServletRequest;
import javax.ws.rs.*;
import javax.ws.rs.core.*;
import pe.utp.inventario.api.dto.*;
import pe.utp.inventario.dao.ProductoDAO;
import pe.utp.inventario.model.Producto;
import pe.utp.inventario.model.Usuario;
import pe.utp.inventario.service.ProductoReglas;

/** CRUD REST con JSON-B; no expone contraseña ni permite cambiar stock directo. */
@Path("/v1/productos")
@Produces(MediaType.APPLICATION_JSON)
@Consumes(MediaType.APPLICATION_JSON)
public class ProductoResource {
    @Context private HttpServletRequest request;
    @Context private UriInfo uri;
    private final ProductoDAO dao=new ProductoDAO();

    @GET
    public PaginaProductos listar(@QueryParam("pagina") @DefaultValue("1") int pagina,
       @QueryParam("tamano") @DefaultValue("10") int tamano,
       @QueryParam("q") @DefaultValue("") String filtro) throws SQLException {
        ApiSeguridad.usuario(request);
        if(pagina<1 || tamano<1 || tamano>50)throw new ApiException(400,"Usa página >= 1 y tamaño entre 1 y 50.");
        if(filtro.length()>120)throw new ApiException(400,"El filtro excede 120 caracteres.");
        List<ProductoDTO> datos=dao.listar(filtro,pagina-1,tamano).stream().map(ProductoDTO::desde).collect(Collectors.toList());
        return new PaginaProductos(datos,pagina,tamano,dao.contar(filtro));
    }
    @GET @Path("/{id}")
    public ProductoDTO buscar(@PathParam("id") int id) throws SQLException {
        ApiSeguridad.usuario(request);
        Producto p=dao.buscarPorId(id);
        if(p==null)throw new ApiException(404,"No existe un producto activo con ese ID.");
        return ProductoDTO.desde(p);
    }
    @POST
    public Response crear(ProductoEscritura payload,@HeaderParam("X-Nova-CSRF") String csrf) throws SQLException {
        Usuario u=ApiSeguridad.usuario(request);ApiSeguridad.admin(u);
        ApiSeguridad.comprobarCsrf(request,csrf);ProductoReglas.validar(payload);
        Producto p=crearProducto(payload);int id=dao.crear(p);
        URI location=uri.getAbsolutePathBuilder().path(String.valueOf(id)).build();
        return Response.created(location).entity(ProductoDTO.desde(dao.buscarPorId(id))).build();
    }
    @PUT @Path("/{id}")
    public ProductoDTO editar(@PathParam("id") int id,ProductoEscritura payload,
       @HeaderParam("X-Nova-CSRF") String csrf) throws SQLException {
        Usuario u=ApiSeguridad.usuario(request);ApiSeguridad.admin(u);
        ApiSeguridad.comprobarCsrf(request,csrf);ProductoReglas.validar(payload);
        if(id<=0 || !dao.actualizar(id,crearProducto(payload)))throw new ApiException(404,"Producto inexistente.");
        return ProductoDTO.desde(dao.buscarPorId(id));
    }
    @DELETE @Path("/{id}")
    public Response borrar(@PathParam("id") int id,@HeaderParam("X-Nova-CSRF") String csrf) throws SQLException {
        Usuario u=ApiSeguridad.usuario(request);ApiSeguridad.admin(u);
        ApiSeguridad.comprobarCsrf(request,csrf);
        if(id<=0 || !dao.desactivar(id))throw new ApiException(404,"Producto inexistente.");
        return Response.noContent().build();
    }
    private Producto crearProducto(ProductoEscritura dto){
        Producto p=new Producto();p.setIdCategoria(dto.idCategoria);
        p.setNombre(dto.nombre.trim());p.setDescripcion(dto.descripcion);
        p.setUnidadMedida(dto.unidadMedida);p.setStockMinimo(dto.stockMinimo);return p;
    }
}
