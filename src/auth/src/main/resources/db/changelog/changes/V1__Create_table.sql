create table users
(
    id      uuid primary key,
    login varchar(255) not null,
    name    varchar(255) not null,
    surname  varchar(255) not null,
    phone_number varchar(255) not null,
    email    varchar(255) not null,
    password  varchar(255) not null,
    roles  varchar(255) not null
);


create table tokens
(
    id       uuid primary key,
    token varchar(255) not null
);

