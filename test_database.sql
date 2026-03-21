-- Simple SQL to test database connection
-- Run this in MySQL after creating database shop1

-- Test if database exists
SELECT 'Database shop1 exists!' as message;

-- Create a simple category for testing
INSERT INTO categories (id, name, thumbnail) VALUES
(1, 'Điện thoại', 'https://via.placeholder.com/150')
ON DUPLICATE KEY UPDATE name=name;

-- Create a simple product for testing
INSERT INTO products (id, name, description, price, quantity, category_id, thumbnail, view, featured, created_at) VALUES
(1, 'iPhone 15', 'Test product', 10000000, 10, 1, 'https://via.placeholder.com/300', 0, 1, NOW())
ON DUPLICATE KEY UPDATE name=name;

SELECT 'Test data inserted!' as message;
SELECT * FROM categories;
SELECT * FROM products;
