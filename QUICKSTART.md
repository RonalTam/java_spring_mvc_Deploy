# ⚡ QUICK START GUIDE

## Bước 1: Tạo Database
```sql
CREATE DATABASE shop CHARACTER SET utf8mb4 COLLATE utf8mb4_unicode_ci;
```

## Bước 2: Cấu hình
Mở `src/main/resources/application.properties`:
```properties
spring.datasource.password=YOUR_MYSQL_PASSWORD
```

## Bước 3: Chạy ứng dụng
```bash
gradlew bootRun
```

## Bước 4: Import dữ liệu mẫu
Chạy file `database_seeder.sql` trong MySQL Workbench

## Bước 5: Đăng nhập

### Admin
- Email: admin@shop.com
- Password: admin123

### User
- Email: user@shop.com
- Password: user123

## Bước 6: Truy cập
- Website: http://localhost:8080
- Admin: http://localhost:8080/admin

---

## Các tính năng chính:

### Khách hàng:
✅ Đăng ký / Đăng nhập  
✅ Xem & tìm kiếm sản phẩm  
✅ Giỏ hàng  
✅ Thanh toán  
✅ Lịch sử đơn hàng  

### Admin:
✅ Dashboard thống kê  
✅ Quản lý sản phẩm (CRUD)  
✅ Quản lý danh mục  
✅ Quản lý đơn hàng  
✅ Quản lý người dùng  

---

## Cấu trúc dự án:

```
src/main/java/
├── config/          → SecurityConfig, WebConfig
├── controller/      → HomeController, ShopController, CartController, AuthController
│   └── admin/       → AdminController
├── dto/             → UserRegistrationDto, CheckoutDto
├── entity/          → User, Product, Category, Order, CartItem
├── repository/      → JPA Repositories
├── service/         → Business Logic Services
│   └── impl/        → Service Implementations
└── DemoApplication.java

src/main/resources/
├── static/css/      → style.css (Màu xanh-trắng)
├── templates/       → Thymeleaf Templates
│   ├── admin/       → Admin views
│   ├── auth/        → Login, Register
│   ├── shop/        → Shop views
│   ├── layout.html  → Main layout
│   └── index.html   → Homepage
└── application.properties
```

---

## Công nghệ:
- **Backend:** Java 17, Spring Boot 4.0.1, Spring Security, Spring Data JPA
- **Frontend:** Thymeleaf, Bootstrap 5, CSS3
- **Database:** MySQL 8.0
- **Build:** Gradle

---

## Support:
📧 Nếu gặp lỗi, kiểm tra:
1. MySQL đã chạy chưa?
2. Password đã đúng chưa?
3. Port 8080 có bị chiếm không?
4. Java version >= 17?

✅ Chúc bạn thành công!
