-- ========================================
-- ADD DESCRIPTION COLUMN TO CATEGORIES
-- ========================================

-- Thêm cột description vào bảng categories
ALTER TABLE categories
ADD COLUMN description VARCHAR(1024) NULL AFTER name;

-- Cập nhật mô tả cho các danh mục hiện có
UPDATE categories SET description = 'Điện thoại thông minh các loại' WHERE name = 'Điện thoại';
UPDATE categories SET description = 'Laptop, máy tính xách tay' WHERE name = 'Laptop';
UPDATE categories SET description = 'Tai nghe, headphone chất lượng cao' WHERE name = 'Tai nghe';
UPDATE categories SET description = 'Đồng hồ thông minh và đồng hồ thời trang' WHERE name = 'Đồng hồ';
UPDATE categories SET description = 'Phụ kiện điện tử đa dạng' WHERE name = 'Phụ kiện';

SELECT 'Column description added to categories table successfully!' as message;
