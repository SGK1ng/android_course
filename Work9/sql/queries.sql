-- Выполнять по одному запросу в Database Inspector проекта SQL Basics.
-- Чтение и выбор столбцов
SELECT * FROM email;
SELECT subject, sender FROM email;
SELECT DISTINCT folder FROM email;
-- Фильтрация и сортировка
SELECT * FROM email WHERE folder = 'inbox';
SELECT * FROM email WHERE folder = 'inbox' AND read = 0;
SELECT * FROM email WHERE starred = 1 OR read = 0;
SELECT * FROM email WHERE subject LIKE '%meeting%';
SELECT * FROM email ORDER BY received DESC LIMIT 10;
-- Агрегирование
SELECT COUNT(*) FROM email WHERE read = 0;
SELECT folder, COUNT(*) AS total FROM email GROUP BY folder ORDER BY total DESC;
-- Дополнительные примеры функций и разбивки на страницы.
SELECT subject FROM email;
SELECT MAX(received) FROM email;
SELECT MIN(received) FROM email;
SELECT DISTINCT sender FROM email;
SELECT COUNT(DISTINCT sender) FROM email;
SELECT * FROM email WHERE NOT read;
SELECT * FROM email WHERE subject LIKE '%fool' ORDER BY received ASC;
SELECT * FROM email WHERE folder = 'inbox' ORDER BY received DESC LIMIT 10 OFFSET 10;
-- Добавление, обновление и удаление тестовой строки.
INSERT INTO email (subject, sender, folder, starred, read, received)
VALUES ('Work9 test', 'work9-test@example.com', 'inbox', 0, 0, CAST(strftime('%s','now') AS INTEGER));
UPDATE email SET read = 1, starred = 1 WHERE sender = 'work9-test@example.com';
DELETE FROM email WHERE sender = 'work9-test@example.com';
