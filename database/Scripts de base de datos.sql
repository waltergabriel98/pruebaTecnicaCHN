
--creacion de base de datos
CREATE DATABASE chn_prestamos
GO
--SELECT name FROM sys.databases

USE chn_prestamos
GO

CREATE TABLE cliente (
    id_cliente INT IDENTITY(1,1) PRIMARY KEY,
    nombre VARCHAR(100) NOT NULL,
    apellido VARCHAR(100) NOT NULL,
    dpi VARCHAR(50) NOT NULL UNIQUE,
    fecha_nacimiento DATE NOT NULL,
    direccion VARCHAR(30) NOT NULL,
    correo_electronico VARCHAR(30) NOT NULL,
    telefono VARCHAR(8) NOT NULL,
    fecha_creacion DATETIME DEFAULT GETDATE(),
	fecha_modificacion DATETIME DEFAULT GETDATE(),
	estado varchar(10)
)
GO

CREATE TABLE solicitud_prestamo (
    id_solicitud INT IDENTITY(1,1) PRIMARY KEY,
    id_cliente INT NOT NULL,
    monto_solicitado DECIMAL(18,2) NOT NULL,
    plazo_meses INT NOT NULL,
    estado VARCHAR(20) NOT NULL DEFAULT 'EN_PROCESO',
    fecha_solicitud DATETIME DEFAULT GETDATE(),
    fecha_resolucion DATETIME NULL,

    CONSTRAINT fk_solicitud_cliente
        FOREIGN KEY (id_cliente)
        REFERENCES cliente(id_cliente)
		ON DELETE CASCADE
)
GO

CREATE TABLE prestamo (
    id_prestamo INT IDENTITY(1,1) PRIMARY KEY,
    id_solicitud INT NOT NULL,
    id_cliente INT NOT NULL,
    monto_aprobado DECIMAL(10,2) NOT NULL,
    plazo_meses INT NOT NULL,
    tasa_interes DECIMAL(5,2) NULL,
    estado_pago VARCHAR(30) NOT NULL,
    fecha_aprobacion DATETIME DEFAULT GETDATE(),

    CONSTRAINT fk_prestamo_solicitud
        FOREIGN KEY (id_solicitud)
        REFERENCES solicitud_prestamo(id_solicitud)
		ON DELETE CASCADE,

    CONSTRAINT fk_prestamo_cliente
        FOREIGN KEY (id_cliente)
        REFERENCES cliente(id_cliente)
)
GO

CREATE TABLE pagos (
    id_pago INT IDENTITY(1,1) PRIMARY KEY,
    id_prestamo INT NOT NULL,
    monto_pago DECIMAL(18,2) NOT NULL,
    fecha_pago DATETIME2 DEFAULT SYSDATETIME(),
    metodo_pago VARCHAR(50) NOT NULL DEFAULT 'EFECTIVO',

    CONSTRAINT fk_pago_prestamo
        FOREIGN KEY (id_prestamo)
        REFERENCES prestamo(id_prestamo)
		ON DELETE CASCADE
)
GO


INSERT INTO cliente (
    nombre,
    apellido,
    dpi,
    fecha_nacimiento,
    direccion,
    correo_electronico,
    telefono,
    estado
)
VALUES (
    'PruebaCliente1',
    'Gabriel',
    '12345678901011',
    '1998-08-22',
    'Guatemala',
    'wgab@gmail.com',
    '12345678',
    'ACTIVO'
)
GO

INSERT INTO solicitud_prestamo (
    id_cliente,
    monto_solicitado,
    plazo_meses
)
VALUES (
    1,
    10000.00,
    24
)
GO

INSERT INTO prestamo (
    id_solicitud,
    id_cliente,
    monto_aprobado,
    plazo_meses,
    tasa_interes,
    estado_pago
)
VALUES (
    1,
    1,
    10000.00,
    24,
    8.50,
    'PENDIENTE'
)
GO

INSERT INTO pagos (
    id_prestamo,
    monto_pago,
    metodo_pago
)
VALUES (
    1,
    1500.00,
    'EFECTIVO'
)
GO

SELECT * FROM cliente
SELECT * FROM solicitud_prestamo
SELECT * FROM prestamo
SELECT * FROM pagos

--DROP TABLE pagos
--DROP TABLE prestamo
--DROP TABLE solicitud_prestamo
--DROP TABLE cliente



