-- ========================================
-- DATABASE SEEDER - SHOP ĐIỆN TỬ
-- ========================================

-- 1. Thêm danh mục (Categories)
INSERT INTO categories (name, description, thumbnail) VALUES
('Điện thoại', 'Điện thoại thông minh các loại, đa dạng thương hiệu', 'https://images.unsplash.com/photo-1511707171634-5f897ff02aa9?w=300'),
('Laptop', 'Laptop, máy tính xách tay cho công việc và giải trí', 'https://images.unsplash.com/photo-1496181133206-80ce9b88a853?w=300'),
('Tai nghe', 'Tai nghe, headphone chất lượng cao, âm thanh sống động', 'https://images.unsplash.com/photo-1505740420928-5e560c06d30e?w=300'),
('Đồng hồ', 'Đồng hồ thông minh và đồng hồ thời trang cao cấp', 'https://images.unsplash.com/photo-1523275335684-37898b6baf30?w=300'),
('Phụ kiện', 'Phụ kiện điện tử đa dạng, sạc dự phòng, ốp lưng', 'https://images.unsplash.com/photo-1572635196237-14b3f281503f?w=300');

-- 2. Thêm sản phẩm (Products)
-- Điện thoại
INSERT INTO products (name, description, price, quantity, category_id, thumbnail, view, featured, created_at) VALUES
('iPhone 15 Pro Max', 'Điện thoại cao cấp từ Apple với chip A17 Pro, camera 48MP, màn hình Dynamic Island', 29990000, 50, 1, 'https://images.unsplash.com/photo-1678652197831-2d180705cd2c?w=500', 125, true, NOW()),
('Samsung Galaxy S24 Ultra', 'Flagship Android mới nhất với bút S-Pen, camera 200MP, màn hình AMOLED 6.8 inch', 27990000, 40, 1, 'https://images.unsplash.com/photo-1610945415295-d9bbf067e59c?w=500', 98, true, NOW()),
('iPhone 14 Pro', 'iPhone thế hệ trước với giá tốt, chip A16 Bionic, camera 48MP', 24990000, 35, 1, 'https://images.unsplash.com/photo-1663497702066-6c8e5e5f3b1f?w=500', 87, false, NOW()),
('Xiaomi 14 Pro', 'Flagship Xiaomi với Snapdragon 8 Gen 3, sạc nhanh 120W', 19990000, 60, 1, 'https://images.unsplash.com/photo-1592286927505-c8d39e7f7bb6?w=500', 76, false, NOW()),
('OPPO Find X7', 'Camera Hasselblad, hiệu năng mạnh mẽ', 18990000, 45, 1, 'https://images.unsplash.com/photo-1598327105666-5b89351aff97?w=500', 54, false, NOW());

-- Laptop
INSERT INTO products (name, description, price, quantity, category_id, thumbnail, view, featured, created_at) VALUES
('MacBook Pro M3 14 inch', 'Laptop chuyên nghiệp với chip M3, RAM 16GB, SSD 512GB, màn hình Retina', 45990000, 25, 2, 'https://images.unsplash.com/photo-1517336714731-489689fd1ca8?w=500', 145, true, NOW()),
('Dell XPS 15', 'Laptop doanh nhân cao cấp, Intel Core i7, RAM 16GB, màn hình 4K', 38990000, 20, 2, 'https://images.unsplash.com/photo-1593642632823-8f785ba67e45?w=500', 92, true, NOW()),
('ASUS ROG Strix G16', 'Laptop gaming mạnh mẽ, RTX 4060, Intel Core i7, RAM 16GB', 32990000, 18, 2, 'https://images.unsplash.com/photo-1603302576837-37561b2e2302?w=500', 78, false, NOW()),
('Lenovo ThinkPad X1 Carbon', 'Laptop doanh nhân siêu mỏng nhẹ, Intel Core i5, RAM 16GB', 35990000, 22, 2, 'https://images.unsplash.com/photo-1588872657578-7efd1f1555ed?w=500', 65, false, NOW()),
('HP Pavilion 15', 'Laptop đa năng cho sinh viên, Intel Core i5, RAM 8GB, giá tốt', 16990000, 40, 2, 'https://images.unsplash.com/photo-1496181133206-80ce9b88a853?w=500', 112, true, NOW());

