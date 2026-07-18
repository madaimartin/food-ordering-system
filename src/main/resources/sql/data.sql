INSERT INTO restaurants
(name, description, address, phone)
VALUES
    ('Bella Italia',
     'Authentic Italian cuisine with traditional recipes.',
     'Budapest, Main Street 12.',
     '+36 30 111 2233'),

    ('Sushi Master',
     'Fresh Japanese sushi and Asian specialties.',
     'Budapest, River Road 5.',
     '+36 30 222 3344'),

    ('Burger House',
     'Premium burgers made from local ingredients.',
     'Debrecen, Market Square 8.',
     '+36 30 333 4455');

INSERT INTO menu_items
(name, description, price, available, restaurant_id)
VALUES

    ('Margherita Pizza',
     'Classic pizza with tomato, mozzarella and basil.',
     8.90,
     1,
     1),

    ('Carbonara Pasta',
     'Traditional pasta with egg, parmesan and pancetta.',
     10.50,
     1,
     1),

    ('Tiramisu',
     'Classic Italian dessert with coffee and mascarpone.',
     5.20,
     1,
     1),

    ('Salmon Nigiri',
     'Fresh salmon over seasoned sushi rice.',
     6.90,
     1,
     2),

    ('California Roll',
     'Crab, avocado and cucumber sushi roll.',
     8.50,
     1,
     2),

    ('Miso Soup',
     'Traditional Japanese soup with tofu and seaweed.',
     3.90,
     1,
     2),

    ('Classic Cheeseburger',
     'Beef burger with cheddar cheese and vegetables.',
     9.90,
     1,
     3),

    ('Bacon Burger',
     'Beef burger with crispy bacon and special sauce.',
     11.50,
     1,
     3),

    ('French Fries',
     'Crispy golden potato fries.',
     3.50,
     1,
     3);