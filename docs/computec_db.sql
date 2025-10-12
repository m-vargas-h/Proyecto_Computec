/* ==================================================
CREACION DE LA BASE DE DATOS
================================================== */
DROP DATABASE IF EXISTS computec_db;
CREATE DATABASE IF NOT EXISTS computec_db;
USE computec_db;

/* ==================================================
CREACION DE TABLAS
================================================== */
-- Tabla Clientes
CREATE TABLE cliente (
    rut VARCHAR(12) PRIMARY KEY,
    nombre_completo VARCHAR(100) NOT NULL,
    direccion VARCHAR(150) NOT NULL,
    comuna VARCHAR(50) NOT NULL,
    correo VARCHAR(100) NOT NULL,
    telefono VARCHAR(20) NOT NULL
);

-- Tabla usuarios
CREATE TABLE usuario (
    id_usuario INT AUTO_INCREMENT PRIMARY KEY,
    nombre VARCHAR(100) NOT NULL,
    usuario VARCHAR(50) NOT NULL UNIQUE,
    clave VARCHAR(100) NOT NULL,
    rol ENUM('vendedor', 'administrativo') NOT NULL
);

-- Tabla Equipos
CREATE TABLE equipo (
    id_equipo INT AUTO_INCREMENT PRIMARY KEY,
    modelo VARCHAR(100) NOT NULL,
    stock INT NOT NULL,
    cpu VARCHAR(50) NOT NULL,
    disco INT NOT NULL,
    unidad_disco VARCHAR(5) NOT NULL, -- Ej: GB, TB
    ram_gb INT NOT NULL,
    precio DECIMAL(10,2) NOT NULL,
    tipo VARCHAR(20) NOT NULL -- laptop, desktop.
);

-- Detalles Desktop
CREATE TABLE desktop_detalle (
    id_equipo INT PRIMARY KEY,
    potencia_fuente VARCHAR(20) NOT NULL,
    factor_forma VARCHAR(20) NOT NULL, -- Ej: atx, eatx, microatx
    FOREIGN KEY (id_equipo) REFERENCES equipo(id_equipo) ON DELETE CASCADE
);

-- Detalles Laptop
CREATE TABLE laptop_detalle (
    id_equipo INT PRIMARY KEY,
    pantalla_pulgadas DECIMAL(4,1) NOT NULL,
    touch BOOLEAN NOT NULL,
    puertos_usb INT NOT NULL,
    FOREIGN KEY (id_equipo) REFERENCES equipo(id_equipo) ON DELETE CASCADE
);

-- Tabla Ventas
CREATE TABLE venta (
    id_venta INT AUTO_INCREMENT PRIMARY KEY,
    rut_cliente VARCHAR(12) NOT NULL,
    id_equipo INT NOT NULL,
    id_vendedor INT NOT NULL,
    fecha_venta DATETIME DEFAULT CURRENT_TIMESTAMP,
    monto_venta DECIMAL(10,2) NOT NULL,
    FOREIGN KEY (rut_cliente) REFERENCES cliente(rut) ON DELETE CASCADE,
    FOREIGN KEY (id_equipo) REFERENCES equipo(id_equipo) ON DELETE CASCADE,
    FOREIGN KEY (id_vendedor) REFERENCES usuario(id_usuario) ON DELETE CASCADE
);

/* ==================================================
POBLAMIENTO DE DATOS PARA PRUEBAS DEL SISTEMA
================================================== */
-- Insertar equipo desktop1
INSERT INTO equipo (modelo, stock, cpu, disco, unidad_disco, ram_gb, precio, tipo)
VALUES ('PC Gamer AX10 Pro', 10, 'Intel Core i7-12700K', 1000, 'GB', 32, 899990, 'desktop');

SET @id_desktop1 := LAST_INSERT_ID();

INSERT INTO desktop_detalle (id_equipo, potencia_fuente, factor_forma)
VALUES (@id_desktop1, '750W', 'atx');

-- Insertar equipo desktop2
INSERT INTO equipo (modelo, stock, cpu, disco, unidad_disco, ram_gb, precio, tipo)
VALUES ('Workstation Pro D456', 15, 'AMD Ryzen 9 7950X', 2000, 'GB', 64, 1299990, 'desktop');

SET @id_desktop2 := LAST_INSERT_ID();

INSERT INTO desktop_detalle (id_equipo, potencia_fuente, factor_forma)
VALUES (@id_desktop2, '850W', 'eatx');

-- Insertar equipo desktop3
INSERT INTO equipo (modelo, stock, cpu, disco, unidad_disco, ram_gb, precio, tipo)
VALUES ('Oficina Compacta D789', 8, 'Intel Core i5-11400', 500, 'GB', 16, 429990, 'desktop');

SET @id_desktop3 := LAST_INSERT_ID();

INSERT INTO desktop_detalle (id_equipo, potencia_fuente, factor_forma)
VALUES (@id_desktop3, '500W', 'microatx');

-- Insertar equipo laptop1
INSERT INTO equipo (modelo, stock, cpu, disco, unidad_disco, ram_gb, precio, tipo)
VALUES ('Laptop Ultraliviano L789', 5, 'Intel Core i5-1240P', 512, 'GB', 16, 599990, 'laptop');

SET @id_laptop1 := LAST_INSERT_ID();

INSERT INTO laptop_detalle (id_equipo, pantalla_pulgadas, touch, puertos_usb)
VALUES (@id_laptop1, 13.3, TRUE, 2);

