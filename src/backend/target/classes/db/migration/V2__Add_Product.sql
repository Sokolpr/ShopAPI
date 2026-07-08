-- ============================================
-- 1. ЗАПОЛНЕНИЕ ТАБЛИЦЫ ADDRESS (АДРЕСА)
-- ============================================
INSERT INTO address (id, country, city, street)
VALUES ('11111111-1111-1111-1111-111111111111', 'Россия', 'Москва', 'ул. Тверская, д. 1'),
       ('22222222-2222-2222-2222-222222222222', 'Россия', 'Санкт-Петербург', 'Невский пр., д. 10'),
       ('33333333-3333-3333-3333-333333333333', 'Россия', 'Казань', 'ул. Баумана, д. 5'),
       ('44444444-4444-4444-4444-444444444444', 'Россия', 'Новосибирск', 'Красный пр., д. 20'),
       ('55555555-5555-5555-5555-555555555555', 'Россия', 'Екатеринбург', 'ул. Ленина, д. 15'),
       ('66666666-6666-6666-6666-666666666666', 'Россия', 'Москва', 'ул. Арбат, д. 25'),
       ('77777777-7777-7777-7777-777777777777', 'Россия', 'Краснодар', 'ул. Красная, д. 8'),
       ('88888888-8888-8888-8888-888888888888', 'Россия', 'Владивосток', 'ул. Светланская, д. 12');

-- ============================================
-- 2. ЗАПОЛНЕНИЕ ТАБЛИЦЫ CATEGORY (КАТЕГОРИИ)
-- ============================================
INSERT INTO category (id, name)
VALUES ('aaaaaaaa-aaaa-aaaa-aaaa-aaaaaaaaaaaa', 'Электроника'),
       ('bbbbbbbb-bbbb-bbbb-bbbb-bbbbbbbbbbbb', 'Бытовая техника'),
       ('cccccccc-cccc-cccc-cccc-cccccccccccc', 'Одежда'),
       ('dddddddd-dddd-dddd-dddd-dddddddddddd', 'Обувь'),
       ('eeeeeeee-eeee-eeee-eeee-eeeeeeeeeeee', 'Книги'),
       ('ffffffff-ffff-ffff-ffff-ffffffffffff', 'Игрушки'),
       ('99999999-9999-9999-9999-999999999999', 'Спорт');

-- ============================================
-- 3. ЗАПОЛНЕНИЕ ТАБЛИЦЫ IMAGES (ИЗОБРАЖЕНИЯ)
-- ============================================
INSERT INTO images (id, image)
VALUES ('aaaaaaaa-aaaa-aaaa-aaaa-aaaaaaaaaa01', NULL),
       ('aaaaaaaa-aaaa-aaaa-aaaa-aaaaaaaaaa02', NULL),
       ('aaaaaaaa-aaaa-aaaa-aaaa-aaaaaaaaaa03', NULL),
       ('aaaaaaaa-aaaa-aaaa-aaaa-aaaaaaaaaa04', NULL),
       ('aaaaaaaa-aaaa-aaaa-aaaa-aaaaaaaaaa05', NULL),
       ('aaaaaaaa-aaaa-aaaa-aaaa-aaaaaaaaaa06', NULL),
       ('aaaaaaaa-aaaa-aaaa-aaaa-aaaaaaaaaa07', NULL),
       ('aaaaaaaa-aaaa-aaaa-aaaa-aaaaaaaaaa08', NULL),
       ('aaaaaaaa-aaaa-aaaa-aaaa-aaaaaaaaaa09', NULL),
       ('aaaaaaaa-aaaa-aaaa-aaaa-aaaaaaaaaa10', NULL);

-- ============================================
-- 4. ЗАПОЛНЕНИЕ ТАБЛИЦЫ CLIENT (КЛИЕНТЫ)
-- ============================================
INSERT INTO client (id, client_name, client_surname, birthday, gender, registration_date, address_id)
VALUES ('aaaaaaaa-aaaa-aaaa-aaaa-aaaaaaaaaaa1', 'Иван', 'Иванов', '1990-05-15', 'M', '2023-01-10',
        '11111111-1111-1111-1111-111111111111'),
       ('aaaaaaaa-aaaa-aaaa-aaaa-aaaaaaaaaaa2', 'Мария', 'Петрова', '1985-08-22', 'F', '2023-02-15',
        '22222222-2222-2222-2222-222222222222'),
       ('aaaaaaaa-aaaa-aaaa-aaaa-aaaaaaaaaaa3', 'Петр', 'Сидоров', '2000-12-01', 'M', '2023-03-20',
        '33333333-3333-3333-3333-333333333333');