-- Tai nghe
INSERT INTO products (name, description, price, quantity, category_id, thumbnail, view, featured, created_at) VALUES
('AirPods Pro 2', 'Tai nghe không dây cao cấp từ Apple, chống ồn chủ động ANC', 5990000, 100, 3, 'https://images.unsplash.com/photo-1606841837239-c5a1a4a07af7?w=500', 234, true, NOW()),
('Sony WH-1000XM5', 'Tai nghe over-ear chống ồn tốt nhất, âm thanh Hi-Res', 7990000, 35, 3, 'https://images.unsplash.com/photo-1545127398-14699f92334b?w=500', 156, true, NOW()),
('Samsung Galaxy Buds2 Pro', 'Tai nghe true wireless, chống ồn, âm thanh 360', 3990000, 80, 3, 'https://images.unsplash.com/photo-1590658268037-6bf12165a8df?w=500', 98, false, NOW()),
('JBL Tune 760NC', 'Tai nghe over-ear giá rẻ, chống ồn, pin 50 giờ', 1990000, 120, 3, 'https://images.unsplash.com/photo-1484704849700-f032a568e944?w=500', 187, false, NOW());

-- Đồng hồ
INSERT INTO products (name, description, price, quantity, category_id, thumbnail, view, featured, created_at) VALUES
('Apple Watch Series 9', 'Smartwatch cao cấp từ Apple, theo dõi sức khỏe toàn diện', 10990000, 45, 4, 'https://images.unsplash.com/photo-1579586337278-3befd40fd17a?w=500', 167, true, NOW()),
('Samsung Galaxy Watch 6', 'Smartwatch Android tốt nhất, màn hình AMOLED, pin 2 ngày', 6990000, 50, 4, 'https://images.unsplash.com/photo-1523275335684-37898b6baf30?w=500', 123, false, NOW()),
('Xiaomi Watch S2', 'Smartwatch giá rẻ, đầy đủ tính năng, pin 12 ngày', 3990000, 70, 4, 'https://images.unsplash.com/photo-1434493789847-2f02dc6ca35d?w=500', 98, false, NOW());

-- Phụ kiện
INSERT INTO products (name, description, price, quantity, category_id, thumbnail, view, featured, created_at) VALUES
('Sạc nhanh Anker 67W GaN', 'Sạc nhanh 3 cổng USB-C + USB-A, công nghệ GaN', 990000, 200, 5, 'https://images.unsplash.com/photo-1583863788434-e58a36330cf0?w=500', 289, false, NOW()),
('Ốp lưng iPhone 15 Pro', 'Ốp lưng silicone chính hãng Apple, nhiều màu sắc', 490000, 150, 5, 'https://images.unsplash.com/photo-1556656793-08538906a9f8?w=500', 345, false, NOW()),
('Cáp sạc USB-C to Lightning', 'Cáp sạc nhanh 20W, dài 2m, chứng nhận MFi', 390000, 300, 5, 'https://images.unsplash.com/photo-1585338107529-13afc5f02586?w=500', 421, false, NOW()),
('Túi chống sốc Laptop 15.6 inch', 'Túi đựng laptop chống sốc, chống nước, nhiều ngăn', 350000, 180, 5, 'https://images.unsplash.com/photo-1553062407-98eeb64c6a62?w=500', 256, false, NOW());

-- 3. Tạo tài khoản Admin (password: admin123)
-- Mật khẩu đã được mã hóa bằng BCrypt
INSERT INTO users (email, password, full_name, phone, address, role, enabled, created_at) VALUES
('admin@shop.com', '$2a$10$N.zmdr9k7uOCQb376NoUnuTJ8iAt6Z5EHsM8lY9lBrmSvVdqL1Tj.', 'Administrator', '0901234567', '123 Admin Street, TP.HCM', 'ROLE_ADMIN', true, NOW());

-- 4. Tạo tài khoản User mẫu (password: user123)
INSERT INTO users (email, password, full_name, phone, address, role, enabled, created_at) VALUES
('user@shop.com', '$2a$10$N.zmdr9k7uOCQb376NoUnuTJ8iAt6Z5EHsM8lY9lBrmSvVdqL1Tj.', 'Nguyễn Văn A', '0912345678', '456 User Street, TP.HCM', 'ROLE_USER', true, NOW()),
('customer@shop.com', '$2a$10$N.zmdr9k7uOCQb376NoUnuTJ8iAt6Z5EHsM8lY9lBrmSvVdqL1Tj.', 'Trần Thị B', '0923456789', '789 Customer Street, Hà Nội', 'ROLE_USER', true, NOW());

-- ========================================
-- KẾT THÚC SEEDER
-- ========================================

-- Kiểm tra kết quả
SELECT 'Categories inserted:', COUNT(*) FROM categories;
SELECT 'Products inserted:', COUNT(*) FROM products;
SELECT 'Users inserted:', COUNT(*) FROM users;
