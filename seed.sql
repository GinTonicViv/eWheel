-- Testovacie dáta pre eWheel (zodpovedá ewheel_ddl.sql)
-- Skript je opakovane spustiteľný: najprv vymaže dáta (v poradí podľa cudzích kľúčov).
-- Spustenie:
--   docker exec -i ewheel-mysql-1 mysql -uroot -p<ROOT_PASSWORD> <DB_NAME> < seed.sql
SET NAMES utf8mb4;

DELETE
FROM `Business_Trip`;
DELETE
FROM `Activity_Logging`;
DELETE
FROM `driving_licence_rights`;
DELETE
FROM `Vehicle_Service`;
DELETE
FROM `Vehicle_Contract`;
DELETE
FROM `Address`;
DELETE
FROM `User`;
DELETE
FROM `Vehicle`;

-- UUID pomocné premenné (BINARY(16))
-- Vozidlá
SET @v1 = UNHEX(REPLACE('0b854872-23c8-4838-929a-081211132f46', '-', ''));
SET @v2 = UNHEX(REPLACE('3ea89cd4-0026-4ed1-ba7b-9e4592aa828b', '-', ''));
SET @v3 = UNHEX(REPLACE('fd5ca77f-2a06-4de3-bba6-ad38a47e53c2', '-', ''));
SET @v4 = UNHEX(REPLACE('137ebde3-9881-4cc8-b17b-96cc5e222df3', '-', ''));
SET @v5 = UNHEX(REPLACE('5af12545-d079-43c3-90c2-bea0634b8b88', '-', ''));
-- Používatelia
SET @u1 = UNHEX(REPLACE('e6c80cbb-dffc-433c-9837-15f1b981c007', '-', ''));
SET @u2 = UNHEX(REPLACE('6146921e-d87d-419f-a9da-5352a4a6229d', '-', ''));
SET @u3 = UNHEX(REPLACE('a1b2c3d4-1111-4a2b-8c3d-000000000003', '-', ''));
SET @u4 = UNHEX(REPLACE('a1b2c3d4-1111-4a2b-8c3d-000000000004', '-', ''));
-- Adresy
SET @a1 = UNHEX(REPLACE('01809dec-9733-4665-8893-25656a89309d', '-', ''));
SET @a2 = UNHEX(REPLACE('b141e241-cceb-4b31-a697-578cd5b0bc5b', '-', ''));
SET @a3 = UNHEX(REPLACE('1634fb7c-38dc-4114-810c-72f6a5c13b14', '-', ''));
SET @a4 = UNHEX(REPLACE('d33199e6-b23f-4e08-8591-70d89822de3d', '-', ''));
SET @a5 = UNHEX(REPLACE('d33199e6-b23f-4e08-8591-70d89822de40', '-', ''));

-- 1) Vozidlá
INSERT INTO `Vehicle`
(`uuid`, `name`, `licence_plate`, `category`, `is_active`,
 `kilometers`, `last_stk`, `next_oil_change_kilometers`, `next_oil_change_date`, `in_terrain`)
VALUES (@v1, 'Škoda Octavia', 'PO123AB', 'OSO', TRUE, 84250.5, '2025-09-15', 90000.0, '2026-12-01', FALSE),
       (@v2, 'VW Transporter', 'PO456CD', 'NAK', TRUE, 152300.0, '2026-02-10', 160000.0, '2027-01-15', FALSE),
       (@v3, 'Ford Focus', 'KE789EF', 'OSO', TRUE, 61400.2, '2026-05-20', 70000.0, '2027-03-10', FALSE),
       (@v4, 'Renault Master', 'PO321GH', 'DOD', FALSE, 198750.8, '2025-03-01', 200000.0, '2026-08-30', FALSE),
       (@v5, 'Toyota Corolla', 'BA654IJ', 'OSO', TRUE, 23100.0, '2026-07-12', 30000.0, '2027-06-01', FALSE);

