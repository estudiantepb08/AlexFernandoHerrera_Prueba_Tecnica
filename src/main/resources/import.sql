INSERT INTO polizas (id, tipo, estado, canon_mensual, prima, fecha_inicio, fecha_fin, create_at) VALUES (1, 'COLECTIVA', 'ACTIVA', 1000.0, 5000.0, '2023-01-01', '2024-01-01', '2023-01-01');
INSERT INTO polizas (id, tipo, estado, canon_mensual, prima, fecha_inicio, fecha_fin, create_at) VALUES (2, 'INDIVIDUAL', 'ACTIVA', 500.0, 2500.0, '2023-01-01', '2024-01-01', '2023-01-01');
INSERT INTO polizas (id, tipo, estado, canon_mensual, prima, fecha_inicio, fecha_fin, create_at) VALUES (3, 'COLECTIVA', 'CANCELADA', 1500.0, 7500.0, '2024-01-01', '2025-01-01', '2024-01-01');
INSERT INTO riesgos (id, poliza_id, estado) VALUES (1, 1, 'ACTIVO');
INSERT INTO riesgos (id, poliza_id, estado) VALUES (2, 1, 'ACTIVO');
INSERT INTO riesgos (id, poliza_id, estado) VALUES (3, 2, 'ACTIVO');