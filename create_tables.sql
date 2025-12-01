-- Script de creación de tablas (MySQL-like). Si usás H2, JPA puede crear las tablas automáticamente.
CREATE TABLE cliente (
  id BIGINT AUTO_INCREMENT PRIMARY KEY,
  nombre VARCHAR(255) NOT NULL
);

CREATE TABLE producto (
  id BIGINT AUTO_INCREMENT PRIMARY KEY,
  nombre VARCHAR(255) NOT NULL,
  precio DECIMAL(13,2) NOT NULL,
  stock INT NOT NULL
);

CREATE TABLE comprobante (
  id BIGINT AUTO_INCREMENT PRIMARY KEY,
  cliente_id BIGINT,
  fecha TIMESTAMP,
  total DECIMAL(13,2),
  total_cantidad INT,
  FOREIGN KEY (cliente_id) REFERENCES cliente(id)
);

CREATE TABLE linea_comprobante (
  id BIGINT AUTO_INCREMENT PRIMARY KEY,
  comprobante_id BIGINT,
  producto_id BIGINT,
  cantidad INT,
  precio_unitario_al_vender DECIMAL(13,2),
  subtotal DECIMAL(13,2),
  FOREIGN KEY (comprobante_id) REFERENCES comprobante(id),
  FOREIGN KEY (producto_id) REFERENCES producto(id)
);