-- 2) Zmluvy k vozidlám (contract_type: PURCHASE, LEASING, RENTAL; SELL je v DDL, ale nie v Java ContractType)
INSERT INTO `Vehicle_Contract`
(`uuid`, `Vehicle_id`, `contract_number`, `contract_type`, `provider`,
 `start_date`, `end_date`, `price`, `start_kilometers`, `end_kilometers`)
VALUES (UNHEX(REPLACE('c0000001-0000-4000-8000-000000000001', '-', '')), @v1, 'KZ-2022-0001', 'PURCHASE',
        'Auto Prešov s.r.o.',
        '2022-03-01', NULL, 21500.00, 0.0, NULL),
       (UNHEX(REPLACE('c0000001-0000-4000-8000-000000000002', '-', '')), @v2, 'LS-2023-0145', 'LEASING',
        'VÚB Leasing a.s.',
        '2023-01-15', '2027-01-14', 38900.00, 12000.0, NULL),
       (UNHEX(REPLACE('c0000001-0000-4000-8000-000000000003', '-', '')), @v3, 'RN-2025-0310', 'RENTAL',
        'Hertz Slovensko',
        '2025-05-01', '2026-04-30', 5400.00, 40000.0, 61400.2),
       (UNHEX(REPLACE('c0000001-0000-4000-8000-000000000004', '-', '')), @v4, 'LS-2021-0099', 'LEASING',
        'Slovenská sporiteľňa Leasing',
        '2021-09-01', '2026-08-31', 31200.00, 0.0, 198750.8),
       (UNHEX(REPLACE('c0000001-0000-4000-8000-000000000005', '-', '')), @v5, 'LS-2024-0412', 'LEASING',
        'Tatra Leasing',
        '2024-07-01', '2028-06-30', 24300.00, 0.0, NULL);

-- 3) Servis / opravy (title: 'Oil change', 'Technical inspection (STK)', 'Emissions test',
--    'Brake replacement', 'Gearbox replacement', 'Other')
INSERT INTO `Vehicle_Service`
    (`uuid`, `vehicle_id`, `title`, `title_optional`, `info`, `date`)
VALUES (UNHEX(REPLACE('d0000001-0000-4000-8000-000000000001', '-', '')), @v1, 'Oil change', NULL,
        'Výmena oleja a olejového filtra, kontrola kvapalín.', '2025-12-02'),
       (UNHEX(REPLACE('d0000001-0000-4000-8000-000000000002', '-', '')), @v1, 'Technical inspection (STK)', NULL,
        'Technická kontrola bez závad.', '2025-09-15'),
       (UNHEX(REPLACE('d0000001-0000-4000-8000-000000000003', '-', '')), @v2, 'Brake replacement', NULL,
        'Výmena predných brzdových kotúčov a platničiek.', '2026-03-18'),
       (UNHEX(REPLACE('d0000001-0000-4000-8000-000000000004', '-', '')), @v3, 'Emissions test', NULL,
        'Emisná kontrola, vyhovuje.', '2026-05-20'),
       (UNHEX(REPLACE('d0000001-0000-4000-8000-000000000005', '-', '')), @v4, 'Gearbox replacement', NULL,
        'Výmena prevodovky po poruche, náhradná prevodovka.', '2025-11-10'),
       (UNHEX(REPLACE('d0000001-0000-4000-8000-000000000006', '-', '')), @v5, 'Other', 'Výmena pneumatík',
        'Prezutie na zimné pneumatiky vrátane vyváženia.', '2026-11-05');

