-- ==========================================
-- Seed data for categories
-- ==========================================
INSERT INTO categories (name)
VALUES ('Electronics'),
       ('Books'),
       ('Clothing'),
       ('Home & Kitchen'),
       ('Sports & Outdoors');

-- ==========================================
-- Seed data for products
-- ==========================================
INSERT INTO products (name, price, "description", category_id)
VALUES ('Wireless Bluetooth Headphones', 79.99,
        'High-quality wireless headphones with noise cancellation and 30-hour battery life.', 1),
       ('Spring Boot in Action', 45.50,
        'Comprehensive guide to building production-ready applications with Spring Boot.', 2),
       ('Cotton Casual T-Shirt', 19.99, 'Comfortable 100% cotton t-shirt available in multiple colors.', 3),
       ('Stainless Steel Water Bottle', 24.99,
        'Double-walled insulated water bottle that keeps drinks cold for 24 hours.', 4),
       ('Yoga Mat Premium', 35.00, 'Non-slip exercise yoga mat with carrying strap, 6mm thick.', 5),
       ('Mechanical Keyboard RGB', 129.99,
        'Mechanical gaming keyboard with customizable RGB backlighting and Cherry MX switches.', 1),
       ('Clean Code by Robert C. Martin', 39.99,
        'Classic software development guide for writing clean, maintainable code.', 2),
       ('Winter Down Jacket', 89.99, 'Warm lightweight down jacket with water-resistant outer shell.', 3),
       ('Smart LED Light Bulbs 4-Pack', 29.99,
        'WiFi-enabled color-changing LED bulbs compatible with voice assistants.', 4),
       ('Running Shoes Men', 65.00, 'Lightweight breathable running shoes with cushioned sole and arch support.', 5),
       ('USB-C Hub Multiport Adapter', 49.99,
        '7-in-1 USB-C hub with HDMI, USB 3.0, SD card reader, and power delivery.', 1),
       ('The Pragmatic Programmer', 49.99, 'Timeless classic on software craftsmanship and best practices.', 2),
       ('Denim Jeans Slim Fit', 55.00, 'Classic slim-fit denim jeans with stretch comfort fabric.', 3),
       ('Nonstick Cookware Set 10-Piece', 149.99,
        'Complete nonstick cookware set with ceramic coating and ergonomic handles.', 4),
       ('Resistance Bands Set', 15.99, 'Set of 5 resistance bands with different tension levels for home workouts.', 5);

-- ==========================================
-- Seed data for addresses (references user_id = 1)
-- ==========================================
INSERT INTO addresses (street, city, zipcode, user_id)
VALUES ('123 Main Street', 'New York', '10001', 1),
       ('456 Oak Avenue', 'Los Angeles', '90001', 1);

-- ==========================================
-- Seed data for profiles (references user_id = 1)
-- ==========================================
INSERT INTO profiles (id, bio, phone_number, date_of_birth, loyalty_points)
VALUES (1, 'Software developer and tech enthusiast.', '+1-555-010-0001', '1990-05-15', 150);

-- ==========================================
-- Seed data for wishlist (references user_id = 1 and products)
-- ==========================================
INSERT INTO wishlist (product_id, user_id)
VALUES (2, 1),
       (6, 1),
       (10, 1);