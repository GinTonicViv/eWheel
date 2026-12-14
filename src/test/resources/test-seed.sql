-- Load after ewheel_ddl.sql into a fresh test database.
-- Dates and ids are fixed. Due-date tests should supply an explicit reference date.
SET NAMES utf8mb4;
SET @test_password = '$2y$04$0fpcktBgtrgfT9aU1yFl/e4adFbW2Uj4XMhGJzxwsZXsvXgfeAYKG'; -- fixture password: fixture-password

SET @v1 = UNHEX(LPAD('101', 32, '0')), @v2 = UNHEX(LPAD('102', 32, '0')),
    @v3 = UNHEX(LPAD('103', 32, '0')), @v4 = UNHEX(LPAD('104', 32, '0')),
    @v5 = UNHEX(LPAD('105', 32, '0')), @v6 = UNHEX(LPAD('106', 32, '0'));
SET @u1 = UNHEX(LPAD('201', 32, '0')), @u2 = UNHEX(LPAD('202', 32, '0')),
    @u3 = UNHEX(LPAD('203', 32, '0')), @u4 = UNHEX(LPAD('204', 32, '0')),
    @u5 = UNHEX(LPAD('205', 32, '0')), @u6 = UNHEX(LPAD('206', 32, '0'));
SET @a1 = UNHEX(LPAD('301', 32, '0')), @a2 = UNHEX(LPAD('302', 32, '0')),
    @a3 = UNHEX(LPAD('303', 32, '0')), @a4 = UNHEX(LPAD('304', 32, '0')),
    @a5 = UNHEX(LPAD('305', 32, '0')), @a6 = UNHEX(LPAD('306', 32, '0'));

-- The last two vehicles exercise missing history and the upper odometer boundary.
INSERT INTO `Vehicle`
    (uuid, name, licence_plate, category, is_active, kilometers, last_stk,
     next_oil_change_kilometers, next_oil_change_date, in_terrain)
VALUES
    (@v1, 'Škoda Octavia', 'BA101AA', 'OSO', TRUE, 75000.0, '2025-03-01', 90000.0, '2027-03-01', FALSE),
    (@v2, 'Ford Transit', 'KE102BB', 'DOD', TRUE, 45000.0, '2024-02-29', 45000.0, '2027-01-15', TRUE),
    (@v3, 'MAN TGL', 'PO103CC', 'NAK', TRUE, 240000.0, '2024-06-30', 255000.0, '2026-06-30', FALSE),
    (@v4, 'Škoda Octavia', 'ZA104DD', 'OSO', FALSE, 150000.5, '2021-12-13', NULL, NULL, FALSE),
    (@v5, 'Toyota Corolla', 'NR105EE', 'OSO', TRUE, 0.0, '2026-01-01', NULL, NULL, FALSE),
    (@v6, 'Renault Master', 'TT106FF', 'DOD', TRUE, 999999.9, '2025-12-31', NULL, NULL, FALSE);

-- Includes shared names, an inactive user, and a user without licence records.
INSERT INTO `User` (uuid, email, name, last_name, role, password, is_active, birthdate, created_at)
VALUES
    (@u1, 'admin@example.test', 'Ľubomír', 'Hronec', 'ADMIN', @test_password, TRUE, '1980-02-29', '2025-01-01 08:00:00'),
    (@u2, 'jana.one@example.test', 'Jana', 'Nováková', 'EMPLOYEE', @test_password, TRUE, '1990-05-21', '2025-01-01 08:00:00'),
    (@u3, 'jana.two@example.test', 'Jana', 'Nováková', 'EMPLOYEE', @test_password, TRUE, '1993-07-14', '2025-02-01 08:00:00'),
    (@u4, 'inactive@example.test', 'Peter', 'Varga', 'EMPLOYEE', @test_password, FALSE, '1975-12-31', '2025-01-02 08:00:00'),
    (@u5, 'nolicense@example.test', 'Eva', 'Šimková', 'EMPLOYEE', @test_password, TRUE, '2000-02-29', '2026-01-01 00:00:00'),
    (@u6, 'second.admin@example.test', 'Oto', 'Bielik', 'ADMIN', @test_password, TRUE, '1988-01-01', '2025-06-01 12:00:00');

