# Contrato de servicios REST v1 — Nova Lima

Prefijo: `http://localhost:8080/inventario-web-apf1/api`

| Verbo | Ruta | Acción | Rol | Estado esperado |
|---|---|---|---|---|
| POST | `/v1/auth/login` | Verificar credenciales y obtener token CSRF | Público | 200 / 401 |
| POST | `/v1/auth/logout` | Cerrar sesión | Autenticado | 204 |
| GET | `/v1/productos?pagina=1&tamano=10&q=` | Listado filtrado (máx. 50) | Autenticado | 200 / 400 / 401 |
| GET | `/v1/productos/{id}` | Buscar producto | Autenticado | 200 / 404 |
| POST | `/v1/productos` | Registrar (stock inicial cero) | ADMIN | 201 / 400 / 403 |
| PUT | `/v1/productos/{id}` | Actualizar atributos (no stock) | ADMIN | 200 / 404 |
| DELETE | `/v1/productos/{id}` | Baja lógica | ADMIN | 204 / 404 |

Todas las operaciones mutables exigen la cabecera `X-Nova-CSRF`, devuelta por POST `/v1/auth/login`. Postman conserva la cookie de sesión. No se permite actualizar stock desde la API: únicamente mediante el módulo de movimientos con historial.

Ejemplo POST: `{"idCategoria":1,"nombre":"Agua mineral","descripcion":"500 ml","unidadMedida":"unidad","stockMinimo":5}`. Respuesta típica 201 con cabecera `Location` y el registro creado. Los errores controlados siguen un esquema tipo RFC 7807: `{ "type": "about:blank", "title": "...", "status": 400, "detail": "..." }`.

Validar con Postman que las respuestas reales coincidan con estos contratos. No hay pruebas de ejecución certificadas en este paquete.
