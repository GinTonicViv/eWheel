-- Startup ked sa db vytvori
-- Vytvori iba admin pouzivatela ako zanam v tabulke
-- Spusti sa pri docker compose up
use ewheeldb;
SET NAMES utf8mb4;

INSERT INTO User (uuid, email, name, last_name, role, password, is_active, birthdate, created_at)
VALUES (UUID(), 'admin@ewheel.com', 'Jozko',
        'Mrkvicka', 'ADMIN', 'adminpass123!',
        true, '1.1.2000', '2026-12-04 19:54:00');
