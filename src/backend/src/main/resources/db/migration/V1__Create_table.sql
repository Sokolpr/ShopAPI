create table address
(
    id      uuid primary key,
    country varchar(255) not null,
    city    varchar(255) not null,
    street  varchar(255) not null
);


create table category
(
    id       uuid primary key,
    name varchar(255) not null
);


create table images
(
    id    uuid primary key,
    image bytea
);


create table client
(
    id                uuid primary key,
    client_name       varchar(255),
    client_surname    varchar(255),
    birthday          date,
    gender            char,
    registration_date date,
    address_id        uuid references address (id) ON DELETE SET NULL

);


create table supplier
(
    id           uuid primary key,
    name         varchar(255),
    address_id   uuid references address (id) ON DELETE SET NULL,
    phone_number varchar(255)
);


create table product
(
    id               uuid primary key,
    name             varchar(255),
    category_id      uuid references category (id) ON DELETE SET NULL,
    price            numeric(19, 2),
    available_stock  int CHECK (available_stock >= 0),
    last_update_date date,
    supplier_id      uuid references supplier (id) ON DELETE SET NULL,
    image_id         uuid references images (id) ON DELETE SET NULL
);