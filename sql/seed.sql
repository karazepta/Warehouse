insert into suppliers(id, name, mail) values
    (1, 'Tech Supply', 'tech@supply.local'),
    (2, 'Food Trade', 'food@trade.local'),
    (3, 'Fashion House', 'fashion@house.local'),
    (4, 'Office Room', 'office@room.local')
on conflict (id) do nothing;

insert into customers(id, name, surname) values
    (1, 'Ivan', 'Petrov'),
    (2, 'Anna', 'Smirnova'),
    (3, 'Oleg', 'Volkov')
on conflict (id) do nothing;

insert into warehouses(id, name, address) values
    (1, 'Central Warehouse', 'Lenina 10'),
    (2, 'Reserve Warehouse', 'Sovetskaya 25')
on conflict (id) do nothing;

insert into products(id, supplier_id, name, price, category) values
    (1, 1, 'Laptop', 85000.00, 'ELECTRONICS'),
    (2, 1, 'Monitor', 23000.00, 'ELECTRONICS'),
    (3, 2, 'Chocolate', 150.00, 'FOOD'),
    (4, 3, 'Jacket', 6200.00, 'CLOTHING'),
    (5, 4, 'Desk', 14500.00, 'FURNITURE'),
    (6, 2, 'Book Set', 2100.00, 'BOOKS')
on conflict (id) do nothing;

insert into supplier_products(supplier_id, product_id) values
    (1, 1),
    (1, 2),
    (2, 3),
    (2, 6),
    (3, 4),
    (4, 5)
on conflict (supplier_id, product_id) do nothing;

insert into warehouse_stock(warehouse_id, product_id, quantity) values
    (1, 1, 5),
    (1, 2, 8),
    (1, 3, 50),
    (1, 5, 4),
    (2, 3, 70),
    (2, 4, 12),
    (2, 6, 15)
on conflict (warehouse_id, product_id) do nothing;
