-- Создаём пользователя только для чтения
CREATE USER read_only WITH PASSWORD '123';

-- Даём права на подключение к базе данных
GRANT CONNECT ON DATABASE shopapi_db TO read_only;

-- Даём права на схему public
GRANT USAGE ON SCHEMA public TO read_only;

-- Даём права SELECT на все существующие таблицы
GRANT SELECT ON ALL TABLES IN SCHEMA public TO read_only;

-- Даём права SELECT на все последовательности (для автоинкремента)
GRANT SELECT ON ALL SEQUENCES IN SCHEMA public TO read_only;

-- Устанавливаем права по умолчанию для будущих таблиц
ALTER DEFAULT PRIVILEGES IN SCHEMA public GRANT SELECT ON TABLES TO read_only;