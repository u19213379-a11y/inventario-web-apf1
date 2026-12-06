-- Ejecutar con el administrador MySQL. Reemplazar la contraseña antes de ejecutar.
-- Uso exclusivo del entorno local de demostración.
CREATE USER IF NOT EXISTS 'nova_app'@'localhost' IDENTIFIED BY 'CAMBIAR_ESTA_CLAVE';
GRANT SELECT, INSERT, UPDATE, DELETE ON inventario_apf1.* TO 'nova_app'@'localhost';
FLUSH PRIVILEGES;
