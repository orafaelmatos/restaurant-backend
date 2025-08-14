create table restaurants (
    id bigserial primary key,
    name varchar(120) not null,
    cnpj varchar(32),
    address varchar(255),
    phone varchar(32),
    created_at timestamp default now()
);

create table users (
    id bigserial primary key,
    name varchar(120) not null,
    email varchar(180) not null unique,
    password_hash varchar(255) not null,
    role varchar(20) not null,
    restaurant_id bigint references restaurants(id) on delete cascade,
    created_at timestamp default now()
);

create table products (
    id bigserial primary key,
    name varchar(160) not null,
    description text,
    price numeric(12,2) not null,
    stock_quantity int not null default 0,
    restaurant_id bigint references restaurants(id) on delete cascade,
    created_at timestamp default now()
);

create table orders (
    id bigserial primary key,
    table_number int,
    customer_name varchar(160),
    status varchar(20) not null,
    created_at timestamp default now(),
    restaurant_id bigint references restaurants(id) on delete cascade
);

create table order_items (
    id bigserial primary key,
    order_id bigint references orders(id) on delete cascade,
    product_id bigint references products(id),
    quantity int not null,
    price numeric(12,2) not null
);

create table payments (
    id bigserial primary key,
    order_id bigint references orders(id) on delete cascade,
    payment_method varchar(20) not null,
    amount numeric(12,2) not null,
    status varchar(20) not null,
    created_at timestamp default now()
);