-- Covers a missing street, an alphanumeric number, and two addresses in one city.
INSERT INTO `Address` (uuid, street, `Number`, `City`, zip)
VALUES
    (@a1, 'Hlavná', '1A', 'Košice', '04001'),
    (@a2, 'Hlavná', '9', 'Košice', '04001'),
    (@a3, NULL, '27', 'Čičmany', '01315'),
    (@a4, 'Námestie SNP', '12', 'Bratislava', '81101'),
    (@a5, 'Mierová', '54/2', 'Prešov', '08001'),
    (@a6, 'Štúrova', '5', 'Žilina', '01001');

-- Multiple contracts for one vehicle, open and closed contracts, and every contract type.
INSERT INTO `Vehicle_Contract`
    (uuid, Vehicle_id, contract_number, contract_type, provider, start_date, end_date,
     price, start_kilometers, end_kilometers)
VALUES
    (UNHEX(LPAD('401', 32, '0')), @v1, 'TEST-K01', 'PURCHASE', 'Auto Košice', '2020-01-01', NULL, 18990.00, 0.0, NULL),
    (UNHEX(LPAD('402', 32, '0')), @v2, 'TEST-K02', 'RENTAL', 'Flotila Východ', '2025-01-01', '2025-01-31', 400.25, 10000.0, 11200.5),
    (UNHEX(LPAD('403', 32, '0')), @v2, 'TEST-K03', 'LEASING', 'Flotila Východ', '2025-02-01', NULL, 599.90, 11200.5, NULL),
    (UNHEX(LPAD('404', 32, '0')), @v3, 'TEST-K04', 'PURCHASE', 'Nákladné vozidlá', '2021-07-01', NULL, 82000.00, 0.0, NULL),
    (UNHEX(LPAD('405', 32, '0')), @v4, 'TEST-K05', 'PURCHASE', 'Auto Žilina', '2018-03-01', '2025-05-15', 12000.00, 0.0, 150000.5),
    (UNHEX(LPAD('406', 32, '0')), @v4, 'TEST-K06', 'SELL', 'Auto Žilina', '2025-05-15', '2025-05-15', 3500.00, 150000.5, 150000.5),
    (UNHEX(LPAD('407', 32, '0')), @v5, 'TEST-K07', 'PURCHASE', 'Auto Nitra', '2026-01-01', NULL, 22990.00, 0.0, NULL);

-- Multiple oil changes, a same-day inspection, and every service category.
INSERT INTO `Vehicle_Service` (uuid, vehicle_id, title, title_optional, info, date)
VALUES
    (UNHEX(LPAD('501', 32, '0')), @v1, 'oil_change', NULL, 'Výmena oleja a filtra.', '2023-03-01'),
    (UNHEX(LPAD('502', 32, '0')), @v1, 'oil_change', NULL, 'Druhá výmena oleja.', '2025-03-01'),
    (UNHEX(LPAD('503', 32, '0')), @v1, 'technical_inspection_stk', NULL, 'Kontrola bez závad.', '2025-03-01'),
    (UNHEX(LPAD('504', 32, '0')), @v2, 'technical_inspection_stk', NULL, 'Kontrola vykonaná v priestupný deň.', '2024-02-29'),
    (UNHEX(LPAD('505', 32, '0')), @v2, 'oil_change', NULL, 'Výmena oleja.', '2025-01-15'),
    (UNHEX(LPAD('506', 32, '0')), @v2, 'brake_replacement', NULL, 'Výmena brzdových doštičiek.', '2025-08-03'),
    (UNHEX(LPAD('507', 32, '0')), @v3, 'oil_change', NULL, 'Výmena oleja.', '2024-06-30'),
    (UNHEX(LPAD('508', 32, '0')), @v3, 'emissions_test', NULL, 'Emisná kontrola.', '2024-06-30'),
    (UNHEX(LPAD('509', 32, '0')), @v3, 'gearbox_replacement', NULL, 'Výmena prevodovky.', '2025-09-10'),
    (UNHEX(LPAD('510', 32, '0')), @v4, 'technical_inspection_stk', NULL, 'Historická kontrola.', '2021-12-13'),
    (UNHEX(LPAD('511', 32, '0')), @v4, 'other', 'Výmena pneumatík', 'Sezónne prezutie.', '2025-05-02');

