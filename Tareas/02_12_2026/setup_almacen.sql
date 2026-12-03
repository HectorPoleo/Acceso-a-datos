CREATE DATABASE IF NOT EXISTS almacen_pro_db;
USE almacen_pro_db;

DROP TABLE IF EXISTS pedidos;
DROP TABLE IF EXISTS productos;

CREATE TABLE productos (
    id INT AUTO_INCREMENT PRIMARY KEY,
    referencia VARCHAR(15) NOT NULL UNIQUE,
    nombre VARCHAR(80) NOT NULL,
    precio DOUBLE NOT NULL,
    stock INT NOT NULL
);

CREATE TABLE pedidos (
    id INT AUTO_INCREMENT PRIMARY KEY,
    id_producto INT NOT NULL,
    cliente VARCHAR(60) NOT NULL,
    cantidad INT NOT NULL,
    total DOUBLE NOT NULL,
    observaciones VARCHAR(120), -- Admite NULL si el cliente no añade notas
    FOREIGN KEY (id_producto) REFERENCES productos(id)
);

-- Datos semilla iniciales
INSERT INTO productos (referencia, nombre, precio, stock) VALUES
    ('MON-27-4K', 'Monitor IPS 27 pulgadas 4K', 320.00, 10),
    ('TEC-MEC-RGB', 'Teclado Mecánico Switch Red', 85.50, 25),
    ('RAT-ERG-PRO', 'Ratón Ergonómico Inalámbrico', 49.90, 3);

-- FUNCIÓN: Devuelve el valor económico total del inventario almacenado (SUM(precio * stock))
DROP FUNCTION IF EXISTS calcular_valor_inventario;
CREATE FUNCTION calcular_valor_inventario()
RETURNS DOUBLE
DETERMINISTIC
BEGIN
    DECLARE v_total DOUBLE;
    SELECT COALESCE(SUM(precio * stock), 0.0) INTO v_total FROM productos;
    RETURN v_total;
END;

-- PROCEDIMIENTO: Aplica una subida o bajada porcentual de precio a todos los productos y devuelve cuántos fueron actualizados
DROP PROCEDURE IF EXISTS ajustar_tarifas_masivo;
CREATE PROCEDURE ajustar_tarifas_masivo(
    IN p_porcentaje DOUBLE,
    OUT p_productos_afectados INT
)
BEGIN
    UPDATE productos
    SET precio = ROUND(precio * (1 + p_porcentaje / 100), 2);
    
    SET p_productos_afectados = ROW_COUNT();
END;