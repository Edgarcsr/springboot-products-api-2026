create table products
(
    id          varchar(255) not null primary key,
    name        varchar(255) not null,
    description varchar(255),
    price       numeric(18, 2)

);