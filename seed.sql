-- Ukážkové dáta pre lokálnu databázu eWheel. Spúšťajte až po ewheel_ddl.sql.
-- Opakované načítanie obnoví ukážkové záznamy podľa ich identifikátorov.
-- Prihlasovacie údaje k ukážkovým účtom sú v DEMO_ACCOUNTS.md.
SET NAMES utf8mb4;
SET @dnes = CURRENT_DATE;
SET @mesiac = DATE_SUB(@dnes, INTERVAL (DAYOFMONTH(@dnes) - 1) DAY);
START TRANSACTION;

-- UUID pomocné premenné (BINARY(16))
-- Vozidlá
SET @v1 = UNHEX('f881153740884c6b8bd05048a94d0ac1');
SET @v2 = UNHEX('11cb0dd15de34f98a10c09c2594d25ad');
SET @v3 = UNHEX('826036930d1042af8d36ae9cc53ea5c8');
SET @v4 = UNHEX('e4fdfa0867e64886a8f75c398c38ad77');
SET @v5 = UNHEX('61bb264bada24eeaa1ae7ebab38f0bd3');
-- Používatelia
SET @u1 = UNHEX('faa480d650fc470e902b7a3927967474');
SET @u2 = UNHEX('ba226fa84a3945aba603f9ba7ec79c1c');
SET @u3 = UNHEX('2b50af6217814befb8551cab6448209e');
SET @u4 = UNHEX('db95406d9d2d4aff90e79c1404a4d0a7');
-- Adresy
SET @a1 = UNHEX('44003d51a77248e89f72322d117650ae');
SET @a2 = UNHEX('fbedf51b84cb4224811013f5325ab8b4');
SET @a3 = UNHEX('4403760f43764673a113cb904edb88b4');
SET @a4 = UNHEX('f615da554f3d4be2871b7cb6311bf327');
SET @a5 = UNHEX('c7e3450d82ca4de1af3dff14d1264a08');

SET @u5 = UNHEX('59739a25db464abfbee49d34b4c8cc07');
SET @u6 = UNHEX('f29dbb42396c449486424399588e762e');
SET @u7 = UNHEX('e28a6cb8576f42df85e74776a3851c78');
SET @u8 = UNHEX('c5421dd917a94f939fdf31932462d30e');
SET @u9 = UNHEX('4d54b5abf6dd4a5dbbedb8a9d12a0c87');
SET @u10 = UNHEX('38907f867ada410c9d2816a55d44c501');
SET @u11 = UNHEX('1e1e3bea33aa441eb04e391bab1d0326');
SET @u12 = UNHEX('b3da1d690e8d460483281a1fc4da3b03');
SET @u13 = UNHEX('69fad78ddc4b4972a7c8efe8e9d72764');
SET @u14 = UNHEX('37b72808a6cf4e51a5a2c77f563246df');
SET @v6 = UNHEX('96e0c6ebd4e44b739ff654d5fafb54ef');
SET @v7 = UNHEX('7b1214d938384d4293917331a31fa68f');
SET @v8 = UNHEX('f23d037112384a7ea8406284b367d53a');
SET @v9 = UNHEX('c3324d6b2da24c57ac5a35fa1d819721');
SET @v10 = UNHEX('365b217e9fc54bc388c27545666a17b0');
SET @v11 = UNHEX('9192130cccaa4a1da36d8f0bd2a2cde5');
SET @a6 = UNHEX('d373cf9330d642a9972540da328af741');
SET @a7 = UNHEX('d2f219b766264e04a8921f024b4865e6');
SET @a8 = UNHEX('3d601a7aa3004ff9bbbe7f8ece0ec397');
SET @a9 = UNHEX('10aa371c8a694017b9ae3b7907f2c0e5');

-- 1) Vozidlá
INSERT INTO `Vehicle`
(`uuid`, `name`, `licence_plate`, `category`, `is_active`,
 `kilometers`, `last_stk`, `next_oil_change_kilometers`, `next_oil_change_date`, `in_terrain`)
VALUES (@v1, 'Škoda Octavia', 'PO123AB', 'OSO', TRUE, 84250.5, (@dnes - INTERVAL 9 MONTH), 99250.5, ((@dnes - INTERVAL 10 MONTH) + INTERVAL 2 YEAR), FALSE),
       (@v2, 'VW Transporter', 'PO456CD', 'NAK', TRUE, 162300.0, (@dnes - INTERVAL 11 MONTH), 160000.0, ((@dnes - INTERVAL 9 MONTH) + INTERVAL 2 YEAR), FALSE),
       (@v3, 'Ford Focus', 'KE789EF', 'OSO', TRUE, 61400.2, (@dnes - INTERVAL 27 MONTH), 70000.0, ((@dnes - INTERVAL 8 MONTH) + INTERVAL 2 YEAR), FALSE),
       (@v4, 'Renault Master', 'PO321GH', 'DOD', FALSE, 198750.8, '2025-03-01', 200000.0, '2026-08-30', FALSE),
       (@v5, 'Toyota Corolla', 'BA654IJ', 'OSO', TRUE, 23100.0, (@dnes - INTERVAL 28 MONTH), 30000.0, ((@dnes - INTERVAL 26 MONTH) + INTERVAL 2 YEAR), FALSE),
       (@v6, 'Kia Ceed', 'BB206AB', 'OSO', TRUE, 38400.0, (@dnes - INTERVAL 10 MONTH), 47500.0, ((@dnes - INTERVAL 25 MONTH) + INTERVAL 2 YEAR), FALSE),
       (@v7, 'Mercedes-Benz Sprinter', 'ZA207BC', 'DOD', TRUE, 97250.0, (@dnes - INTERVAL 13 MONTH), 108000.0, ((@dnes - INTERVAL 5 MONTH) + INTERVAL 2 YEAR), TRUE),
       (@v8, 'Iveco Daily', 'TN208CD', 'NAK', TRUE, 186000.0, (@dnes - INTERVAL 14 MONTH), 198000.0, ((@dnes - INTERVAL 12 MONTH) + INTERVAL 2 YEAR), FALSE),
       (@v9, 'Fiat Ducato', 'NR209DE', 'DOD', FALSE, 212850.0, (@dnes - INTERVAL 30 MONTH), NULL, NULL, FALSE),
       (@v10, 'Škoda Fabia', 'KE210EF', 'OSO', TRUE, 350.0, (@dnes - INTERVAL 1 MONTH), NULL, NULL, FALSE),
       (@v11, 'Peugeot Boxer', 'TT211FG', 'DOD', TRUE, 76100.0, (@dnes - INTERVAL 12 MONTH), 86500.0, ((@dnes - INTERVAL 4 MONTH) + INTERVAL 2 YEAR), FALSE) AS demo
ON DUPLICATE KEY UPDATE
    `name` = demo.`name`,
    `licence_plate` = demo.`licence_plate`,
    `category` = demo.`category`,
    `is_active` = demo.`is_active`,
    `kilometers` = demo.`kilometers`,
    `last_stk` = demo.`last_stk`,
    `next_oil_change_kilometers` = demo.`next_oil_change_kilometers`,
    `next_oil_change_date` = demo.`next_oil_change_date`,
    `in_terrain` = demo.`in_terrain`;

-- 2) Zmluvy k vozidlám (contract_type: PURCHASE, LEASING, RENTAL, SELL)
INSERT INTO `Vehicle_Contract`
(`uuid`, `Vehicle_id`, `contract_number`, `contract_type`, `provider`,
 `start_date`, `end_date`, `price`, `start_kilometers`, `end_kilometers`)
VALUES (UNHEX('9d07952007474621844c7a9f62792229'), @v1, 'KZ-2022-0001', 'PURCHASE',
        'Auto Prešov s.r.o.',
        '2022-03-01', NULL, 21500.00, 0.0, NULL),
       (UNHEX('6180a215be4241e595f65847b733caa0'), @v2, 'LS-2023-0145', 'LEASING',
        'VÚB Leasing a.s.',
        '2023-01-15', '2027-01-14', 38900.00, 12000.0, NULL),
       (UNHEX('61c0c4f2e920490fa26a9d835b7102ad'), @v3, 'RN-2025-0310', 'RENTAL',
        'Hertz Slovensko',
        '2025-05-01', '2026-04-30', 5400.00, 40000.0, 61400.2),
       (UNHEX('61a5ce00975945a98d20a4a2496beccd'), @v4, 'LS-2021-0099', 'LEASING',
        'Slovenská sporiteľňa Leasing',
        '2021-09-01', '2026-08-31', 31200.00, 0.0, 198750.8),
       (UNHEX('0e1fe207fbf94fc4b52df405f5d034fc'), @v5, 'LS-2024-0412', 'LEASING',
        'Tatra Leasing',
        '2024-07-01', '2028-06-30', 24300.00, 0.0, NULL),
       (UNHEX('21062fcbf3114a7e8f71f9d096485638'), @v6, 'DEMO-K06', 'PURCHASE', 'Autocentrum Bystrica', (@dnes - INTERVAL 42 MONTH), NULL, 17490.00, 0.0, NULL),
       (UNHEX('f6b6064717234248b20d1de6b1502a90'), @v7, 'DEMO-K07', 'RENTAL', 'Prenájom Dodávok Žilina', (@dnes - INTERVAL 25 MONTH), (@dnes - INTERVAL 1 MONTH), 12500.00, 60000.0, 95000.0),
       (UNHEX('6b926cc67c7b4aff84150b20f630111e'), @v7, 'DEMO-K08', 'LEASING', 'Flotila Sever', (@dnes - INTERVAL 1 MONTH), NULL, 21000.00, 95000.0, NULL),
       (UNHEX('c1e1212e84d042d7a0e4ae7096c71f45'), @v8, 'DEMO-K09', 'PURCHASE', 'Úžitkové vozidlá Trenčín', (@dnes - INTERVAL 48 MONTH), NULL, 35500.00, 45000.0, NULL),
       (UNHEX('1062a90330334cd19b868b258f6affd7'), @v9, 'DEMO-K10', 'SELL', 'Autobazár Pod Zoborom', (@dnes - INTERVAL 3 MONTH), (@dnes - INTERVAL 3 MONTH), 8300.00, 212850.0, 212850.0),
       (UNHEX('a5feaf057b924bad839e17fbdfbeda08'), @v10, 'DEMO-K11', 'PURCHASE', 'Košické autocentrum', (@dnes - INTERVAL 1 MONTH), NULL, 15390.00, 0.0, NULL),
       (UNHEX('25707f14206e41b5b60996831cda96fa'), @v11, 'DEMO-K12', 'LEASING', 'Západoslovenská flotila', (@dnes - INTERVAL 24 MONTH), NULL, 27000.00, 25000.0, NULL) AS demo