-- 4) Používatelia (heslo je len zástupný text, nie skutočný hash)
INSERT INTO `User`
(`uuid`, `email`, `name`, `last_name`, `role`, `password`, `is_active`, `birthdate`, `created_at`)
VALUES (@u1, 'jan.novak@ewheel.sk', 'Ján', 'Novák', 'ADMIN', 'test-heslo', TRUE, '1985-04-12', NOW()),
       (@u2, 'eva.kovacova@ewheel.sk', 'Eva', 'Kováčová', 'EMPLOYEE', 'test-heslo', TRUE, '1992-09-30', NOW()),
       (@u3, 'peter.horvath@ewheel.sk', 'Peter', 'Horváth', 'EMPLOYEE', 'test-heslo', TRUE, '1988-01-22', NOW()),
       (@u4, 'maria.szabova@ewheel.sk', 'Mária', 'Szabová', 'EMPLOYEE', 'test-heslo', FALSE, '1995-06-08', NOW());

-- 5) Vodičské oprávnenia
INSERT INTO `driving_licence_rights` (`uuid`, `category`, `user_id`)
VALUES (UNHEX(REPLACE('2f1c7a3e-5b84-4d1a-9c6e-8a0b3d7e4f21', '-', '')), 'B', @u1),
       (UNHEX(REPLACE('7d9e4b62-1a35-4c8f-b2d0-6e5f9a1c3b47', '-', '')), 'C', @u1),
       (UNHEX(REPLACE('c4a8e215-9f63-47b0-8d1e-3b7a2f6c9d58', '-', '')), 'B', @u2),
       (UNHEX(REPLACE('e0000001-0000-4000-8000-000000000004', '-', '')), 'B', @u3),
       (UNHEX(REPLACE('e0000001-0000-4000-8000-000000000005', '-', '')), 'C1', @u3),
       (UNHEX(REPLACE('e0000001-0000-4000-8000-000000000006', '-', '')), 'B', @u4);

-- 6) Adresy (bez regiónu, stĺpec bol z DDL odstránený)
INSERT INTO `Address` (`uuid`, `street`, `Number`, `City`, `zip`)
VALUES (@a1, 'Hlavná', '12', 'Prešov', '08001'),
       (@a2, 'Hviezdoslavovo námestie', '5', 'Bratislava', '81102'),
       (@a3, 'Hlavná', '30', 'Košice', '04001'),
       (@a4, 'Námestie slobody', '2', 'Žilina', '01001'),
       (@a5, NULL, '15', 'Poprad', '05801');

-- 7) Logy aktivít
INSERT INTO `Activity_Logging` (`uuid`, `body`, `user_id`, `status`, `created_at`)
VALUES (UNHEX(REPLACE('f0000001-0000-4000-8000-000000000001', '-', '')), 'Používateľ sa prihlásil.', @u1, 'LOGIN',
        '2026-11-01 07:55:00'),
       (UNHEX(REPLACE('f0000001-0000-4000-8000-000000000002', '-', '')), 'Vytvorená žiadosť o výjazd.', @u2, 'CREATED',
        '2026-11-02 09:10:00'),
       (UNHEX(REPLACE('f0000001-0000-4000-8000-000000000003', '-', '')), 'Výjazd bol schválený.', @u1, 'APPROVED',
        '2026-11-02 10:00:00'),
       (UNHEX(REPLACE('f0000001-0000-4000-8000-000000000004', '-', '')), 'Výjazd bol zamietnutý.', @u1, 'DENIED',
        '2026-11-09 11:30:00'),
       (UNHEX(REPLACE('f0000001-0000-4000-8000-000000000005', '-', '')), 'Vozidlo Renault Master bolo deaktivované.',
        @u1, 'UPDATED', '2026-09-01 14:00:00'),
       (UNHEX(REPLACE('f0000001-0000-4000-8000-000000000006', '-', '')), 'Používateľ Mária Szabová bol deaktivovaný.',
        @u1, 'UPDATED', '2026-10-15 08:20:00');

-- 8) Výjazdy (status: pending, approved, denied)
INSERT INTO `Business_Trip`
(`uuid`, `reason`, `note`, `status`, `vehicle_id`, `user_id`,
 `start_date`, `end_date`, `start_address`, `destination_address`, `request_time`)
