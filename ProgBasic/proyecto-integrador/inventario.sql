-- Base de datos del sistema de inventario y ventas (PostgreSQL)
CREATE TABLE producto (
	codigo      VARCHAR(10)   PRIMARY KEY,
	nombre      VARCHAR(80)   NOT NULL,
	precio      NUMERIC(10,2) NOT NULL CHECK (precio >= 0),
	existencias INTEGER       NOT NULL CHECK (existencias >= 0)
);

CREATE TABLE venta (
	id          SERIAL        PRIMARY KEY,
	codigo      VARCHAR(10)   NOT NULL REFERENCES producto (codigo),
	cantidad    INTEGER       NOT NULL CHECK (cantidad > 0),
	subtotal    NUMERIC(10,2) NOT NULL,
	fecha       TIMESTAMP     NOT NULL DEFAULT CURRENT_TIMESTAMP
);

-- Datos iniciales de ejemplo
INSERT INTO producto (codigo, nombre, precio, existencias) VALUES
	('P01', 'Cuaderno universitario', 2.50, 10),
	('P02', 'Lápiz', 0.40, 50);