ON DUPLICATE KEY UPDATE
    `Vehicle_id` = demo.`Vehicle_id`,
    `contract_number` = demo.`contract_number`,
    `contract_type` = demo.`contract_type`,
    `provider` = demo.`provider`,
    `start_date` = demo.`start_date`,
    `end_date` = demo.`end_date`,
    `price` = demo.`price`,
    `start_kilometers` = demo.`start_kilometers`,
    `end_kilometers` = demo.`end_kilometers`;

-- 3) Servis / opravy (title: 'oil_change', 'technical_inspection_stk', 'emissions_test',
--    'brake_replacement', 'gearbox_replacement', 'other')
INSERT INTO `Vehicle_Service`
    (`uuid`, `vehicle_id`, `title`, `title_optional`, `info`, `date`)
VALUES (UNHEX('6bfd6c13de9c45ec88a4bca1bf348362'), @v1, 'oil_change', NULL,
        'Výmena oleja a olejového filtra, kontrola kvapalín.', (@dnes - INTERVAL 10 MONTH)),
       (UNHEX('03cd8eced7a640009470f99943eaa4af'), @v1, 'technical_inspection_stk', NULL,
        'Technická kontrola bez závad.', (@dnes - INTERVAL 9 MONTH)),
       (UNHEX('8615672a4ca94dc299398ac422d87976'), @v2, 'brake_replacement', NULL,
        'Výmena predných brzdových kotúčov a platničiek.', '2026-03-18'),
       (UNHEX('3c9fc9c34bbd47a69dbad35901811133'), @v3, 'emissions_test', NULL,
        'Emisná kontrola, vyhovuje.', '2026-05-20'),
       (UNHEX('a598098601df429d92d664bd83600585'), @v4, 'gearbox_replacement', NULL,
        'Výmena prevodovky po poruche, náhradná prevodovka.', '2025-11-10'),
       (UNHEX('e19f92dd7b844aa29a117884d9bc994d'), @v5, 'other', 'Výmena pneumatík',
        'Prezutie na zimné pneumatiky vrátane vyváženia.', '2026-11-05'),
       (UNHEX('c26298ba4118452a83c4032f20c7a01c'), @v2, 'oil_change', NULL, 'Výmena oleja a olejového filtra.', (@dnes - INTERVAL 9 MONTH)),
       (UNHEX('b3a85d9a8fb04fb3b0c2b5d9b722090a'), @v2, 'technical_inspection_stk', NULL, 'Pravidelná technická kontrola.', (@dnes - INTERVAL 11 MONTH)),
       (UNHEX('5befa877f3f44c87a49d7b36fcfe59d2'), @v3, 'oil_change', NULL, 'Výmena oleja a olejového filtra.', (@dnes - INTERVAL 8 MONTH)),
       (UNHEX('aafad66c5e594207ae4c5d925bd254f2'), @v3, 'technical_inspection_stk', NULL, 'Pravidelná technická kontrola.', (@dnes - INTERVAL 27 MONTH)),
       (UNHEX('09f5675896da4ffea2d4a020f5d331f1'), @v5, 'oil_change', NULL, 'Výmena oleja a olejového filtra.', (@dnes - INTERVAL 26 MONTH)),
       (UNHEX('8c65e6e619ef49a0930b675de71df130'), @v5, 'technical_inspection_stk', NULL, 'Pravidelná technická kontrola.', (@dnes - INTERVAL 28 MONTH)),
       (UNHEX('9169bbe53c884fbdad6847b278e49cb8'), @v6, 'oil_change', NULL, 'Výmena oleja a olejového filtra.', (@dnes - INTERVAL 25 MONTH)),
       (UNHEX('962392de7f644093ae0b0b023ee44abb'), @v6, 'technical_inspection_stk', NULL, 'Pravidelná technická kontrola.', (@dnes - INTERVAL 10 MONTH)),
       (UNHEX('fd906262b004408ca4621174c729c379'), @v7, 'oil_change', NULL, 'Výmena oleja a olejového filtra.', (@dnes - INTERVAL 5 MONTH)),
       (UNHEX('a71ba99ce234439cbc4c75441f5d5ec1'), @v7, 'technical_inspection_stk', NULL, 'Pravidelná technická kontrola.', (@dnes - INTERVAL 13 MONTH)),
       (UNHEX('88141d7825c74deaaf4e652db007c420'), @v8, 'oil_change', NULL, 'Výmena oleja a olejového filtra.', (@dnes - INTERVAL 12 MONTH)),
       (UNHEX('9d997e894d6f47e4b2f039bea6bcb93c'), @v8, 'technical_inspection_stk', NULL, 'Pravidelná technická kontrola.', (@dnes - INTERVAL 14 MONTH)),
       (UNHEX('964950df751340a093aba989740efe55'), @v11, 'oil_change', NULL, 'Výmena oleja a olejového filtra.', (@dnes - INTERVAL 4 MONTH)),
       (UNHEX('5512ea9653fc47b69ceee91711e9ec97'), @v11, 'technical_inspection_stk', NULL, 'Pravidelná technická kontrola.', (@dnes - INTERVAL 12 MONTH)) AS demo
ON DUPLICATE KEY UPDATE
    `vehicle_id` = demo.`vehicle_id`,
    `title` = demo.`title`,
    `title_optional` = demo.`title_optional`,
    `info` = demo.`info`,
    `date` = demo.`date`;

-- 4) Používatelia
INSERT INTO `User`
(`uuid`, `email`, `name`, `last_name`, `role`, `password`, `is_active`, `birthdate`, `created_at`)
VALUES (@u1, 'jan.novak@ewheel.sk', 'Ján', 'Novák', 'ADMIN', '$2y$10$hbIQLpv62uVy3VAWU..4YudIXyxRsAAre2lWPqFJIr8MFQ9JwOKhG', TRUE, '1985-04-12', NOW()),
       (@u2, 'eva.kovacova@ewheel.sk', 'Eva', 'Kováčová', 'EMPLOYEE', '$2y$10$aqN7yUzxCN06UwcTv7ljs.UNhvCJyZbc7ROZsU0uJ72Tg52jgLXy6', TRUE, '1992-09-30', NOW()),
       (@u3, 'peter.horvath@ewheel.sk', 'Peter', 'Horváth', 'EMPLOYEE', '$2y$10$JiIuHnMUqjaYg5qvSoOF9e6Ey/db2zeZjovxsrlBA94oPIFfgagBm', TRUE, '1988-01-22', NOW()),
       (@u4, 'maria.szabova@ewheel.sk', 'Mária', 'Szabová', 'EMPLOYEE', '$2y$10$PjpwYIbc08pmKc0fHc8You1jHhbWVqfcBDhqM2Qr18kBYZ5.079yq', FALSE, '1995-06-08', NOW()),
       (@u5, 'lucia.bielikova@ewheel.sk', 'Lucia', 'Bieliková', 'ADMIN', '$2y$10$FcA8tNa05dYxu3tKM7LtJuTf/bTWlf8./9l5i4rgzxStNhpjJSBGu', TRUE, '1989-03-19', (@dnes - INTERVAL 15 MONTH)),
       (@u6, 'martin.varga@ewheel.sk', 'Martin', 'Varga', 'EMPLOYEE', '$2y$10$h2QLmNimMYElT.Tvfh/rU.IrUvHEnXaFzlUVt3Q6dTbVaiOpWeEIi', TRUE, '1990-11-17', (@dnes - INTERVAL 15 MONTH)),
       (@u7, 'zuzana.kralova@ewheel.sk', 'Zuzana', 'Kráľová', 'EMPLOYEE', '$2y$10$lba4hJXxnG9wnf65151ABeAS8mpq7IlQipAwS/U6n19thg6RDLZ/a', TRUE, '1997-08-03', (@dnes - INTERVAL 15 MONTH)),
       (@u8, 'michal.hruska@ewheel.sk', 'Michal', 'Hruška', 'EMPLOYEE', '$2y$10$hqyy44vg4jYtrKPgzGKLpOyBbPid7rybffLCk.SwYnPcMqoyN3muS', TRUE, '1994-12-10', (@dnes - INTERVAL 15 MONTH)),
       (@u9, 'nina.balazova@ewheel.sk', 'Nina', 'Balážová', 'EMPLOYEE', '$2y$10$mmaLVMgRhp.3Fwf6iR6o5uuW8c3FPpGG.8hDDMhnhQ0fp94cBf18m', TRUE, '1999-02-20', (@dnes - INTERVAL 15 MONTH)),
       (@u10, 'tomas.dudik@ewheel.sk', 'Tomáš', 'Dudík', 'EMPLOYEE', '$2y$10$bK4wSMxAP4JfJf52PHJd4uB46SaMS32C.78NZB7yzIFJnnOuZ1kGS', TRUE, '1986-05-24', (@dnes - INTERVAL 15 MONTH)),
       (@u11, 'veronika.palkova@ewheel.sk', 'Veronika', 'Palková', 'EMPLOYEE', '$2y$10$nURS9PKpfyjgqtD3C1NsIOZ/HBGRtGD/pEbyU/51CicNUf3dsUlVe', TRUE, '1993-07-14', (@dnes - INTERVAL 15 MONTH)),
       (@u12, 'adam.polak@ewheel.sk', 'Adam', 'Polák', 'EMPLOYEE', '$2y$10$HT.hYJwvu8Hh5k9RmRf5r.w.1MtqWg2UAgp8XeivgoCR6Q2iEAUn.', FALSE, '1996-04-21', (@dnes - INTERVAL 15 MONTH)),
       (@u13, 'jana.simekova@ewheel.sk', 'Jana', 'Šimeková', 'EMPLOYEE', '$2y$10$e1nrq.d.MXKC.ys5hqXeKeKQDYC162pMUxCdkIu7mytKQdV.p2RUC', TRUE, '1991-10-25', (@dnes - INTERVAL 15 MONTH)),
       (@u14, 'pavol.mraz@ewheel.sk', 'Pavol', 'Mráz', 'EMPLOYEE', '$2y$10$yPPhLN2nSBtlnxv0CLGdd.9Xc21BeO1BsxGx5/z0MSt8Pio7i61IW', TRUE, '1984-01-08', (@dnes - INTERVAL 15 MONTH)) AS demo
