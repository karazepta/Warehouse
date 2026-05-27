create table if not exists suppliers (
    id bigint primary key,
    name varchar(255) not null,
    mail varchar(255) not null
);

create table if not exists customers (
    id bigint primary key,
    name varchar(255) not null,
    surname varchar(255) not null
);

create table if not exists warehouses (
    id bigint primary key,
    name varchar(255) not null,
    address varchar(255) not null
);

create table if not exists products (
    id bigint primary key,
    supplier_id bigint not null references suppliers(id) on delete cascade,
    name varchar(255) not null,
    price numeric(12, 2) not null,
    category varchar(64) not null
);

create table if not exists supplier_products (
    supplier_id bigint not null references suppliers(id) on delete cascade,
    product_id bigint not null references products(id) on delete cascade,
    primary key (supplier_id, product_id)
);

create table if not exists warehouse_stock (
    warehouse_id bigint not null references warehouses(id) on delete cascade,
    product_id bigint not null references products(id) on delete cascade,
    quantity bigint not null,
    primary key (warehouse_id, product_id),
    check (quantity >= 0)
);