VALUES (UNHEX(REPLACE('9c28f8fb-a925-4c01-90ca-295ebfcce546', '-', '')), 'business_trip', 'Porada na centrále',
        'approved',
        @v1, @u1, '2026-11-03 07:30:00', '2026-11-03 18:00:00', @a1, @a2, '2026-10-28 09:14:00'),
       (UNHEX(REPLACE('a9dda5d4-30dc-4af5-b041-2e06f5dec457', '-', '')), 'client_visit', 'Návšteva klienta', 'approved',
        @v3, @u2, '2026-11-05 08:00:00', '2026-11-05 16:30:00', @a1, @a3, '2026-11-02 14:37:00'),
       (UNHEX(REPLACE('39879832-ff1b-4b46-a3b0-05cdf7e6b4f9', '-', '')), 'transport_of_goods', 'Prevoz materiálu',
        'approved',
        @v2, @u2, '2026-11-07 06:00:00', '2026-11-07 14:00:00', @a3, @a4, '2026-11-06 11:52:00'),
       (UNHEX(REPLACE('840f092e-cc0c-4818-a439-ce4acba077f9', '-', '')), 'training', 'Školenie zamestnancov', 'pending',
        @v5, @u1, '2026-11-14 08:00:00', '2026-11-15 17:00:00', @a1, @a4, '2026-11-05 16:08:00'),
       (UNHEX(REPLACE('b0c3122c-89fc-4690-9206-e2977e6c9f93', '-', '')), 'on_site_work', 'Montáž na mieste', 'denied',
        @v1, @u2, '2026-11-10 09:00:00', '2026-11-10 15:00:00', @a2, @a3, '2026-11-08 10:26:00'),
       (UNHEX(REPLACE('570e9c7b-d920-4b47-a232-a2589e2c3fe8', '-', '')), 'service_maintenance', NULL, 'pending',
        @v2, @u1, '2026-11-18 07:00:00', '2026-11-18 12:00:00', @a1, @a1, '2026-11-13 13:43:00'),
       (UNHEX(REPLACE('db41f967-5526-4af6-a28b-c9074219306e', '-', '')), 'business_trip', 'Rokovanie s partnerom',
        'approved',
        @v1, @u1, '2026-11-12 07:00:00', '2026-11-12 17:00:00', @a1, @a2, '2026-11-05 08:55:00'),
       (UNHEX(REPLACE('2cab4ce8-1a47-4f5a-a85e-1baa672b9bcd', '-', '')), 'client_visit', 'Prezentácia u klienta',
        'approved',
        @v3, @u2, '2026-11-13 08:30:00', '2026-11-13 15:00:00', @a1, @a3, '2026-11-10 15:19:00'),
       (UNHEX(REPLACE('26434eb3-7a58-4a5a-992b-f96cd73c18d3', '-', '')), 'transport_of_goods', 'Dodávka tovaru',
        'approved',
        @v2, @u3, '2026-11-16 06:00:00', '2026-11-16 13:00:00', @a3, @a4, '2026-11-12 12:04:00'),
       (UNHEX(REPLACE('46091449-0a22-4c60-baf2-0ec4b2d0525e', '-', '')), 'training', 'Odborné školenie', 'approved',
        @v5, @u1, '2026-11-19 08:00:00', '2026-11-19 16:00:00', @a1, @a2, '2026-11-09 09:48:00'),
       (UNHEX(REPLACE('b0000001-0000-4000-8000-000000000011', '-', '')), 'other', 'Vybavovanie na úrade', 'pending',
        @v3, @u3, '2026-12-05 09:00:00', '2026-12-05 14:00:00', @a5, @a1, '2026-12-03 11:15:00'),
       (UNHEX(REPLACE('b0000001-0000-4000-8000-000000000012', '-', '')), 'business_trip', 'Konferencia', 'pending',
        @v1, @u3, '2026-12-08 06:30:00', '2026-12-09 19:00:00', @a1, @a2, '2026-11-30 16:32:00');