ON DUPLICATE KEY UPDATE
    `email` = demo.`email`,
    `name` = demo.`name`,
    `last_name` = demo.`last_name`,
    `role` = demo.`role`,
    `password` = demo.`password`,
    `is_active` = demo.`is_active`,
    `birthdate` = demo.`birthdate`,
    `created_at` = demo.`created_at`;

-- 5) Vodičské oprávnenia
INSERT INTO `driving_licence_rights` (`uuid`, `licenceCategory`, `user_id`)
VALUES (UNHEX('7fa528dfaf264702930d716fa17da955'), 'B', @u1),
       (UNHEX('d5b0989064f84658b9ff8dcc576e01f0'), 'C', @u1),
       (UNHEX('c69bc98ec1034e76873b270a273311d9'), 'B', @u2),
       (UNHEX('45575c136e8d4eabbf09fc263ab3fffd'), 'B', @u3),
       (UNHEX('d4651a626d79476184709aaa7de34c89'), 'C1', @u3),
       (UNHEX('a294de39cf754ca58df28ea418067ae7'), 'B', @u4),
       (UNHEX('3b7c32bc49b74709a9bcf7152db30ac8'), 'B', @u5),
       (UNHEX('58d9e68558f945febc2d9e566547eb23'), 'BE', @u5),
       (UNHEX('255743f8d0e8432b9647734f8386fecb'), 'B', @u6),
       (UNHEX('3d356565a3be45e1984b282eed1c8304'), 'C', @u6),
       (UNHEX('91f2371f4b2146c1bc565613cb089a3c'), 'CE', @u6),
       (UNHEX('fae66fd502a54c29bd22a6a53f41a36a'), 'B', @u7),
       (UNHEX('3d3a336289464840b0b70b02dfc92b68'), 'B', @u8),
       (UNHEX('3af1c7d05da74624aea46571087648d1'), 'C1', @u8),
       (UNHEX('5bb4215eb9634f3c9010dc12509e4f64'), 'B', @u9),
       (UNHEX('72634060d4a748eca3189d1f013a1a89'), 'B', @u10),
       (UNHEX('e177e33c78a74bc2a3b204f205d73848'), 'C', @u10),
       (UNHEX('bc808e4ef8754b61851d115d9e9c3a83'), 'B', @u11),
       (UNHEX('68462857ba48481a979c7683a101d19c'), 'B', @u12),
       (UNHEX('e1384a148b7b4f41944ef29c73df6ea8'), 'B', @u14),
       (UNHEX('67a941b8b72e4ddcb63326d0a944ea19'), 'C', @u14) AS demo
ON DUPLICATE KEY UPDATE
    `licenceCategory` = demo.`licenceCategory`,
    `user_id` = demo.`user_id`;

-- 6) Adresy (bez regiónu, stĺpec bol z DDL odstránený)
INSERT INTO `Address` (`uuid`, `street`, `Number`, `City`, `zip`)
VALUES (@a1, 'Hlavná', '12', 'Prešov', '08001'),
       (@a2, 'Hviezdoslavovo námestie', '5', 'Bratislava', '81102'),
       (@a3, 'Hlavná', '30', 'Košice', '04001'),
       (@a4, 'Námestie slobody', '2', 'Žilina', '01001'),
       (@a5, NULL, '15', 'Poprad', '05801'),
       (@a6, 'Námestie SNP', '14', 'Banská Bystrica', '97401'),
       (@a7, 'Mierové námestie', '7', 'Trenčín', '91101'),
       (@a8, 'Štefánikova trieda', '22', 'Nitra', '94901'),
       (@a9, 'Hlavná', '28', 'Trnava', '91701') AS demo
ON DUPLICATE KEY UPDATE
    `street` = demo.`street`,
    `Number` = demo.`Number`,
    `City` = demo.`City`,
    `zip` = demo.`zip`;

