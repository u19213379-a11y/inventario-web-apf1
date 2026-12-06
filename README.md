# Sistema web de control de inventario — Distribuidora Nova Lima S.A.C.

Proyecto del curso Desarrollo Web Integrado (UTP), desarrollado por **Anil Paisic Campos, Vanessa Yucra Mamani y Thomas Romani Arbieto**.

## Tecnologías

Java 17, Maven, Apache Tomcat 9, JavaServer Faces 2.3, Bootstrap 5, JDBC, MySQL 8 y API REST JAX-RS (Jersey 2) con JSON-B.

## Funciones

Inicio de sesión con PBKDF2, administración de categorías y productos, movimientos de entrada/salida con transacciones, alertas de stock, reportes y API REST versionada de productos (`/api/v1/productos`). El stock solo se modifica desde los movimientos de inventario.

## Abrir y compilar en NetBeans 25 (Java 17 + Tomcat 9)

1. Descomprimir este proyecto y abrir **la carpeta `inventario-web-apf1`** desde **File > Open Project**. No abrir la carpeta contenedora del ZIP de entrega.
2. Verificar que el proyecto use **JDK 17** y un servidor **Apache Tomcat 9** (Tomcat 10/11 usa la familia `jakarta.*` y no es compatible con esta configuración `javax.*`).
3. Hacer clic derecho en el proyecto > **Clean and Build**. La primera compilación requiere conexión a Internet para descargar dependencias Maven; no es necesario ejecutar `mvn` desde CMD si NetBeans ya incluye Maven.
4. Las dependencias de JSF están corregidas: `org.glassfish:jakarta.faces:2.3.21` (paquetes `javax.faces`) y `jakarta.el:jakarta.el-api:3.0.3` (paquetes `javax.el`, alcance `provided`). Weld 3 proporciona CDI para Tomcat 9.
5. Configurar MySQL y las variables `DB_USER`, `DB_PASSWORD` antes de ejecutar; si NetBeans lanza Tomcat, deben estar disponibles para **el proceso del servidor**, no solo para CMD.
6. Cuando `Clean and Build` concluya correctamente, iniciar Tomcat y acceder a `http://localhost:8080/inventario-web-apf1/login.xhtml`.

**Validación real de compilación:** en NetBeans 25 se ejecutó Maven `clean install` el 5 de diciembre de 2026 con **BUILD SUCCESS**, compilación de 34 clases Java y 11 pruebas JUnit aprobadas. Esto no acredita el despliegue de Tomcat ni la conexión MySQL.

## Instalación local

1. Instalar JDK 17, Maven 3.9+, Tomcat 9 y MySQL 8.
2. Crear respaldo si existe una BD del APF1. Ejecutar `database/inventario_apf2.sql` en una base de práctica; no es un script de producción. Para entorno nuevo, consultar `database/crear_usuario_mysql.sql`, reemplazando la contraseña.
3. Definir variables de entorno `DB_USER`, `DB_PASSWORD` y opcionalmente `DB_URL=jdbc:mysql://localhost:3306/inventario_apf1?serverTimezone=America/Lima` en el proceso que lanza Tomcat.
4. Ejecutar `mvn clean test package` desde la raíz del proyecto. Desplegar `target/inventario-web-apf1.war` en Tomcat 9.
5. Acceder a `http://localhost:8080/inventario-web-apf1/login.xhtml`.

## API REST y pruebas

La colección para Postman está en `postman/NovaLima_Productos.postman_collection.json`; crea primero una sesión con POST `/api/v1/auth/login`. Los métodos POST, PUT y DELETE requieren rol ADMIN y cabecera `X-Nova-CSRF`. El usuario encargado puede consultar pero no modificar productos por API. Todos los endpoints son privados; no se expone CORS.

Para la base de demostración del curso, utilizar las credenciales entregadas por el responsable del laboratorio y cambiarlas antes de publicar. No introducir contraseñas en GitHub.

## Consideraciones de seguridad

No usar las cuentas de demostración en producción. Configurar HTTPS, respaldos, un usuario MySQL con permisos mínimos y protección adicional contra intentos repetidos de inicio de sesión antes de exponer el servicio a Internet. La implementación actual corresponde a un entorno académico local.
