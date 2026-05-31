INSERT INTO vehiculo(vehi_id, vehi_placa, vehi_tipo, vehi_fecha_paso, vehi_provincia, vehi_valor_peaje, vehi_tag)
VALUES (nextval( 'seq_vehiculo'), 'PBC-44', 'Carro', '2026-02-10', 'Pichincha', '1.0', 'TAG-9090')
INSERT INTO vehiculo (vehi_id, vehi_placa, vehi_tipo, vehi_fecha_paso, vehi_provincia, vehi_valor_peaje, vehi_tag_dispositivo)
VALUES (nextval('seq_vehiculo'), 'PBA-1111', 'AUTO', '2026-05-20', 'Pichincha', 1.00, 'TAG-9090');
INSERT INTO vehiculo (vehi_id, vehi_placa, vehi_tipo, vehi_fecha_paso, vehi_provincia, vehi_valor_peaje, vehi_tag_dispositivo)
VALUES (nextval('seq_vehiculo'), 'GBA-2222', 'CAMION', '2026-05-25', 'Guayas', 4.50, NULL);
INSERT INTO vehiculo (vehi_id, vehi_placa, vehi_tipo, vehi_fecha_paso, vehi_provincia, vehi_valor_peaje, vehi_tag_dispositivo)
VALUES (nextval('seq_vehiculo'), 'Pichincha', 'BUS', '2026-05-28', 'Pichincha', 2.00, 'TAG-1212');
INSERT INTO viaje_tren (tren_id, tren_nombre, tren_velocidad, tren_precio_boleto, tren_pasajeros, tren_destino)
VALUES (nextval('seq_viaje_tren'), 'Tren-001', 80.0, 5.0, 50, 'Latacunga');
INSERT INTO viaje_tren (tren_id, tren_nombre, tren_velocidad, tren_precio_boleto, tren_pasajeros, tren_destino)
VALUES (nextval('seq_viaje_tren'), 'Tren-002', 100.0, 10.0, 40, 'Ibarra');
INSERT INTO viaje_tren (tren_id, tren_nombre, tren_velocidad, tren_precio_boleto, tren_pasajeros, tren_destino)
VALUES (nextval('seq_viaje_tren'), 'Tren-003', 140.0, 4.0, 30, 'Quito');