-- 7) Logy aktivít
INSERT INTO `Activity_Logging` (`uuid`, `body`, `user_id`, `status`, `created_at`)
VALUES (UNHEX('cf2a6f97eccf4220852ab9dbc9c79888'), 'Používateľ sa prihlásil.', @u1, 'LOGIN',
        '2026-11-01 07:55:00'),
       (UNHEX('675eea5ab7424a8cb9f582c89dd9b886'), 'Vytvorená žiadosť o výjazd.', @u2, 'CREATED',
        '2026-11-02 09:10:00'),
       (UNHEX('c5fd3dee79c44fb1b8024a743706a1a1'), 'Výjazd bol schválený.', @u1, 'APPROVED',
        '2026-11-02 10:00:00'),
       (UNHEX('8dd9a5d9c21b4b15bb9ea53e14a12386'), 'Výjazd bol zamietnutý.', @u1, 'DENIED',
        '2026-11-09 11:30:00'),
       (UNHEX('0f731e8a6ac44eb4a08f609b8d4108d4'), 'Vozidlo Renault Master bolo deaktivované.',
        @u1, 'UPDATED', '2026-09-01 14:00:00'),
       (UNHEX('1cb5ffbc53d8435fa23247084a70a4fe'), 'Používateľ Mária Szabová bol deaktivovaný.',
        @u1, 'UPDATED', '2026-10-15 08:20:00'),
       (UNHEX('1fcd24f15d3f468f86889818bea941dc'), 'Vytvorená žiadosť: obhliadka miesta montáže.', @u5, 'CREATED', (TIMESTAMP((@mesiac - INTERVAL 9 MONTH) + INTERVAL 23 DAY, '08:00:00') - INTERVAL 4 DAY)),
       (UNHEX('0d083698f7e64dc4b879816e02e133eb'), 'Výjazd bol schválený.', @u1, 'APPROVED', (TIMESTAMP((@mesiac - INTERVAL 8 MONTH) + INTERVAL 2 DAY, '08:00:00') - INTERVAL 5 DAY) + INTERVAL 3 HOUR),
       (UNHEX('e74d2e97bf0e404d923b80a7a8409838'), 'Vytvorená žiadosť: školenie bezpečnosti práce.', @u5, 'CREATED', (TIMESTAMP((@mesiac - INTERVAL 8 MONTH) + INTERVAL 5 DAY, '08:00:00') - INTERVAL 6 DAY)),
       (UNHEX('b4adaa6db477407f920ae60d627b387c'), 'Vytvorená žiadosť: prevzatie dokumentácie na úrade.', @u9, 'CREATED', (TIMESTAMP((@mesiac - INTERVAL 8 MONTH) + INTERVAL 11 DAY, '08:00:00') - INTERVAL 3 DAY)),
       (UNHEX('6d66a425dc2b430cbbf44d8d17cbf16a'), 'Výjazd bol schválený.', @u5, 'APPROVED', (TIMESTAMP((@mesiac - INTERVAL 8 MONTH) + INTERVAL 11 DAY, '08:00:00') - INTERVAL 3 DAY) + INTERVAL 3 HOUR),
       (UNHEX('7ca241e6235a48e8bea124090ba9dbaf'), 'Vytvorená žiadosť: pracovné stretnutie u zákazníka.', @u2, 'CREATED', (TIMESTAMP((@mesiac - INTERVAL 7 MONTH) + INTERVAL 2 DAY, '08:00:00') - INTERVAL 5 DAY)),
       (UNHEX('f93300cb384e42a08fee2b88d5087be5'), 'Výjazd bol schválený.', @u1, 'APPROVED', (TIMESTAMP((@mesiac - INTERVAL 7 MONTH) + INTERVAL 5 DAY, '08:00:00') - INTERVAL 6 DAY) + INTERVAL 3 HOUR),
       (UNHEX('4fb983f1fd3d4c72a34c9a791603aa10'), 'Vytvorená žiadosť: rozvoz materiálu do skladu.', @u2, 'CREATED', (TIMESTAMP((@mesiac - INTERVAL 7 MONTH) + INTERVAL 23 DAY, '08:00:00') - INTERVAL 2 DAY)),
       (UNHEX('6a51718843d24b00913dee0fe71418fa'), 'Vytvorená žiadosť: odovzdanie vozidla do servisu.', @u2, 'CREATED', (TIMESTAMP((@mesiac - INTERVAL 6 MONTH) + INTERVAL 5 DAY, '08:00:00') - INTERVAL 4 DAY)),
       (UNHEX('cec2b079c479448d962ce81bcd95ccb0'), 'Výjazd bol schválený.', @u5, 'APPROVED', (TIMESTAMP((@mesiac - INTERVAL 6 MONTH) + INTERVAL 5 DAY, '08:00:00') - INTERVAL 4 DAY) + INTERVAL 3 HOUR),
       (UNHEX('087028abc08c405eb0e587369c80ad15'), 'Vytvorená žiadosť: porada na regionálnom pracovisku.', @u5, 'CREATED', (TIMESTAMP((@mesiac - INTERVAL 6 MONTH) + INTERVAL 11 DAY, '08:00:00') - INTERVAL 6 DAY)),
       (UNHEX('307b16c5f28f4cca988135d8e6d6cebb'), 'Výjazd bol schválený.', @u1, 'APPROVED', (TIMESTAMP((@mesiac - INTERVAL 6 MONTH) + INTERVAL 14 DAY, '08:00:00') - INTERVAL 2 DAY) + INTERVAL 3 HOUR),
       (UNHEX('dfd2c3ec6d9244a99ebd95e2d02b79a2'), 'Vytvorená žiadosť: obhliadka miesta montáže.', @u9, 'CREATED', (TIMESTAMP((@mesiac - INTERVAL 6 MONTH) + INTERVAL 17 DAY, '08:00:00') - INTERVAL 3 DAY)),
       (UNHEX('6aa30ba84f6e45fd89a50ad73fe21663'), 'Vytvorená žiadosť: školenie bezpečnosti práce.', @u10, 'CREATED', (TIMESTAMP((@mesiac - INTERVAL 5 MONTH) + INTERVAL 23 DAY, '08:00:00') - INTERVAL 5 DAY)),
       (UNHEX('1fd59223d27b418cb3872298f03d9870'), 'Výjazd bol schválený.', @u5, 'APPROVED', (TIMESTAMP((@mesiac - INTERVAL 5 MONTH) + INTERVAL 23 DAY, '08:00:00') - INTERVAL 5 DAY) + INTERVAL 3 HOUR),
       (UNHEX('326deba3f941461d868060d5aea8318b'), 'Vytvorená žiadosť: prevzatie dokumentácie na úrade.', @u9, 'CREATED', (TIMESTAMP((@mesiac - INTERVAL 4 MONTH) + INTERVAL 5 DAY, '08:00:00') - INTERVAL 2 DAY)),
       (UNHEX('9cb7b136f32f435eb36dc12e288c82be'), 'Výjazd bol schválený.', @u1, 'APPROVED', (TIMESTAMP((@mesiac - INTERVAL 4 MONTH) + INTERVAL 8 DAY, '08:00:00') - INTERVAL 3 DAY) + INTERVAL 3 HOUR),
       (UNHEX('aeb3bda90c5545058807a24e1b68f3ba'), 'Vytvorená žiadosť: pracovné stretnutie u zákazníka.', @u8, 'CREATED', (TIMESTAMP((@mesiac - INTERVAL 4 MONTH) + INTERVAL 23 DAY, '08:00:00') - INTERVAL 4 DAY)),
       (UNHEX('72e1cb1c2d9142b6974f7a9cf18aeaf5'), 'Vytvorená žiadosť: rozvoz materiálu do skladu.', @u7, 'CREATED', (TIMESTAMP((@mesiac - INTERVAL 3 MONTH) + INTERVAL 5 DAY, '08:00:00') - INTERVAL 6 DAY)),
       (UNHEX('be81ff6c1902451f8cfd987383b8bde6'), 'Výjazd bol schválený.', @u5, 'APPROVED', (TIMESTAMP((@mesiac - INTERVAL 3 MONTH) + INTERVAL 5 DAY, '08:00:00') - INTERVAL 6 DAY) + INTERVAL 3 HOUR),
       (UNHEX('7a17d17185474f1293b2f564e209bcb6'), 'Vytvorená žiadosť: odovzdanie vozidla do servisu.', @u1, 'CREATED', (TIMESTAMP((@mesiac - INTERVAL 3 MONTH) + INTERVAL 11 DAY, '08:00:00') - INTERVAL 3 DAY)),
       (UNHEX('2d899472a6d74ceeac9816c90699465c'), 'Výjazd bol schválený.', @u1, 'APPROVED', (TIMESTAMP((@mesiac - INTERVAL 3 MONTH) + INTERVAL 14 DAY, '08:00:00') - INTERVAL 4 DAY) + INTERVAL 3 HOUR),
       (UNHEX('2b04ef50e538443884e3908360e870a4'), 'Vytvorená žiadosť: porada na regionálnom pracovisku.', @u6, 'CREATED', (TIMESTAMP((@mesiac - INTERVAL 3 MONTH) + INTERVAL 23 DAY, '08:00:00') - INTERVAL 5 DAY)),
       (UNHEX('6b0b9b44658f4d9fa65dafa44ec69006'), 'Vytvorená žiadosť: obhliadka miesta montáže.', @u5, 'CREATED', (TIMESTAMP((@mesiac - INTERVAL 2 MONTH) + INTERVAL 5 DAY, '08:00:00') - INTERVAL 2 DAY)),
       (UNHEX('e8e6aa224e3a49a191605c72224d8859'), 'Výjazd bol schválený.', @u5, 'APPROVED', (TIMESTAMP((@mesiac - INTERVAL 2 MONTH) + INTERVAL 5 DAY, '08:00:00') - INTERVAL 2 DAY) + INTERVAL 3 HOUR),
       (UNHEX('aa1bf9f4181a4facad7612a6821f3668'), 'Vytvorená žiadosť: školenie bezpečnosti práce.', @u2, 'CREATED', (TIMESTAMP((@mesiac - INTERVAL 1 MONTH) + INTERVAL 2 DAY, '08:00:00') - INTERVAL 4 DAY)),
       (UNHEX('f532b1544bde413888c5e80165c22fae'), 'Výjazd bol schválený.', @u1, 'APPROVED', (TIMESTAMP((@mesiac - INTERVAL 1 MONTH) + INTERVAL 5 DAY, '08:00:00') - INTERVAL 5 DAY) + INTERVAL 3 HOUR),
       (UNHEX('71033101fe014be5883555b126aad04e'), 'Vytvorená žiadosť: prevzatie dokumentácie na úrade.', @u5, 'CREATED', (TIMESTAMP((@mesiac - INTERVAL 1 MONTH) + INTERVAL 8 DAY, '08:00:00') - INTERVAL 6 DAY)),
       (UNHEX('3be79d24627d4552863f1b8eb06dc961'), 'Vytvorená žiadosť: pracovné stretnutie u zákazníka.', @u3, 'CREATED', (TIMESTAMP((@mesiac - INTERVAL 1 MONTH) + INTERVAL 23 DAY, '08:00:00') - INTERVAL 3 DAY)),
       (UNHEX('a335491905df4555bc3baaa0a5190471'), 'Výjazd bol schválený.', @u5, 'APPROVED', (TIMESTAMP((@mesiac - INTERVAL 1 MONTH) + INTERVAL 23 DAY, '08:00:00') - INTERVAL 3 DAY) + INTERVAL 3 HOUR),
       (UNHEX('979fc0238aa24d8ba1a437648238039d'), 'Vytvorená žiadosť: obhliadka miesta montáže.', @u2, 'CREATED', TIMESTAMP(@dnes - INTERVAL 9 DAY, '09:00:00')),
       (UNHEX('5fc33e71c9bd4d7ebb7f443ccac80be3'), 'Vytvorená žiadosť: rozvoz materiálu do skladu.', @u3, 'CREATED', TIMESTAMP(@dnes - INTERVAL 10 DAY, '09:00:00')),
       (UNHEX('bc07f8d8925d49eea7e95e9949af8eba'), 'Vytvorená žiadosť: školenie bezpečnosti práce.', @u5, 'CREATED', TIMESTAMP(@dnes - INTERVAL 11 DAY, '09:00:00')),
       (UNHEX('5fdd499a84cd4424a0bc3e0e5f3bae5f'), 'Vytvorená žiadosť: odovzdanie vozidla do servisu.', @u6, 'CREATED', TIMESTAMP(@dnes - INTERVAL 12 DAY, '09:00:00')),
       (UNHEX('88dd491b905842ca9c819e508815a5b2'), 'Vytvorená žiadosť: prevzatie dokumentácie na úrade.', @u7, 'CREATED', TIMESTAMP(@dnes - INTERVAL 13 DAY, '09:00:00')),
       (UNHEX('aee596ad3a504986bf2709fe7468f429'), 'Vytvorená žiadosť: porada na regionálnom pracovisku.', @u8, 'CREATED', TIMESTAMP(@dnes - INTERVAL 0 DAY, '09:00:00')),
       (UNHEX('943eb9587ba64dd08c22264cb8c481ea'), 'Vytvorená žiadosť: pracovné stretnutie u zákazníka.', @u9, 'CREATED', TIMESTAMP(@dnes - INTERVAL 1 DAY, '09:00:00')),
       (UNHEX('5ddcc2ac4d694114b6ace2de24610322'), 'Vytvorená žiadosť: obhliadka miesta montáže.', @u10, 'CREATED', TIMESTAMP(@dnes - INTERVAL 2 DAY, '09:00:00')),
       (UNHEX('5a599c4a48d4446daa926f07404479e3'), 'Vytvorená žiadosť: rozvoz materiálu do skladu.', @u11, 'CREATED', TIMESTAMP(@dnes - INTERVAL 3 DAY, '09:00:00')),
       (UNHEX('a773382a7bae423fba51cdbb588c4abf'), 'Vytvorená žiadosť: školenie bezpečnosti práce.', @u13, 'CREATED', TIMESTAMP(@dnes - INTERVAL 4 DAY, '09:00:00')),
       (UNHEX('4e7679f216724411aa668e7b19816c39'), 'Vytvorená žiadosť: odovzdanie vozidla do servisu.', @u14, 'CREATED', TIMESTAMP(@dnes - INTERVAL 5 DAY, '09:00:00')),
       (UNHEX('fd1422f8f0b24d83b5690f62ca67a513'), 'Vytvorená žiadosť: prevzatie dokumentácie na úrade.', @u2, 'CREATED', TIMESTAMP(@dnes - INTERVAL 6 DAY, '09:00:00')),
       (UNHEX('d1f1362f9ff548b39c48ab1a48f68c76'), 'Vytvorená žiadosť: porada na regionálnom pracovisku.', @u3, 'CREATED', TIMESTAMP(@dnes - INTERVAL 7 DAY, '09:00:00')),
       (UNHEX('491d7dfdd767452f90058c961e2cade6'), 'Používateľ sa prihlásil.', @u1, 'LOGIN', TIMESTAMP(@dnes - INTERVAL 0 DAY, '07:45:00')),
       (UNHEX('e9bdc63be2684aa99db3e20575eb6086'), 'Používateľ sa prihlásil.', @u2, 'LOGIN', TIMESTAMP(@dnes - INTERVAL 1 DAY, '07:45:00')),
       (UNHEX('589be742f3c847f5af596ff9e6f8f0ce'), 'Používateľ sa prihlásil.', @u3, 'LOGIN', TIMESTAMP(@dnes - INTERVAL 2 DAY, '07:45:00')),
       (UNHEX('46f9aec4824f4561bb31b8f5b8096946'), 'Používateľ sa prihlásil.', @u5, 'LOGIN', TIMESTAMP(@dnes - INTERVAL 3 DAY, '07:45:00')),
       (UNHEX('94e3f29c34a841be9705279660ad03e4'), 'Používateľ sa prihlásil.', @u6, 'LOGIN', TIMESTAMP(@dnes - INTERVAL 4 DAY, '07:45:00')),
       (UNHEX('9dd4937508264526bde2bbf8854682fc'), 'Používateľ sa prihlásil.', @u7, 'LOGIN', TIMESTAMP(@dnes - INTERVAL 5 DAY, '07:45:00')),
       (UNHEX('5abe43ba7cf14a90bc7defbcfabed737'), 'Používateľ sa prihlásil.', @u8, 'LOGIN', TIMESTAMP(@dnes - INTERVAL 6 DAY, '07:45:00')),
       (UNHEX('d624380d8ed44a9bb8494d98ce8eb442'), 'Používateľ sa prihlásil.', @u9, 'LOGIN', TIMESTAMP(@dnes - INTERVAL 7 DAY, '07:45:00')),
       (UNHEX('7b64b33d506e435baa3f00c6032adb61'), 'Používateľ sa prihlásil.', @u10, 'LOGIN', TIMESTAMP(@dnes - INTERVAL 8 DAY, '07:45:00')),
       (UNHEX('d8cc11cd9336420d866e8a0f0d6405ec'), 'Používateľ sa prihlásil.', @u11, 'LOGIN', TIMESTAMP(@dnes - INTERVAL 9 DAY, '07:45:00')),
       (UNHEX('c8ea2a6c0cf74f50b532ab6a75354f75'), 'Používateľ sa prihlásil.', @u13, 'LOGIN', TIMESTAMP(@dnes - INTERVAL 10 DAY, '07:45:00')),
       (UNHEX('ab7ca43574474294ba08b9e1c18cad25'), 'Používateľ sa prihlásil.', @u14, 'LOGIN', TIMESTAMP(@dnes - INTERVAL 11 DAY, '07:45:00')),
       (UNHEX('b6083e64d29141a9aeaf62ed958973fb'), 'Vozidlo Fiat Ducato bolo vyradené.', @u5, 'UPDATED', TIMESTAMP(@dnes - INTERVAL 3 MONTH, '14:30:00')),
       (UNHEX('ea7c870f034343ad9280b7ec21de42d7'), 'Doplnené vodičské oprávnenie skupiny C.', @u1, 'UPDATED', TIMESTAMP(@dnes - INTERVAL 6 DAY, '10:15:00')) AS demo
