# 🛒 HƯỚNG DẪN CÀI ĐẶT - WEBSITE BÁN HÀNG ĐIỆN TỬ

## 📋 YÊU CẦU HỆ THỐNG
- JDK 17+
- MySQL 8.0+
- Gradle 8.x

## ⚙️ BƯỚC 1: TẠO DATABASE

Mở MySQL Workbench hoặc command line và chạy:

```sql
CREATE DATABASE shop CHARACTER SET utf8mb4 COLLATE utf8mb4_unicode_ci;
```

## ⚙️ BƯỚC 2: CẤU HÌNH APPLICATION.PROPERTIES

Mở file: `src/main/resources/application.properties`

Cập nhật mật khẩu MySQL của bạn:
```properties
spring.datasource.password=MATKHAUCUABAN
```

## ⚙️ BƯỚC 3: CHẠY ỨNG DỤNG

### Cách 1: Sử dụng Gradle (Command Line)
```bash
# Windows
gradlew clean bootRun

# Linux/Mac
./gradlew clean bootRun
```

### Cách 2: Chạy từ IDE
1. Mở IntelliJ IDEA
2. Mở file `DemoApplication.java`
3. Click chuột phải → Run 'DemoApplication'

## ⚙️ BƯỚC 4: TRUY CẬP ỨNG DỤNG

Mở trình duyệt và truy cập:
```
http://localhost:8080
```

## 👤 TẠO TÀI KHOẢN ADMIN

### Bước 1: Đăng ký tài khoản
- Truy cập: http://localhost:8080/register
- Điền thông tin và đăng ký

### Bước 2: Update role thành ADMIN
Mở MySQL và chạy:
```sql
UPDATE users SET role = 'ROLE_ADMIN' WHERE email = 'email_cua_ban@example.com';
```

### Bước 3: Đăng nhập lại
- Logout và login lại
- Bạn sẽ thấy menu "Quản trị" trên navbar

## 📝 THÊM DỮ LIỆU MẪU

### Thêm danh mục:
```sql
INSERT INTO categories (name, thumbnail) VALUES 
('Điện thoại', 'https://via.placeholder.com/150'),
('Laptop', 'https://via.placeholder.com/150'),
('Tai nghe', 'https://via.placeholder.com/150'),
('Phụ kiện', 'https://via.placeholder.com/150');
```

### Thêm sản phẩm:
```sql
INSERT INTO products (name, description, price, quantity, category_id, thumbnail, view, featured, created_at) VALUES
('iPhone 15 Pro Max', 'Điện thoại cao cấp từ Apple', 29990000, 50, 1, 'https://via.placeholder.com/300', 0, true, NOW()),
('Samsung Galaxy S24', 'Flagship mới nhất của Samsung', 22990000, 30, 1, 'https://via.placeholder.com/300', 0, true, NOW()),
('MacBook Pro M3', 'Laptop hiệu năng cao', 45990000, 20, 2, 'https://via.placeholder.com/300', 0, true, NOW()),
('Dell XPS 15', 'Laptop doanh nhân cao cấp', 35990000, 15, 2, 'https://via.placeholder.com/300', 0, true, NOW());
```

## 🎯 TÍNH NĂNG CHÍNH

### Khách hàng:
- Đăng ký / Đăng nhập
- Xem và tìm kiếm sản phẩm
- Thêm vào giỏ hàng
- Thanh toán đơn hàng
- Xem lịch sử đơn hàng

### Admin:
- Quản lý sản phẩm (CRUD)
- Quản lý danh mục
- Quản lý người dùng
- Quản lý đơn hàng

## 🐛 XỬ LÝ LỖI THƯỜNG GẶP

### Lỗi: "Communications link failure"
**Nguyên nhân:** MySQL chưa chạy hoặc thông tin kết nối sai
**Giải pháp:** 
- Kiểm tra MySQL đã chạy chưa
- Kiểm tra lại username/password trong application.properties

### Lỗi: "Port 8080 is already in use"
**Nguyên nhân:** Port 8080 đang được sử dụng
**Giải pháp:** 
Thêm vào application.properties:
```properties
server.port=8081
```

### Lỗi: "Table 'shop.users' doesn't exist"
**Nguyên nhân:** Hibernate chưa tạo bảng
**Giải pháp:** 
Kiểm tra trong application.properties có dòng:
```properties
spring.jpa.hibernate.ddl-auto=update
```

## 📱 DEMO FLOW

1. **Trang chủ** → Xem sản phẩm nổi bật và danh mục
2. **Sản phẩm** → Xem tất cả sản phẩm, tìm kiếm, lọc
3. **Đăng ký** → Tạo tài khoản mới
4. **Đăng nhập** → Login vào hệ thống
5. **Thêm giỏ hàng** → Chọn sản phẩm và thêm
6. **Thanh toán** → Điền thông tin và đặt hàng
7. **Quản trị (Admin)** → Quản lý sản phẩm, đơn hàng

## 📞 HỖ TRỢ

Nếu gặp vấn đề, kiểm tra:
1. Console log trong IDE
2. MySQL có chạy không
3. Port 8080 có bị chiếm không
4. Java version (phải >= 17)

---
✅ Chúc bạn code vui vẻ!