INSERT INTO `driving_licence_rights` (uuid, licenceCategory, user_id)
VALUES
    (UNHEX(LPAD('601', 32, '0')), 'AM', @u1),
    (UNHEX(LPAD('602', 32, '0')), 'A1', @u1),
    (UNHEX(LPAD('603', 32, '0')), 'A2', @u1),
    (UNHEX(LPAD('604', 32, '0')), 'A', @u1),
    (UNHEX(LPAD('605', 32, '0')), 'B1', @u2),
    (UNHEX(LPAD('606', 32, '0')), 'B', @u2),
    (UNHEX(LPAD('607', 32, '0')), 'BE', @u2),
    (UNHEX(LPAD('608', 32, '0')), 'C1', @u3),
    (UNHEX(LPAD('609', 32, '0')), 'C1E', @u3),
    (UNHEX(LPAD('610', 32, '0')), 'C', @u3),
    (UNHEX(LPAD('611', 32, '0')), 'CE', @u3),
    (UNHEX(LPAD('612', 32, '0')), 'D1', @u4),
    (UNHEX(LPAD('613', 32, '0')), 'D1E', @u4),
    (UNHEX(LPAD('614', 32, '0')), 'D', @u6),
    (UNHEX(LPAD('615', 32, '0')), 'DE', @u6),
    (UNHEX(LPAD('616', 32, '0')), 'T', @u6),
    (UNHEX(LPAD('617', 32, '0')), 'B', @u1);

-- More than one ten-row page. Includes tied start times, overnight trips, and all reasons and statuses.
INSERT INTO `Business_Trip`
    (uuid, reason, note, status, vehicle_id, user_id, start_date, end_date,
     start_address, destination_address, request_time)
