USE inventario_apf1;
SELECT COUNT(*) AS usuarios FROM usuarios WHERE estado=1;
SELECT COUNT(*) AS categorias FROM categorias;
SELECT COUNT(*) AS productos FROM productos WHERE estado=1;
SELECT COUNT(*) AS movimientos FROM movimientos;
SELECT nombre,stock_actual,stock_minimo FROM productos WHERE estado=1 AND stock_actual<=stock_minimo;