ON DUPLICATE KEY UPDATE
    `body` = demo.`body`,
    `user_id` = demo.`user_id`,
    `status` = demo.`status`,
    `created_at` = demo.`created_at`;

-- 8) Výjazdy (status: PENDING, APPROVED, DENIED)
INSERT INTO `Business_Trip`
(`uuid`, `reason`, `note`, `status`, `vehicle_id`, `user_id`,
 `start_date`, `end_date`, `start_address`, `destination_address`, `request_time`)
VALUES (UNHEX('60b472038c4349439d3a70b751930801'), 'business_trip', 'Porada na centrále',
        'APPROVED',
        @v1, @u1, '2026-11-03 07:30:00', '2026-11-03 18:00:00', @a1, @a2, '2026-10-28 09:14:00'),
       (UNHEX('76e87dd1d2924bb0b20cf8462dab37b7'), 'client_visit', 'Návšteva klienta', 'APPROVED',
        @v3, @u2, '2026-11-05 08:00:00', '2026-11-05 16:30:00', @a1, @a3, '2026-11-02 14:37:00'),
       (UNHEX('2c088d49815e492baa9c0c9610e45422'), 'transport_of_goods', 'Prevoz materiálu',
        'APPROVED',
        @v2, @u2, '2026-11-07 06:00:00', '2026-11-07 14:00:00', @a3, @a4, '2026-11-06 11:52:00'),
       (UNHEX('26e258b4a4734185812bab96da5a7df1'), 'training', 'Školenie zamestnancov', 'PENDING',
        @v5, @u1, '2026-11-14 08:00:00', '2026-11-15 17:00:00', @a1, @a4, '2026-11-05 16:08:00'),
       (UNHEX('c81673cd38c24c089a2e208e82fed694'), 'on_site_work', 'Montáž na mieste', 'DENIED',
        @v1, @u2, '2026-11-10 09:00:00', '2026-11-10 15:00:00', @a2, @a3, '2026-11-08 10:26:00'),
       (UNHEX('98266e7fc15c4f24beafd1441f6ad9fe'), 'service_maintenance', NULL, 'PENDING',
        @v2, @u1, '2026-11-18 07:00:00', '2026-11-18 12:00:00', @a1, @a1, '2026-11-13 13:43:00'),
       (UNHEX('078a0633bb4546d6abfa7cb5f504c9ed'), 'business_trip', 'Rokovanie s partnerom',
        'APPROVED',
        @v1, @u1, '2026-11-12 07:00:00', '2026-11-12 17:00:00', @a1, @a2, '2026-11-05 08:55:00'),
       (UNHEX('c7095a13957f4796889012e987f6e448'), 'client_visit', 'Prezentácia u klienta',
        'APPROVED',
        @v3, @u2, '2026-11-13 08:30:00', '2026-11-13 15:00:00', @a1, @a3, '2026-11-10 15:19:00'),
       (UNHEX('6fe559f44cc9483997cde7f4dd185f30'), 'transport_of_goods', 'Dodávka tovaru',
        'APPROVED',
        @v2, @u3, '2026-11-16 06:00:00', '2026-11-16 13:00:00', @a3, @a4, '2026-11-12 12:04:00'),
       (UNHEX('df876f2d243149729f8b6bff47114723'), 'training', 'Odborné školenie', 'APPROVED',
        @v5, @u1, '2026-11-19 08:00:00', '2026-11-19 16:00:00', @a1, @a2, '2026-11-09 09:48:00'),
       (UNHEX('1ad5cc3b86d54ee1a248858758f29d45'), 'other', 'Vybavovanie na úrade', 'PENDING',
        @v3, @u3, '2026-12-05 09:00:00', '2026-12-05 14:00:00', @a5, @a1, '2026-12-03 11:15:00'),
       (UNHEX('774383cbdc8f4b5db2a43ac5a470f276'), 'business_trip', 'Konferencia', 'PENDING',
        @v1, @u3, '2026-12-08 06:30:00', '2026-12-09 19:00:00', @a1, @a2, '2026-11-30 16:32:00'),
       (UNHEX('c93b094df83f4a8ca54cc7f8e6078164'), 'client_visit', 'Pracovné stretnutie u zákazníka', 'APPROVED', @v1, @u5,
        TIMESTAMP((@mesiac - INTERVAL 9 MONTH) + INTERVAL 2 DAY, '08:00:00'), (TIMESTAMP((@mesiac - INTERVAL 9 MONTH) + INTERVAL 2 DAY, '08:00:00') + INTERVAL 9 HOUR), @a2, @a4, (TIMESTAMP((@mesiac - INTERVAL 9 MONTH) + INTERVAL 2 DAY, '08:00:00') - INTERVAL 3 DAY)),
       (UNHEX('9574794fc9604ac9ba3e5e83d058e650'), 'on_site_work', 'Obhliadka miesta montáže', 'DENIED', @v5, @u5,
        TIMESTAMP((@mesiac - INTERVAL 9 MONTH) + INTERVAL 23 DAY, '08:00:00'), (TIMESTAMP((@mesiac - INTERVAL 9 MONTH) + INTERVAL 23 DAY, '08:00:00') + INTERVAL 12 HOUR), @a3, @a5, (TIMESTAMP((@mesiac - INTERVAL 9 MONTH) + INTERVAL 23 DAY, '08:00:00') - INTERVAL 4 DAY)),
       (UNHEX('861cb2e8ad614d8ebcddf582d1c3d67b'), 'transport_of_goods', 'Rozvoz materiálu do skladu', 'APPROVED', @v1, @u3,
        TIMESTAMP((@mesiac - INTERVAL 8 MONTH) + INTERVAL 2 DAY, '08:00:00'), (TIMESTAMP((@mesiac - INTERVAL 8 MONTH) + INTERVAL 2 DAY, '08:00:00') + INTERVAL 15 HOUR), @a4, @a5, (TIMESTAMP((@mesiac - INTERVAL 8 MONTH) + INTERVAL 2 DAY, '08:00:00') - INTERVAL 5 DAY)),
       (UNHEX('cf3ebba242b541fe8162407cdd7cc60c'), 'training', 'Školenie bezpečnosti práce', 'APPROVED', @v1, @u5,
        TIMESTAMP((@mesiac - INTERVAL 8 MONTH) + INTERVAL 5 DAY, '08:00:00'), (TIMESTAMP((@mesiac - INTERVAL 8 MONTH) + INTERVAL 5 DAY, '08:00:00') + INTERVAL 18 HOUR), @a5, @a6, (TIMESTAMP((@mesiac - INTERVAL 8 MONTH) + INTERVAL 5 DAY, '08:00:00') - INTERVAL 6 DAY)),
       (UNHEX('62882e579183452c95d7dc48e381ac8e'), 'service_maintenance', 'Odovzdanie vozidla do servisu', 'APPROVED', @v1, @u7,
        TIMESTAMP((@mesiac - INTERVAL 8 MONTH) + INTERVAL 8 DAY, '08:00:00'), (TIMESTAMP((@mesiac - INTERVAL 8 MONTH) + INTERVAL 8 DAY, '08:00:00') + INTERVAL 21 HOUR), @a6, @a7, (TIMESTAMP((@mesiac - INTERVAL 8 MONTH) + INTERVAL 8 DAY, '08:00:00') - INTERVAL 2 DAY)),
       (UNHEX('da54c9c3b4b74d9e98a0ab965015c0d6'), 'other', 'Prevzatie dokumentácie na úrade', 'APPROVED', @v1, @u9,
        TIMESTAMP((@mesiac - INTERVAL 8 MONTH) + INTERVAL 11 DAY, '08:00:00'), (TIMESTAMP((@mesiac - INTERVAL 8 MONTH) + INTERVAL 11 DAY, '08:00:00') + INTERVAL 24 HOUR), @a7, @a8, (TIMESTAMP((@mesiac - INTERVAL 8 MONTH) + INTERVAL 11 DAY, '08:00:00') - INTERVAL 3 DAY)),
       (UNHEX('e87563ea0f2543b9af4f7609e629467d'), 'business_trip', 'Porada na regionálnom pracovisku', 'APPROVED', @v3, @u3,
        TIMESTAMP((@mesiac - INTERVAL 8 MONTH) + INTERVAL 23 DAY, '08:00:00'), (TIMESTAMP((@mesiac - INTERVAL 8 MONTH) + INTERVAL 23 DAY, '08:00:00') + INTERVAL 27 HOUR), @a8, @a9, (TIMESTAMP((@mesiac - INTERVAL 8 MONTH) + INTERVAL 23 DAY, '08:00:00') - INTERVAL 4 DAY)),
       (UNHEX('1b208e7617e1486084b9e79f76cbafd8'), 'client_visit', 'Pracovné stretnutie u zákazníka', 'APPROVED', @v1, @u2,
        TIMESTAMP((@mesiac - INTERVAL 7 MONTH) + INTERVAL 2 DAY, '08:00:00'), (TIMESTAMP((@mesiac - INTERVAL 7 MONTH) + INTERVAL 2 DAY, '08:00:00') + INTERVAL 7 HOUR), @a9, @a9, (TIMESTAMP((@mesiac - INTERVAL 7 MONTH) + INTERVAL 2 DAY, '08:00:00') - INTERVAL 5 DAY)),
       (UNHEX('131d62f2feef4f32afb37f326f2e8b19'), 'on_site_work', 'Obhliadka miesta montáže', 'APPROVED', @v1, @u3,
        TIMESTAMP((@mesiac - INTERVAL 7 MONTH) + INTERVAL 5 DAY, '08:00:00'), (TIMESTAMP((@mesiac - INTERVAL 7 MONTH) + INTERVAL 5 DAY, '08:00:00') + INTERVAL 10 HOUR), @a1, @a1, (TIMESTAMP((@mesiac - INTERVAL 7 MONTH) + INTERVAL 5 DAY, '08:00:00') - INTERVAL 6 DAY)),
       (UNHEX('9330d26c04554a5e8fdc61354c13dd3c'), 'transport_of_goods', 'Rozvoz materiálu do skladu', 'APPROVED', @v2, @u2,
        TIMESTAMP((@mesiac - INTERVAL 7 MONTH) + INTERVAL 23 DAY, '08:00:00'), (TIMESTAMP((@mesiac - INTERVAL 7 MONTH) + INTERVAL 23 DAY, '08:00:00') + INTERVAL 13 HOUR), @a2, @a2, (TIMESTAMP((@mesiac - INTERVAL 7 MONTH) + INTERVAL 23 DAY, '08:00:00') - INTERVAL 2 DAY)),
       (UNHEX('b4f5bd79c24b46caa155d3d419609d93'), 'training', 'Školenie bezpečnosti práce', 'APPROVED', @v1, @u1,
        TIMESTAMP((@mesiac - INTERVAL 6 MONTH) + INTERVAL 2 DAY, '08:00:00'), (TIMESTAMP((@mesiac - INTERVAL 6 MONTH) + INTERVAL 2 DAY, '08:00:00') + INTERVAL 16 HOUR), @a3, @a2, (TIMESTAMP((@mesiac - INTERVAL 6 MONTH) + INTERVAL 2 DAY, '08:00:00') - INTERVAL 3 DAY)),
       (UNHEX('0ecf921f11af49e8978cacef01ee4d3e'), 'service_maintenance', 'Odovzdanie vozidla do servisu', 'APPROVED', @v1, @u2,
        TIMESTAMP((@mesiac - INTERVAL 6 MONTH) + INTERVAL 5 DAY, '08:00:00'), (TIMESTAMP((@mesiac - INTERVAL 6 MONTH) + INTERVAL 5 DAY, '08:00:00') + INTERVAL 19 HOUR), @a4, @a3, (TIMESTAMP((@mesiac - INTERVAL 6 MONTH) + INTERVAL 5 DAY, '08:00:00') - INTERVAL 4 DAY)),
       (UNHEX('a6da906243b148eb90af0c6bda76254a'), 'other', 'Prevzatie dokumentácie na úrade', 'APPROVED', @v1, @u3,
        TIMESTAMP((@mesiac - INTERVAL 6 MONTH) + INTERVAL 8 DAY, '08:00:00'), (TIMESTAMP((@mesiac - INTERVAL 6 MONTH) + INTERVAL 8 DAY, '08:00:00') + INTERVAL 22 HOUR), @a5, @a4, (TIMESTAMP((@mesiac - INTERVAL 6 MONTH) + INTERVAL 8 DAY, '08:00:00') - INTERVAL 5 DAY)),
       (UNHEX('521813ff44cd4eabbb0a0f45bdfba528'), 'business_trip', 'Porada na regionálnom pracovisku', 'APPROVED', @v1, @u5,
        TIMESTAMP((@mesiac - INTERVAL 6 MONTH) + INTERVAL 11 DAY, '08:00:00'), (TIMESTAMP((@mesiac - INTERVAL 6 MONTH) + INTERVAL 11 DAY, '08:00:00') + INTERVAL 25 HOUR), @a6, @a5, (TIMESTAMP((@mesiac - INTERVAL 6 MONTH) + INTERVAL 11 DAY, '08:00:00') - INTERVAL 6 DAY)),
       (UNHEX('923175bae8a3449d85c6378b96cdff86'), 'client_visit', 'Pracovné stretnutie u zákazníka', 'APPROVED', @v1, @u7,
        TIMESTAMP((@mesiac - INTERVAL 6 MONTH) + INTERVAL 14 DAY, '08:00:00'), (TIMESTAMP((@mesiac - INTERVAL 6 MONTH) + INTERVAL 14 DAY, '08:00:00') + INTERVAL 28 HOUR), @a7, @a6, (TIMESTAMP((@mesiac - INTERVAL 6 MONTH) + INTERVAL 14 DAY, '08:00:00') - INTERVAL 2 DAY)),
       (UNHEX('f51b1e4d82f840308af71535e3851cf3'), 'on_site_work', 'Obhliadka miesta montáže', 'APPROVED', @v1, @u9,
        TIMESTAMP((@mesiac - INTERVAL 6 MONTH) + INTERVAL 17 DAY, '08:00:00'), (TIMESTAMP((@mesiac - INTERVAL 6 MONTH) + INTERVAL 17 DAY, '08:00:00') + INTERVAL 8 HOUR), @a8, @a7, (TIMESTAMP((@mesiac - INTERVAL 6 MONTH) + INTERVAL 17 DAY, '08:00:00') - INTERVAL 3 DAY)),
       (UNHEX('856bb334044b4cf9816d4048630cbe13'), 'transport_of_goods', 'Rozvoz materiálu do skladu', 'DENIED', @v11, @u14,
        TIMESTAMP((@mesiac - INTERVAL 6 MONTH) + INTERVAL 23 DAY, '08:00:00'), (TIMESTAMP((@mesiac - INTERVAL 6 MONTH) + INTERVAL 23 DAY, '08:00:00') + INTERVAL 11 HOUR), @a9, @a8, (TIMESTAMP((@mesiac - INTERVAL 6 MONTH) + INTERVAL 23 DAY, '08:00:00') - INTERVAL 4 DAY)),
       (UNHEX('93de72b88c8c4f4f800f0acd232c0847'), 'training', 'Školenie bezpečnosti práce', 'APPROVED', @v8, @u10,
        TIMESTAMP((@mesiac - INTERVAL 5 MONTH) + INTERVAL 23 DAY, '08:00:00'), (TIMESTAMP((@mesiac - INTERVAL 5 MONTH) + INTERVAL 23 DAY, '08:00:00') + INTERVAL 14 HOUR), @a1, @a8, (TIMESTAMP((@mesiac - INTERVAL 5 MONTH) + INTERVAL 23 DAY, '08:00:00') - INTERVAL 5 DAY)),
       (UNHEX('51aa376a602d47a0bebc1f35ceca993c'), 'service_maintenance', 'Odovzdanie vozidla do servisu', 'APPROVED', @v1, @u7,
        TIMESTAMP((@mesiac - INTERVAL 4 MONTH) + INTERVAL 2 DAY, '08:00:00'), (TIMESTAMP((@mesiac - INTERVAL 4 MONTH) + INTERVAL 2 DAY, '08:00:00') + INTERVAL 17 HOUR), @a2, @a8, (TIMESTAMP((@mesiac - INTERVAL 4 MONTH) + INTERVAL 2 DAY, '08:00:00') - INTERVAL 6 DAY)),
       (UNHEX('d5bdb2cf39194bfc929c6287c1bf30cc'), 'other', 'Prevzatie dokumentácie na úrade', 'APPROVED', @v1, @u9,
        TIMESTAMP((@mesiac - INTERVAL 4 MONTH) + INTERVAL 5 DAY, '08:00:00'), (TIMESTAMP((@mesiac - INTERVAL 4 MONTH) + INTERVAL 5 DAY, '08:00:00') + INTERVAL 20 HOUR), @a3, @a9, (TIMESTAMP((@mesiac - INTERVAL 4 MONTH) + INTERVAL 5 DAY, '08:00:00') - INTERVAL 2 DAY)),
       (UNHEX('4ba09fa953b44c36907047648762e932'), 'business_trip', 'Porada na regionálnom pracovisku', 'APPROVED', @v1, @u1,
        TIMESTAMP((@mesiac - INTERVAL 4 MONTH) + INTERVAL 8 DAY, '08:00:00'), (TIMESTAMP((@mesiac - INTERVAL 4 MONTH) + INTERVAL 8 DAY, '08:00:00') + INTERVAL 23 HOUR), @a4, @a1, (TIMESTAMP((@mesiac - INTERVAL 4 MONTH) + INTERVAL 8 DAY, '08:00:00') - INTERVAL 3 DAY)),
       (UNHEX('6056471a36084d619b18499cc7767a49'), 'client_visit', 'Pracovné stretnutie u zákazníka', 'APPROVED', @v7, @u8,
        TIMESTAMP((@mesiac - INTERVAL 4 MONTH) + INTERVAL 23 DAY, '08:00:00'), (TIMESTAMP((@mesiac - INTERVAL 4 MONTH) + INTERVAL 23 DAY, '08:00:00') + INTERVAL 26 HOUR), @a5, @a2, (TIMESTAMP((@mesiac - INTERVAL 4 MONTH) + INTERVAL 23 DAY, '08:00:00') - INTERVAL 4 DAY)),
       (UNHEX('abf3226f75104f29a9457d9824ba5fdd'), 'on_site_work', 'Obhliadka miesta montáže', 'APPROVED', @v1, @u5,
        TIMESTAMP((@mesiac - INTERVAL 3 MONTH) + INTERVAL 2 DAY, '08:00:00'), (TIMESTAMP((@mesiac - INTERVAL 3 MONTH) + INTERVAL 2 DAY, '08:00:00') + INTERVAL 6 HOUR), @a6, @a2, (TIMESTAMP((@mesiac - INTERVAL 3 MONTH) + INTERVAL 2 DAY, '08:00:00') - INTERVAL 5 DAY)),
       (UNHEX('9c498973ff5f471c9eab23bc79c83b1b'), 'transport_of_goods', 'Rozvoz materiálu do skladu', 'APPROVED', @v1, @u7,
        TIMESTAMP((@mesiac - INTERVAL 3 MONTH) + INTERVAL 5 DAY, '08:00:00'), (TIMESTAMP((@mesiac - INTERVAL 3 MONTH) + INTERVAL 5 DAY, '08:00:00') + INTERVAL 9 HOUR), @a7, @a3, (TIMESTAMP((@mesiac - INTERVAL 3 MONTH) + INTERVAL 5 DAY, '08:00:00') - INTERVAL 6 DAY)),
       (UNHEX('eb81c1036c48438e963441cea6f05f77'), 'training', 'Školenie bezpečnosti práce', 'APPROVED', @v1, @u9,
        TIMESTAMP((@mesiac - INTERVAL 3 MONTH) + INTERVAL 8 DAY, '08:00:00'), (TIMESTAMP((@mesiac - INTERVAL 3 MONTH) + INTERVAL 8 DAY, '08:00:00') + INTERVAL 12 HOUR), @a8, @a4, (TIMESTAMP((@mesiac - INTERVAL 3 MONTH) + INTERVAL 8 DAY, '08:00:00') - INTERVAL 2 DAY)),
       (UNHEX('ec98a37902004ae5af1ad4e0db7f64cf'), 'service_maintenance', 'Odovzdanie vozidla do servisu', 'APPROVED', @v1, @u1,
        TIMESTAMP((@mesiac - INTERVAL 3 MONTH) + INTERVAL 11 DAY, '08:00:00'), (TIMESTAMP((@mesiac - INTERVAL 3 MONTH) + INTERVAL 11 DAY, '08:00:00') + INTERVAL 15 HOUR), @a9, @a5, (TIMESTAMP((@mesiac - INTERVAL 3 MONTH) + INTERVAL 11 DAY, '08:00:00') - INTERVAL 3 DAY)),
       (UNHEX('648e31f30b964e9cb0fcd3a73f6f49b4'), 'other', 'Prevzatie dokumentácie na úrade', 'APPROVED', @v1, @u2,
        TIMESTAMP((@mesiac - INTERVAL 3 MONTH) + INTERVAL 14 DAY, '08:00:00'), (TIMESTAMP((@mesiac - INTERVAL 3 MONTH) + INTERVAL 14 DAY, '08:00:00') + INTERVAL 18 HOUR), @a1, @a6, (TIMESTAMP((@mesiac - INTERVAL 3 MONTH) + INTERVAL 14 DAY, '08:00:00') - INTERVAL 4 DAY)),
       (UNHEX('11c59247449e48cea11c0efe85dc3b66'), 'business_trip', 'Porada na regionálnom pracovisku', 'DENIED', @v6, @u6,
        TIMESTAMP((@mesiac - INTERVAL 3 MONTH) + INTERVAL 23 DAY, '08:00:00'), (TIMESTAMP((@mesiac - INTERVAL 3 MONTH) + INTERVAL 23 DAY, '08:00:00') + INTERVAL 21 HOUR), @a2, @a7, (TIMESTAMP((@mesiac - INTERVAL 3 MONTH) + INTERVAL 23 DAY, '08:00:00') - INTERVAL 5 DAY)),
       (UNHEX('e517a7bd0d954dadb77265309629644f'), 'client_visit', 'Pracovné stretnutie u zákazníka', 'APPROVED', @v1, @u3,
        TIMESTAMP((@mesiac - INTERVAL 2 MONTH) + INTERVAL 2 DAY, '08:00:00'), (TIMESTAMP((@mesiac - INTERVAL 2 MONTH) + INTERVAL 2 DAY, '08:00:00') + INTERVAL 24 HOUR), @a3, @a7, (TIMESTAMP((@mesiac - INTERVAL 2 MONTH) + INTERVAL 2 DAY, '08:00:00') - INTERVAL 6 DAY)),
       (UNHEX('526b64cdb3a541cfb04614569ef50e54'), 'on_site_work', 'Obhliadka miesta montáže', 'APPROVED', @v1, @u5,
        TIMESTAMP((@mesiac - INTERVAL 2 MONTH) + INTERVAL 5 DAY, '08:00:00'), (TIMESTAMP((@mesiac - INTERVAL 2 MONTH) + INTERVAL 5 DAY, '08:00:00') + INTERVAL 27 HOUR), @a4, @a8, (TIMESTAMP((@mesiac - INTERVAL 2 MONTH) + INTERVAL 5 DAY, '08:00:00') - INTERVAL 2 DAY)),
       (UNHEX('66f371fe446a48eca38c26eb383c8939'), 'transport_of_goods', 'Rozvoz materiálu do skladu', 'APPROVED', @v5, @u5,
        TIMESTAMP((@mesiac - INTERVAL 2 MONTH) + INTERVAL 23 DAY, '08:00:00'), (TIMESTAMP((@mesiac - INTERVAL 2 MONTH) + INTERVAL 23 DAY, '08:00:00') + INTERVAL 7 HOUR), @a5, @a9, (TIMESTAMP((@mesiac - INTERVAL 2 MONTH) + INTERVAL 23 DAY, '08:00:00') - INTERVAL 3 DAY)),
       (UNHEX('f35ed3698c8b4557ba44056e34730f73'), 'training', 'Školenie bezpečnosti práce', 'APPROVED', @v1, @u2,
        TIMESTAMP((@mesiac - INTERVAL 1 MONTH) + INTERVAL 2 DAY, '08:00:00'), (TIMESTAMP((@mesiac - INTERVAL 1 MONTH) + INTERVAL 2 DAY, '08:00:00') + INTERVAL 10 HOUR), @a6, @a9, (TIMESTAMP((@mesiac - INTERVAL 1 MONTH) + INTERVAL 2 DAY, '08:00:00') - INTERVAL 4 DAY)),
       (UNHEX('1f6aad81ab884769a3c7f6e5ba526f88'), 'service_maintenance', 'Odovzdanie vozidla do servisu', 'APPROVED', @v1, @u3,
        TIMESTAMP((@mesiac - INTERVAL 1 MONTH) + INTERVAL 5 DAY, '08:00:00'), (TIMESTAMP((@mesiac - INTERVAL 1 MONTH) + INTERVAL 5 DAY, '08:00:00') + INTERVAL 13 HOUR), @a7, @a1, (TIMESTAMP((@mesiac - INTERVAL 1 MONTH) + INTERVAL 5 DAY, '08:00:00') - INTERVAL 5 DAY)),
       (UNHEX('191cb56741e64433b2947657fec86788'), 'other', 'Prevzatie dokumentácie na úrade', 'APPROVED', @v1, @u5,
        TIMESTAMP((@mesiac - INTERVAL 1 MONTH) + INTERVAL 8 DAY, '08:00:00'), (TIMESTAMP((@mesiac - INTERVAL 1 MONTH) + INTERVAL 8 DAY, '08:00:00') + INTERVAL 16 HOUR), @a8, @a2, (TIMESTAMP((@mesiac - INTERVAL 1 MONTH) + INTERVAL 8 DAY, '08:00:00') - INTERVAL 6 DAY)),
       (UNHEX('ef96434cf18b451d96386a1bce5ca8f2'), 'business_trip', 'Porada na regionálnom pracovisku', 'APPROVED', @v1, @u7,
        TIMESTAMP((@mesiac - INTERVAL 1 MONTH) + INTERVAL 11 DAY, '08:00:00'), (TIMESTAMP((@mesiac - INTERVAL 1 MONTH) + INTERVAL 11 DAY, '08:00:00') + INTERVAL 19 HOUR), @a9, @a3, (TIMESTAMP((@mesiac - INTERVAL 1 MONTH) + INTERVAL 11 DAY, '08:00:00') - INTERVAL 2 DAY)),
       (UNHEX('f1bfc421f29649b5a159dc7baf39b353'), 'client_visit', 'Pracovné stretnutie u zákazníka', 'APPROVED', @v3, @u3,
        TIMESTAMP((@mesiac - INTERVAL 1 MONTH) + INTERVAL 23 DAY, '08:00:00'), (TIMESTAMP((@mesiac - INTERVAL 1 MONTH) + INTERVAL 23 DAY, '08:00:00') + INTERVAL 22 HOUR), @a1, @a4, (TIMESTAMP((@mesiac - INTERVAL 1 MONTH) + INTERVAL 23 DAY, '08:00:00') - INTERVAL 3 DAY)),
       (UNHEX('61e8018b3d6e4d96a47ca07a39446aa4'), 'on_site_work', 'Obhliadka miesta montáže', 'PENDING', @v1, @u2,
        TIMESTAMP(@dnes + INTERVAL 3 DAY, '08:00:00'), (TIMESTAMP(@dnes + INTERVAL 3 DAY, '08:00:00') + INTERVAL 25 HOUR), @a2, @a4, TIMESTAMP(@dnes - INTERVAL 9 DAY, '09:00:00')),
       (UNHEX('d46f0ce5f095467dbc2e42111bb8b41c'), 'transport_of_goods', 'Rozvoz materiálu do skladu', 'PENDING', @v2, @u3,
        TIMESTAMP(@dnes + INTERVAL 5 DAY, '08:00:00'), (TIMESTAMP(@dnes + INTERVAL 5 DAY, '08:00:00') + INTERVAL 28 HOUR), @a3, @a5, TIMESTAMP(@dnes - INTERVAL 10 DAY, '09:00:00')),
       (UNHEX('834623d92c434065bc5e1ca3f8c6c15c'), 'training', 'Školenie bezpečnosti práce', 'PENDING', @v3, @u5,
        TIMESTAMP(@dnes + INTERVAL 7 DAY, '08:00:00'), (TIMESTAMP(@dnes + INTERVAL 7 DAY, '08:00:00') + INTERVAL 8 HOUR), @a4, @a6, TIMESTAMP(@dnes - INTERVAL 11 DAY, '09:00:00')),
       (UNHEX('9a64dacde32e4e968bddde05deffbef4'), 'service_maintenance', 'Odovzdanie vozidla do servisu', 'PENDING', @v5, @u6,
        TIMESTAMP(@dnes + INTERVAL 9 DAY, '08:00:00'), (TIMESTAMP(@dnes + INTERVAL 9 DAY, '08:00:00') + INTERVAL 11 HOUR), @a5, @a7, TIMESTAMP(@dnes - INTERVAL 12 DAY, '09:00:00')),
       (UNHEX('52b82a5137114903b0b076711b2b5c81'), 'other', 'Prevzatie dokumentácie na úrade', 'PENDING', @v6, @u7,
        TIMESTAMP(@dnes + INTERVAL 11 DAY, '08:00:00'), (TIMESTAMP(@dnes + INTERVAL 11 DAY, '08:00:00') + INTERVAL 14 HOUR), @a6, @a8, TIMESTAMP(@dnes - INTERVAL 13 DAY, '09:00:00')),
       (UNHEX('4a3670bb1413463792eaa693d4dec560'), 'business_trip', 'Porada na regionálnom pracovisku', 'PENDING', @v7, @u8,
        TIMESTAMP(@dnes + INTERVAL 13 DAY, '08:00:00'), (TIMESTAMP(@dnes + INTERVAL 13 DAY, '08:00:00') + INTERVAL 17 HOUR), @a7, @a9, TIMESTAMP(@dnes - INTERVAL 0 DAY, '09:00:00')),
       (UNHEX('5f799d37c034462096f0ec17acc83a80'), 'client_visit', 'Pracovné stretnutie u zákazníka', 'PENDING', @v8, @u9,
        TIMESTAMP(@dnes + INTERVAL 15 DAY, '08:00:00'), (TIMESTAMP(@dnes + INTERVAL 15 DAY, '08:00:00') + INTERVAL 20 HOUR), @a8, @a1, TIMESTAMP(@dnes - INTERVAL 1 DAY, '09:00:00')),
       (UNHEX('1cfc77432c0b4a658db08cbef0231f0d'), 'on_site_work', 'Obhliadka miesta montáže', 'PENDING', @v10, @u10,
        TIMESTAMP(@dnes + INTERVAL 17 DAY, '08:00:00'), (TIMESTAMP(@dnes + INTERVAL 17 DAY, '08:00:00') + INTERVAL 23 HOUR), @a9, @a2, TIMESTAMP(@dnes - INTERVAL 2 DAY, '09:00:00')),
       (UNHEX('321858c83365402299b26a7eef99263a'), 'transport_of_goods', 'Rozvoz materiálu do skladu', 'PENDING', @v11, @u11,
        TIMESTAMP(@dnes + INTERVAL 19 DAY, '08:00:00'), (TIMESTAMP(@dnes + INTERVAL 19 DAY, '08:00:00') + INTERVAL 26 HOUR), @a1, @a3, TIMESTAMP(@dnes - INTERVAL 3 DAY, '09:00:00')),
       (UNHEX('97b567d0474e42b28e60f8452893e0d1'), 'training', 'Školenie bezpečnosti práce', 'PENDING', @v1, @u13,
        TIMESTAMP(@dnes + INTERVAL 21 DAY, '08:00:00'), (TIMESTAMP(@dnes + INTERVAL 21 DAY, '08:00:00') + INTERVAL 6 HOUR), @a2, @a4, TIMESTAMP(@dnes - INTERVAL 4 DAY, '09:00:00')),
       (UNHEX('809d446d0bf8489293c03a34ef394123'), 'service_maintenance', 'Odovzdanie vozidla do servisu', 'PENDING', @v2, @u14,
        TIMESTAMP(@dnes + INTERVAL 23 DAY, '08:00:00'), (TIMESTAMP(@dnes + INTERVAL 23 DAY, '08:00:00') + INTERVAL 9 HOUR), @a3, @a5, TIMESTAMP(@dnes - INTERVAL 5 DAY, '09:00:00')),
       (UNHEX('a67a31b0c2eb48c7920fe03c6da48c2a'), 'other', 'Prevzatie dokumentácie na úrade', 'PENDING', @v3, @u2,
        TIMESTAMP(@dnes + INTERVAL 25 DAY, '08:00:00'), (TIMESTAMP(@dnes + INTERVAL 25 DAY, '08:00:00') + INTERVAL 12 HOUR), @a4, @a6, TIMESTAMP(@dnes - INTERVAL 6 DAY, '09:00:00')),
       (UNHEX('e00a86943bc64fe387a9c745f170020a'), 'business_trip', 'Porada na regionálnom pracovisku', 'PENDING', @v5, @u3,
        TIMESTAMP(@dnes + INTERVAL 27 DAY, '08:00:00'), (TIMESTAMP(@dnes + INTERVAL 27 DAY, '08:00:00') + INTERVAL 15 HOUR), @a5, @a7, TIMESTAMP(@dnes - INTERVAL 7 DAY, '09:00:00')),
       (UNHEX('8b1d355cb678453c8fe73b7c602d5f6f'), 'transport_of_goods', 'Prebiehajúci rozvoz materiálu', 'APPROVED', @v7, @u8,
        (NOW() - INTERVAL 2 HOUR), (NOW() + INTERVAL 4 HOUR), @a4, @a7, (NOW() - INTERVAL 2 DAY)) AS demo
ON DUPLICATE KEY UPDATE
    `reason` = demo.`reason`,
    `note` = demo.`note`,
    `status` = demo.`status`,
    `vehicle_id` = demo.`vehicle_id`,
    `user_id` = demo.`user_id`,
    `start_date` = demo.`start_date`,
    `end_date` = demo.`end_date`,
    `start_address` = demo.`start_address`,
    `destination_address` = demo.`destination_address`,
    `request_time` = demo.`request_time`;

COMMIT;