VALUES
    (UNHEX(LPAD('701', 32, '0')), 'business_trip', 'Ranná porada', 'APPROVED', @v1, @u2, '2026-01-02 08:00:00', '2026-01-02 12:00:00', @a1, @a2, '2026-01-01 09:00:00'),
    (UNHEX(LPAD('702', 32, '0')), 'client_visit', NULL, 'PENDING', @v2, @u3, '2026-01-02 08:00:00', '2026-01-02 17:00:00', @a1, @a5, '2026-01-01 09:00:00'),
    (UNHEX(LPAD('703', 32, '0')), 'on_site_work', 'Kontrola na mieste', 'DENIED', @v1, @u2, '2026-01-03 08:30:00', '2026-01-03 10:00:00', @a4, @a6, '2026-01-02 10:00:00'),
    (UNHEX(LPAD('704', 32, '0')), 'transport_of_goods', 'Nočná preprava', 'APPROVED', @v3, @u3, '2026-01-04 23:30:00', '2026-01-05 01:15:00', @a5, @a3, '2026-01-03 06:00:00'),
    (UNHEX(LPAD('705', 32, '0')), 'training', 'Školenie', 'PENDING', @v5, @u1, '2026-01-05 08:00:00', '2026-01-05 16:00:00', @a6, @a4, '2026-01-03 11:10:00'),
    (UNHEX(LPAD('706', 32, '0')), 'service_maintenance', '', 'APPROVED', @v2, @u2, '2026-01-05 09:15:00', '2026-01-05 09:45:00', @a2, @a2, '2026-01-04 09:00:00'),
    (UNHEX(LPAD('707', 32, '0')), 'other', 'Historický záznam', 'APPROVED', @v4, @u4, '2024-12-31 13:15:00', '2024-12-31 14:15:00', @a6, @a3, '2024-12-30 20:00:00'),
    (UNHEX(LPAD('708', 32, '0')), 'business_trip', NULL, 'PENDING', @v1, @u2, '2026-01-06 00:00:00', '2026-01-06 01:00:00', @a1, @a5, '2026-01-05 23:59:59'),
    (UNHEX(LPAD('709', 32, '0')), 'client_visit', 'Návšteva', 'DENIED', @v5, @u6, '2026-01-06 12:00:00', '2026-01-06 15:00:00', @a4, @a3, '2026-01-05 11:00:00'),
    (UNHEX(LPAD('710', 32, '0')), 'training', NULL, 'APPROVED', @v2, @u3, '2026-01-07 08:00:00', '2026-01-07 14:00:00', @a1, @a2, '2026-01-05 12:00:00'),
    (UNHEX(LPAD('711', 32, '0')), 'transport_of_goods', 'Dodávka', 'PENDING', @v3, @u3, '2026-01-08 06:00:00', '2026-01-08 09:30:00', @a3, @a4, '2026-01-06 12:00:00'),
    (UNHEX(LPAD('712', 32, '0')), 'on_site_work', NULL, 'APPROVED', @v1, @u6, '2026-01-08 08:00:00', '2026-01-08 16:00:00', @a4, @a5, '2026-01-07 12:00:00');

-- More than one page. Includes tied timestamps and every activity status.
INSERT INTO `Activity_Logging` (uuid, body, user_id, status, created_at)
VALUES
    (UNHEX(LPAD('801', 32, '0')), 'Prihlásenie správcu.', @u1, 'LOGIN', '2026-01-01 08:00:00'),
    (UNHEX(LPAD('802', 32, '0')), 'Prihlásenie používateľa.', @u2, 'LOGIN', '2026-01-01 08:00:00'),
    (UNHEX(LPAD('803', 32, '0')), 'Nová žiadosť.', @u2, 'CREATED', '2026-01-01 09:00:00'),
    (UNHEX(LPAD('804', 32, '0')), 'Nová žiadosť.', @u3, 'CREATED', '2026-01-01 09:00:00'),
    (UNHEX(LPAD('805', 32, '0')), 'Potvrdenie žiadosti.', @u1, 'APPROVED', '2026-01-01 09:30:00'),
    (UNHEX(LPAD('806', 32, '0')), 'Žiadosť bola zamietnutá.', @u6, 'DENIED', '2026-01-02 10:30:00'),
    (UNHEX(LPAD('807', 32, '0')), 'Zmena údajov používateľa.', @u1, 'UPDATED', '2026-01-03 12:00:00'),
    (UNHEX(LPAD('808', 32, '0')), 'Prihlásenie pred deaktiváciou.', @u4, 'LOGIN', '2024-12-30 20:00:00'),
    (UNHEX(LPAD('809', 32, '0')), 'Nová nočná preprava.', @u3, 'CREATED', '2026-01-03 06:00:00'),
    (UNHEX(LPAD('810', 32, '0')), 'Potvrdenie prepravy.', @u6, 'APPROVED', '2026-01-03 06:30:00'),
    (UNHEX(LPAD('811', 32, '0')), 'Úprava vozidla.', @u6, 'UPDATED', '2026-01-04 12:00:00'),
    (UNHEX(LPAD('812', 32, '0')), 'Nová žiadosť tesne pred polnocou.', @u2, 'CREATED', '2026-01-05 23:59:59');