-- ============================================
-- 5. ЗАПОЛНЕНИЕ ТАБЛИЦЫ SUPPLIER (ПОСТАВЩИКИ)
-- ============================================
INSERT INTO supplier (id, name, address_id, phone_number)
VALUES ('bbbbbbbb-bbbb-bbbb-bbbb-bbbbbbbbbbb1', 'ООО "ТехноТрейд"', '44444444-4444-4444-4444-444444444444',
        '+7 (495) 111-11-11'),
       ('bbbbbbbb-bbbb-bbbb-bbbb-bbbbbbbbbbb2', 'ИП "СпортМастер"', '55555555-5555-5555-5555-555555555555',
        '+7 (812) 222-22-22'),
       ('bbbbbbbb-bbbb-bbbb-bbbb-bbbbbbbbbbb3', 'ООО "Книжный Мир"', '66666666-6666-6666-6666-666666666666',
        '+7 (843) 333-33-33'),
       ('bbbbbbbb-bbbb-bbbb-bbbb-bbbbbbbbbbb4', 'ООО "Электроника Плюс"', '77777777-7777-7777-7777-777777777777',
        '+7 (861) 444-44-44');

-- ============================================
-- 6. ЗАПОЛНЕНИЕ ТАБЛИЦЫ PRODUCT (ПРОДУКТЫ) - ЦЕЛЫЕ ЦЕНЫ
-- ============================================
INSERT INTO product (id, name, category_id, price, available_stock, last_update_date, supplier_id, image_id)
VALUES
    -- Электроника
    ('aaaaaaaa-aaaa-aaaa-aaaa-aaaaaaaaa001',
     'Смартфон XYZ 12 Pro',
     'aaaaaaaa-aaaa-aaaa-aaaa-aaaaaaaaaaaa',
     60000, 45, '2024-01-15',
     'bbbbbbbb-bbbb-bbbb-bbbb-bbbbbbbbbbb1',
     'aaaaaaaa-aaaa-aaaa-aaaa-aaaaaaaaaa01'),

    ('aaaaaaaa-aaaa-aaaa-aaaa-aaaaaaaaa002',
     'Ноутбук ABC 15',
     'aaaaaaaa-aaaa-aaaa-aaaa-aaaaaaaaaaaa',
     90000, 20, '2024-01-20',
     'bbbbbbbb-bbbb-bbbb-bbbb-bbbbbbbbbbb1',
     'aaaaaaaa-aaaa-aaaa-aaaa-aaaaaaaaaa02'),

    ('aaaaaaaa-aaaa-aaaa-aaaa-aaaaaaaaa003',
     'Наушники беспроводные Pro',
     'aaaaaaaa-aaaa-aaaa-aaaa-aaaaaaaaaaaa',
     5000, 120, '2024-02-01',
     'bbbbbbbb-bbbb-bbbb-bbbb-bbbbbbbbbbb1',
     'aaaaaaaa-aaaa-aaaa-aaaa-aaaaaaaaaa03'),

    -- Бытовая техника
    ('aaaaaaaa-aaaa-aaaa-aaaa-aaaaaaaaa004',
     'Холодильник двухкамерный',
     'bbbbbbbb-bbbb-bbbb-bbbb-bbbbbbbbbbbb',
     46000, 12, '2024-01-25',
     'bbbbbbbb-bbbb-bbbb-bbbb-bbbbbbbbbbb1',
     'aaaaaaaa-aaaa-aaaa-aaaa-aaaaaaaaaa04'),

    ('aaaaaaaa-aaaa-aaaa-aaaa-aaaaaaaaa005',
     'Микроволновая печь',
     'bbbbbbbb-bbbb-bbbb-bbbb-bbbbbbbbbbbb',
     8000, 35, '2024-02-05',
     'bbbbbbbb-bbbb-bbbb-bbbb-bbbbbbbbbbb1',
     'aaaaaaaa-aaaa-aaaa-aaaa-aaaaaaaaaa05'),

    -- Одежда
    ('aaaaaaaa-aaaa-aaaa-aaaa-aaaaaaaaa006',
     'Куртка зимняя мужская',
     'cccccccc-cccc-cccc-cccc-cccccccccccc',
     13000, 30, '2024-01-10',
     'bbbbbbbb-bbbb-bbbb-bbbb-bbbbbbbbbbb2',
     'aaaaaaaa-aaaa-aaaa-aaaa-aaaaaaaaaa06'),

    ('aaaaaaaa-aaaa-aaaa-aaaa-aaaaaaaaa007',
     'Платье вечернее',
     'cccccccc-cccc-cccc-cccc-cccccccccccc',
     9000, 18, '2024-01-18',
     'bbbbbbbb-bbbb-bbbb-bbbb-bbbbbbbbbbb2',
     'aaaaaaaa-aaaa-aaaa-aaaa-aaaaaaaaaa07'),

    ('aaaaaaaa-aaaa-aaaa-aaaa-aaaaaaaaa008',
     'Джинсы классические',
     'cccccccc-cccc-cccc-cccc-cccccccccccc',
     4000, 65, '2024-02-12',
     'bbbbbbbb-bbbb-bbbb-bbbb-bbbbbbbbbbb2',
     'aaaaaaaa-aaaa-aaaa-aaaa-aaaaaaaaaa08'),

    -- Обувь
    ('aaaaaaaa-aaaa-aaaa-aaaa-aaaaaaaaa009',
     'Кроссовки спортивные',
     'dddddddd-dddd-dddd-dddd-dddddddddddd',
     7500, 50, '2024-01-28',
     'bbbbbbbb-bbbb-bbbb-bbbb-bbbbbbbbbbb2',
     'aaaaaaaa-aaaa-aaaa-aaaa-aaaaaaaaaa09'),

    ('aaaaaaaa-aaaa-aaaa-aaaa-aaaaaaaaa010',
     'Ботинки зимние',
     'dddddddd-dddd-dddd-dddd-dddddddddddd',
     9000, 25, '2024-02-08',
     'bbbbbbbb-bbbb-bbbb-bbbb-bbbbbbbbbbb2',
     'aaaaaaaa-aaaa-aaaa-aaaa-aaaaaaaaaa10'),

    -- Книги
    ('aaaaaaaa-aaaa-aaaa-aaaa-aaaaaaaaa011',
     'Война и мир (комплект)',
     'eeeeeeee-eeee-eeee-eeee-eeeeeeeeeeee',
     2000, 100, '2023-12-01',
     'bbbbbbbb-bbbb-bbbb-bbbb-bbbbbbbbbbb3',
     NULL),

    ('aaaaaaaa-aaaa-aaaa-aaaa-aaaaaaaaa012',
     'Преступление и наказание',
     'eeeeeeee-eeee-eeee-eeee-eeeeeeeeeeee',
     900, 150, '2024-01-05',
     'bbbbbbbb-bbbb-bbbb-bbbb-bbbbbbbbbbb3',
     NULL),

    ('aaaaaaaa-aaaa-aaaa-aaaa-aaaaaaaaa013',
     'Мастер и Маргарита',
     'eeeeeeee-eeee-eeee-eeee-eeeeeeeeeeee',
     750, 200, '2024-02-15',
     'bbbbbbbb-bbbb-bbbb-bbbb-bbbbbbbbbbb3',
     NULL),

    -- Игрушки
    ('aaaaaaaa-aaaa-aaaa-aaaa-aaaaaaaaa014',
     'Конструктор LEGO City',
     'ffffffff-ffff-ffff-ffff-ffffffffffff',
     5000, 60, '2024-01-22',
     'bbbbbbbb-bbbb-bbbb-bbbb-bbbbbbbbbbb4',
     NULL),

    ('aaaaaaaa-aaaa-aaaa-aaaa-aaaaaaaaa015',
     'Мягкая игрушка Мишка',
     'ffffffff-ffff-ffff-ffff-ffffffffffff',
     2000, 80, '2024-02-01',
     'bbbbbbbb-bbbb-bbbb-bbbb-bbbbbbbbbbb4',
     NULL),

    -- Спорт
    ('aaaaaaaa-aaaa-aaaa-aaaa-aaaaaaaaa016',
     'Велосипед горный XC 27.5',
     '99999999-9999-9999-9999-999999999999',
     35000, 10, '2024-01-30',
     'bbbbbbbb-bbbb-bbbb-bbbb-bbbbbbbbbbb2',
     NULL),

    ('aaaaaaaa-aaaa-aaaa-aaaa-aaaaaaaaa017',
     'Набор гантелей 20 кг',
     '99999999-9999-9999-9999-999999999999',
     6000, 40, '2024-02-10',
     'bbbbbbbb-bbbb-bbbb-bbbb-bbbbbbbbbbb2',
     NULL);