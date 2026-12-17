CREATE DATABASE IF NOT EXISTS nexorestobar;
USE nexorestobar;

CREATE TABLE IF NOT EXISTS comandas (
                                        numero_comanda VARCHAR(20) PRIMARY KEY,
    numero_mesa INT NOT NULL,
    nombre_garzon VARCHAR(100) NOT NULL,
    hora_apertura TIME NOT NULL,
    estado_comanda VARCHAR(30) NOT NULL
    );

CREATE TABLE IF NOT EXISTS items_pedido (
                                            id_pedido VARCHAR(30) PRIMARY KEY,
    numero_comanda VARCHAR(20) NOT NULL,
    fecha DATE NOT NULL,
    tipo_item VARCHAR(20) NOT NULL, -- 'PLATO' o 'BEBIDA'
    nombre VARCHAR(120) NOT NULL,
    precio_base INT NOT NULL,
    cantidad INT NOT NULL,
    estado VARCHAR(30) NOT NULL,
    -- Campos específicos de PlatoCocina
    termino_coccion VARCHAR(40) NULL,
    es_para_compartir BOOLEAN NULL,
    -- Campos específicos de BebidaBarra
    grados_alcohol DOUBLE NULL,
    nivel_hielo VARCHAR(40) NULL,
    es_soda BOOLEAN NULL,
    con_hielo BOOLEAN NULL,
    CONSTRAINT fk_item_comanda FOREIGN KEY (numero_comanda)
    REFERENCES comandas(numero_comanda)
    ON DELETE CASCADE ON UPDATE CASCADE
    );