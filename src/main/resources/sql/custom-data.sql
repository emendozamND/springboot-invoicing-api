USE `bdd-facturacion-prod`;

TRUNCATE TABLE productos;

INSERT INTO productos (
    nombre,
    detalle,
    precio,
    fecha_creado,
    fecha_actualizado
)
VALUES
    ('Mouse inalámbrico Logitech M185',
     'Mouse óptico inalámbrico Logitech M185 con receptor USB y batería de larga duración.',
     349.90,
     '2025-07-07 10:00:00',
     '2025-07-07 10:00:00'),

    ('Teclado Mecánico Redragon K552',
     'Teclado mecánico RGB con switches Outemu Blue y estructura metálica.',
     1099.00,
     '2025-07-07 10:05:00',
     '2025-07-07 10:05:00'),

    ('Monitor Samsung 24"',
     'Monitor LED Full HD de 24 pulgadas con entrada HDMI y VGA.',
     2899.00,
     '2025-07-07 10:10:00',
     '2025-07-07 10:10:00'),

    ('Laptop Lenovo IdeaPad 3',
     'Laptop con procesador Intel Core i5, 16 GB RAM y SSD de 512 GB.',
     15999.00,
     '2025-07-07 10:15:00',
     '2025-07-07 10:15:00'),

    ('Disco SSD Kingston 1TB',
     'Unidad de estado sólido SATA de 1 TB para alto rendimiento.',
     1599.00,
     '2025-07-07 10:20:00',
     '2025-07-07 10:20:00'),

    ('Memoria RAM Kingston 16GB',
     'Memoria DDR4 de 16 GB a 3200 MHz para equipos de escritorio.',
     899.00,
     '2025-07-07 10:25:00',
     '2025-07-07 10:25:00'),

    ('Audífonos Sony WH-CH520',
     'Audífonos inalámbricos Bluetooth con hasta 50 horas de batería.',
     1299.00,
     '2025-07-07 10:30:00',
     '2025-07-07 10:30:00'),

    ('Webcam Logitech C920',
     'Webcam Full HD 1080p con micrófonos duales y enfoque automático.',
     1799.00,
     '2025-07-07 10:35:00',
     '2025-07-07 10:35:00'),

    ('Impresora HP Smart Tank 580',
     'Impresora multifuncional de tinta continua con conexión Wi-Fi.',
     4699.00,
     '2025-07-07 10:40:00',
     '2025-07-07 10:40:00'),

    ('No Break APC 1200VA',
     'Sistema de alimentación ininterrumpida para proteger equipos contra apagones.',
     3299.00,
     '2025-07-07 10:45:00',
     '2025-07-07 10:45:00');