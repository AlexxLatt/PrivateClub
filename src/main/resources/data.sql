-- ============================================
-- Тестовые данные для таблицы participants
-- ============================================
INSERT INTO participants (first_name, last_name) VALUES ('Иван', 'Иванов');
INSERT INTO participants (first_name, last_name) VALUES ('Мария', 'Петрова');
INSERT INTO participants (first_name, last_name) VALUES ('Алексей', 'Сидоров');
INSERT INTO participants (first_name, last_name) VALUES ('Елена', 'Кузнецова');
INSERT INTO participants (first_name, last_name) VALUES ('Дмитрий', 'Смирнов');

-- ============================================
-- Тестовые данные для таблицы qr_codes
-- ============================================
-- Иван Иванов (id=1) - 2 QR-кода
INSERT INTO qr_codes (uu_id, participant_id) VALUES ('a1b2c3d4-e5f6-4890-abcd-ef1234567890', 1);
INSERT INTO qr_codes (uu_id, participant_id) VALUES ('b2c3d4e5-f6a7-4901-bcde-f12345678901', 1);

-- Мария Петрова (id=2) - 1 QR-код
INSERT INTO qr_codes (uu_id, participant_id) VALUES ('c3d4e5f6-a7b8-4012-cdef-123456789012', 2);

-- Алексей Сидоров (id=3) - 3 QR-кода
INSERT INTO qr_codes (uu_id, participant_id) VALUES ('d4e5f6a7-b8c9-4123-defa-234567890123', 3);
INSERT INTO qr_codes (uu_id, participant_id) VALUES ('e5f6a7b8-c9d0-4234-efab-345678901234', 3);
INSERT INTO qr_codes (uu_id, participant_id) VALUES ('f6a7b8c9-d0e1-4345-fabc-456789012345', 3);

-- Елена Кузнецова (id=4) - без QR-кодов (для тестов)

-- Дмитрий Смирнов (id=5) - 1 QR-код
INSERT INTO qr_codes (uu_id, participant_id) VALUES ('12345678-1234-4234-8765-abcdef123456', 5);