
USE comercialfacildb;

-- Usuario administrador de demostracion
INSERT INTO usuario
(nombre, usuario, contrasenaHash, rol, estado)
VALUES (
    'Administrador Demo',
    'admin_demo',
    '$2a$12$abcdefghijklmnopqrstuuPq8Z41Bh/t1zrztU1jfHAzWks4OYzwO',
    'ADMINISTRADOR',
    TRUE
);

-- Configuracion inicial del comercio
INSERT INTO configuracion
(idConfiguracion, nombreComercio, direccion, moneda)
VALUES (
    1,
    'Comercial Facil Demo',
    'Lima, Peru',
    'PEN'
);

-- Productos ficticios
INSERT INTO producto
(codigo, nombre, precio, stock, stockMinimo, estado)
VALUES
('P001', 'Teclado USB', 45.00, 20, 5, TRUE),
('P002', 'Mouse optico', 25.00, 30, 5, TRUE),
('P003', 'Monitor LED', 450.00, 10, 3, TRUE),
('P004', 'Memoria USB 32GB', 30.00, 25, 5, TRUE),
('P005', 'Audifonos', 65.00, 15, 5, TRUE);