-- Insertar equipo laptop2
INSERT INTO equipo (modelo, stock, cpu, disco, unidad_disco, ram_gb, precio, tipo)
VALUES ('MacBook Air M2', 3, 'Apple M2', 1024, 'GB', 32, 1399990, 'laptop');

SET @id_laptop2 := LAST_INSERT_ID();

INSERT INTO laptop_detalle (id_equipo, pantalla_pulgadas, touch, puertos_usb)
VALUES (@id_laptop2, 16.0, FALSE, 4);

-- Insertar cliente1
INSERT INTO cliente (rut, nombre_completo, direccion, comuna, correo, telefono)
VALUES ('12345678-9', 'Juan Pérez', 'Av. Siempre Viva 123', 'Santiago', 'juan.perez@email.com', '+56911112222');

-- Insertar cliente2
INSERT INTO cliente (rut, nombre_completo, direccion, comuna, correo, telefono)
VALUES ('98765432-1', 'María González', 'Calle Ficticia 456', 'Valparaíso', 'maria.gonzalez@email.com', '+56933334444');

-- Insertar administrador y vendedor para pruebas
INSERT INTO usuario (nombre, usuario, clave, rol) VALUES
('Pilar Mamani', 'pilar_admin', 'admin123', 'administrativo'),
('Miguel Vargas', 'miguel_ventas', 'ventas123', 'vendedor'),
('Camila Rojas', 'camila_ventas', 'ventas321', 'vendedor');

-- Ventas hechas por Miguel Vargas
INSERT INTO venta (rut_cliente, id_equipo, id_vendedor, fecha_venta, monto_venta) VALUES
('12345678-9', 1, 2, '2025-10-01 10:00:00', 899990.00),
('98765432-1', 4, 2, '2025-10-02 11:30:00', 599990.00),
('12345678-9', 2, 2, '2025-10-03 14:15:00', 1299990.00);

-- Ventas hechas por Camila Rojas
INSERT INTO venta (rut_cliente, id_equipo, id_vendedor, fecha_venta, monto_venta) VALUES
('98765432-1', 3, 3, '2025-10-04 09:45:00', 429990.00),
('12345678-9', 5, 3, '2025-10-05 16:20:00', 1399990.00),
('98765432-1', 1, 3, '2025-10-06 12:00:00', 899990.00);

/* ==================================================
VISTAS Y PROCEDIMIENTOS ALMACENADOS
================================================== */

-- Detalle de ventas, vista que facilita recuperar informacion sin tener que 
-- recurrir a join cada vez que se quiera consultar informacion
CREATE VIEW vista_ventas_detalle AS
SELECT
    v.id_venta,
    v.fecha_venta,
    c.rut AS rut_cliente,
    c.nombre_completo AS nombre_cliente,
    c.correo AS correo_cliente,
    c.telefono AS telefono_cliente,
    e.id_equipo,
    e.modelo,
    e.tipo,
    e.precio,
    u.id_usuario AS id_vendedor,
    u.usuario AS nombre_vendedor
FROM venta v
JOIN cliente c ON v.rut_cliente = c.rut
JOIN equipo e ON v.id_equipo = e.id_equipo
JOIN usuario u ON v.id_vendedor = u.id_usuario;

-- Procedimiento para insertar cliente
DELIMITER //
CREATE PROCEDURE insertar_cliente(
    IN p_rut VARCHAR(12),
    IN p_nombre_completo VARCHAR(100),
    IN p_direccion VARCHAR(150),
    IN p_comuna VARCHAR(50),
    IN p_correo VARCHAR(100),
    IN p_telefono VARCHAR(20)
)
BEGIN
    INSERT INTO cliente (rut, nombre_completo, direccion, comuna, correo, telefono)
    VALUES (p_rut, p_nombre_completo, p_direccion, p_comuna, p_correo, p_telefono);
END //
DELIMITER ;

-- Procedimiento para insertar equipo
DELIMITER //
CREATE PROCEDURE insertar_equipo(
    IN p_modelo VARCHAR(100),
    IN p_stock INT,
    IN p_cpu VARCHAR(50),
    IN p_disco INT,
    IN p_unidad_disco VARCHAR(5),
    IN p_ram_gb INT,
    IN p_precio DECIMAL(10,2),
    IN p_tipo VARCHAR(20),
    IN p_extra1 VARCHAR(100),
    IN p_extra2 VARCHAR(100),
    IN p_extra3 VARCHAR(100)
)
BEGIN
    DECLARE nuevo_id INT;

    -- Insertar equipo base
    INSERT INTO equipo (modelo, stock, cpu, disco, unidad_disco, ram_gb, precio, tipo)
    VALUES (p_modelo, p_stock, p_cpu, p_disco, p_unidad_disco, p_ram_gb, p_precio, p_tipo);

    SET nuevo_id = LAST_INSERT_ID();

    -- Insertar detalles según tipo
    IF p_tipo = 'desktop' THEN
        INSERT INTO desktop_detalle (id_equipo, potencia_fuente, factor_forma)
        VALUES (nuevo_id, p_extra1, p_extra2);
    ELSEIF p_tipo = 'laptop' THEN
        INSERT INTO laptop_detalle (id_equipo, pantalla_pulgadas, touch, puertos_usb)
        VALUES (nuevo_id, CAST(p_extra1 AS DECIMAL(4,1)), p_extra2 = 'true', CAST(p_extra3 AS UNSIGNED));
    END IF;
END //
DELIMITER ;