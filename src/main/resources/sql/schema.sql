CREATE TABLE users (
                       id BIGINT IDENTITY PRIMARY KEY,
                       username VARCHAR(255) NOT NULL UNIQUE,
                       password VARCHAR(255) NOT NULL,
                       email VARCHAR(255) NOT NULL UNIQUE,
                       registration_date DATETIME2,
                       role VARCHAR(50) NOT NULL
);

CREATE TABLE restaurants (
                             id BIGINT IDENTITY PRIMARY KEY,
                             name VARCHAR(255) NOT NULL,
                             description VARCHAR(1000),
                             address VARCHAR(500),
                             phone VARCHAR(50)
);

CREATE TABLE menu_items (
                            id BIGINT IDENTITY PRIMARY KEY,
                            name VARCHAR(255) NOT NULL,
                            description VARCHAR(1000),
                            price DECIMAL(10,2) NOT NULL,
                            available BIT NOT NULL,
                            restaurant_id BIGINT NOT NULL,

                            CONSTRAINT FK_menu_items_restaurants
                                FOREIGN KEY (restaurant_id)
                                    REFERENCES restaurants(id)
);

CREATE TABLE orders (
                        id BIGINT IDENTITY PRIMARY KEY,
                        customer_id BIGINT NOT NULL,
                        restaurant_id BIGINT NOT NULL,
                        status VARCHAR(50) NOT NULL,
                        created_at DATETIME2 NOT NULL,

                        CONSTRAINT FK_orders_customer
                            FOREIGN KEY (customer_id)
                                REFERENCES users(id),

                        CONSTRAINT FK_orders_restaurant
                            FOREIGN KEY (restaurant_id)
                                REFERENCES restaurants(id)
);

CREATE TABLE order_items (
                             id BIGINT IDENTITY PRIMARY KEY,
                             order_id BIGINT NOT NULL,
                             menu_item_id BIGINT NOT NULL,
                             quantity INT NOT NULL,
                             special_instructions VARCHAR(1000),

                             CONSTRAINT FK_order_items_order
                                 FOREIGN KEY (order_id)
                                     REFERENCES orders(id),

                             CONSTRAINT FK_order_items_menu_item
                                 FOREIGN KEY (menu_item_id)
                                     REFERENCES menu_items(id)
);