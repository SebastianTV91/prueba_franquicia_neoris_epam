
-- ============================================
-- BASE DE DATOS: franquicias_db
-- ============================================

CREATE TABLE IF NOT EXISTS franquicias (
    id BIGINT NOT NULL AUTO_INCREMENT,
    nombre VARCHAR(150) NOT NULL,

    CONSTRAINT pk_franquicias PRIMARY KEY (id)
) ENGINE=InnoDB;


-- ============================================
-- TABLA: sucursales
-- ============================================

CREATE TABLE IF NOT EXISTS sucursales (
    id BIGINT NOT NULL AUTO_INCREMENT,
    nombre VARCHAR(150) NOT NULL,
    franquicia_id BIGINT NOT NULL,

    CONSTRAINT pk_sucursales PRIMARY KEY (id),

    CONSTRAINT fk_sucursal_franquicia
        FOREIGN KEY (franquicia_id)
        REFERENCES franquicias(id)
        ON DELETE RESTRICT
        ON UPDATE CASCADE,

    INDEX idx_sucursal_franquicia (franquicia_id)
) ENGINE=InnoDB;


-- ============================================
-- TABLA: productos
-- ============================================

CREATE TABLE IF NOT EXISTS productos (
    id BIGINT NOT NULL AUTO_INCREMENT,
    nombre VARCHAR(150) NOT NULL,
    stock INT NOT NULL DEFAULT 0,
    sucursal_id BIGINT NOT NULL,

    CONSTRAINT pk_productos PRIMARY KEY (id),

    CONSTRAINT chk_producto_stock
        CHECK (stock >= 0),

    CONSTRAINT fk_producto_sucursal
        FOREIGN KEY (sucursal_id)
        REFERENCES sucursales(id)
        ON DELETE RESTRICT
        ON UPDATE CASCADE,

    INDEX idx_producto_sucursal (sucursal_id)
) ENGINE=InnoDB;
