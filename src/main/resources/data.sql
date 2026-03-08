-- Datos de prueba

-- Póliza Individual
INSERT INTO poliza (tipo, estado, fecha_inicio, fecha_fin, vigencia_meses, canon_mensual, prima_total, ipc_aplicado) 
VALUES ('INDIVIDUAL', 'ACTIVA', '2024-01-01', '2024-12-31', 12, 1000000, 12000000, 0);

INSERT INTO riesgo (poliza_id, asegurado, beneficiario, inmueble_direccion, estado, fecha_inicio) 
VALUES (1, 'Juan Pérez', 'María López', 'Calle 123 #45-67', 'ACTIVO', '2024-01-01');

-- Póliza Colectiva
INSERT INTO poliza (tipo, estado, fecha_inicio, fecha_fin, vigencia_meses, canon_mensual, prima_total, ipc_aplicado) 
VALUES ('COLECTIVA', 'ACTIVA', '2024-01-01', '2024-12-31', 12, 5000000, 60000000, 0);

INSERT INTO riesgo (poliza_id, asegurado, beneficiario, inmueble_direccion, estado, fecha_inicio) 
VALUES (2, 'Carlos Gómez', 'Inmobiliaria XYZ', 'Carrera 10 #20-30', 'ACTIVO', '2024-01-01');

INSERT INTO riesgo (poliza_id, asegurado, beneficiario, inmueble_direccion, estado, fecha_inicio) 
VALUES (2, 'Ana Martínez', 'Inmobiliaria XYZ', 'Avenida 5 #15-25', 'ACTIVO', '2024-02-01');

-- Póliza Cancelada
INSERT INTO poliza (tipo, estado, fecha_inicio, fecha_fin, vigencia_meses, canon_mensual, prima_total, ipc_aplicado) 
VALUES ('INDIVIDUAL', 'CANCELADA', '2023-01-01', '2023-12-31', 12, 800000, 9600000, 0);

INSERT INTO riesgo (poliza_id, asegurado, beneficiario, inmueble_direccion, estado, fecha_inicio, fecha_cancelacion) 
VALUES (3, 'Pedro Rodríguez', 'Laura Sánchez', 'Calle 50 #30-40', 'CANCELADO', '2023-01-01', '2023-06-15');
