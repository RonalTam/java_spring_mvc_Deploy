# 🛒 WEBSITE BÁN HÀNG ĐIỆN TỬ - HOÀN CHỈNH

## 📌 THÔNG TIN DỰ ÁN

**Tên:** Website Thương Mại Điện Tử  
**Công nghệ:** Java Spring Boot, Spring MVC, Spring Security, Thymeleaf, MySQL  
**Phiên bản:** 1.0  
**Mục đích:** Dự án học tập Java Spring MVC cho sinh viên CNTT

---

## ✨ TÍNH NĂNG CHÍNH

### 👥 Khách hàng (User)
- ✅ Đăng ký tài khoản mới với validation
- ✅ Đăng nhập bảo mật (Spring Security + BCrypt)
- ✅ Xem danh sách sản phẩm với phân trang
- ✅ Tìm kiếm sản phẩm theo từ khóa
- ✅ Lọc sản phẩm theo danh mục
- ✅ Xem chi tiết sản phẩm
- ✅ Thêm sản phẩm vào giỏ hàng
- ✅ Cập nhật số lượng trong giỏ hàng
- ✅ Xóa sản phẩm khỏi giỏ hàng
- ✅ Thanh toán đơn hàng (Checkout)
- ✅ Xem lịch sử đơn hàng
- ✅ Quản lý thông tin cá nhân

### 👨‍💼 Quản trị viên (Admin)
- ✅ Dashboard với thống kê tổng quan
- ✅ Quản lý sản phẩm (Thêm, Sửa, Xóa)
- ✅ Quản lý danh mục sản phẩm
- ✅ Quản lý người dùng
- ✅ Quản lý đơn hàng
- ✅ Cập nhật trạng thái đơn hàng
- ✅ Đánh dấu sản phẩm nổi bật

---

## 🛠️ CÔNG NGHỆ SỬ DỤNG

### Backend
- **Java:** 17
- **Spring Boot:** 4.0.1
- **Spring MVC:** Xử lý web requests
- **Spring Data JPA:** ORM với Hibernate
- **Spring Security:** Authentication & Authorization
- **Spring Validation:** Form validation
- **BCrypt:** Mã hóa mật khẩu

### Frontend
- **Thymeleaf:** Template engine
- **Bootstrap 5:** Responsive framework
- **Bootstrap Icons:** Icon library
- **CSS3:** Custom styling (Màu xanh dương - trắng)

### Database
- **MySQL:** 8.0+

### Build Tool
- **Gradle:** 8.x

---

## 📂 CẤU TRÚC DỰ ÁN

```
DemoApplication/
├── src/main/java/com/example/demo/
│   ├── config/
│   │   ├── SecurityConfig.java          → Spring Security configuration
│   │   └── WebConfig.java
│   ├── controller/
│   │   ├── admin/
│   │   │   └── AdminController.java     → Admin CRUD operations
│   │   ├── AuthController.java          → Login, Register
│   │   ├── CartController.java          → Shopping cart
│   │   ├── HomeController.java          → Homepage
│   │   └── ShopController.java          → Shop pages
│   ├── dto/
│   │   ├── CheckoutDto.java             → Checkout form
│   │   └── UserRegistrationDto.java     → Registration form
│   ├── entity/
│   │   ├── CartItem.java                → Cart items
│   │   ├── Category.java                → Product categories
│   │   ├── Order.java                   → Orders
│   │   ├── OrderItem.java               → Order details
│   │   ├── Product.java                 → Products
│   │   └── User.java                    → Users
│   ├── repository/
│   │   ├── CartItemRepository.java
│   │   ├── CategoryRepository.java
│   │   ├── OrderItemRepository.java
│   │   ├── OrderRepository.java
│   │   ├── ProductRepository.java
│   │   └── UserRepository.java
│   ├── service/
│   │   ├── impl/                        → Service implementations
│   │   ├── CartService.java
│   │   ├── CategoryService.java
│   │   ├── CustomUserDetailsService.java
│   │   ├── OrderService.java
│   │   ├── ProductService.java
│   │   └── UserService.java
│   └── DemoApplication.java             → Main application
│
├── src/main/resources/
│   ├── static/css/
│   │   └── style.css                    → Custom CSS (Blue-White theme)
│   ├── templates/
│   │   ├── admin/
│   │   │   ├── dashboard.html           → Admin dashboard
│   │   │   └── products/
│   │   │       ├── form.html            → Product form
│   │   │       └── list.html            → Product list
│   │   ├── auth/
│   │   │   ├── login.html               → Login page
│   │   │   └── register.html            → Registration page
│   │   ├── shop/
│   │   │   ├── cart.html                → Shopping cart
│   │   │   ├── checkout.html            → Checkout page
│   │   │   ├── index.html               → Shop home
│   │   │   ├── order-success.html       → Order success
│   │   │   ├── product-detail.html      → Product detail
│   │   │   └── products.html            → Product listing
│   │   ├── index.html                   → Homepage
│   │   └── layout.html                  → Master layout
│   └── application.properties           → Configuration
│
├── build.gradle                         → Gradle dependencies
├── database_seeder.sql                  → Sample data
├── SETUP_GUIDE.md                       → Setup instructions
├── QUICKSTART.md                        → Quick start guide
└── PROJECT_FILES.md                     → Project structure
```

---

## ⚙️ HƯỚNG DẪN CÀI ĐẶT

### Bước 1: Cài đặt phần mềm cần thiết
- ✅ JDK 17+
- ✅ MySQL 8.0+
- ✅ IntelliJ IDEA / Eclipse
- ✅ Git (optional)

### Bước 2: Tạo database
```sql
CREATE DATABASE shop CHARACTER SET utf8mb4 COLLATE utf8mb4_unicode_ci;
```

### Bước 3: Cấu hình kết nối
Mở `src/main/resources/application.properties`:
```properties
spring.datasource.url=jdbc:mysql://localhost:3306/shop?useSSL=false&serverTimezone=UTC
spring.datasource.username=root
spring.datasource.password=YOUR_PASSWORD_HERE
```

### Bước 4: Build dự án
```bash
# Windows
gradlew clean build

# Linux/Mac
./gradlew clean build
```

### Bước 5: Chạy ứng dụng
```bash
# Windows
gradlew bootRun

# Linux/Mac
./gradlew bootRun
```

Hoặc chạy từ IDE: `Run DemoApplication.java`

### Bước 6: Import dữ liệu mẫu
Chạy file `database_seeder.sql` trong MySQL Workbench

### Bước 7: Truy cập ứng dụng
```
http://localhost:8080
```

---

## 👤 TÀI KHOẢN MẶC ĐỊNH

### Admin
- **Email:** admin@shop.com
- **Password:** admin123
- **Quyền:** Toàn quyền quản trị

### User
- **Email:** user@shop.com
- **Password:** user123
- **Quyền:** Khách hàng

> **Lưu ý:** Bạn cần import `database_seeder.sql` để có tài khoản mặc định.

---

## 🎨 GIAO DIỆN

### Màu sắc chủ đạo
- **Primary:** Xanh dương (#0d6efd)
- **Secondary:** Trắng (#ffffff)
- **Success:** Xanh lá (#198754)
- **Danger:** Đỏ (#dc3545)
- **Warning:** Vàng (#ffc107)

### Đặc điểm UI/UX
- ✅ Responsive design (Mobile, Tablet, Desktop)
- ✅ Bootstrap 5 components
- ✅ Bootstrap Icons
- ✅ Smooth animations
- ✅ User-friendly interface
- ✅ Flash messages
- ✅ Form validation
- ✅ Loading states

---

## 🔐 BẢO MẬT

- ✅ **Spring Security:** Authentication & Authorization
- ✅ **BCrypt:** Password hashing (10 rounds)
- ✅ **CSRF Protection:** Enabled
- ✅ **Role-based Access:** USER, ADMIN
- ✅ **Session Management:** HTTP Sessions
- ✅ **SQL Injection Protection:** JPA Prepared Statements

---

## 📊 DATABASE SCHEMA

### Tables:
1. **users** - Thông tin người dùng
2. **categories** - Danh mục sản phẩm
3. **products** - Sản phẩm
4. **cart_items** - Giỏ hàng
5. **orders** - Đơn hàng
6. **order_items** - Chi tiết đơn hàng

---

## 🚀 CHỨC NĂNG DEMO

### Flow người dùng:
1. Truy cập trang chủ → Xem sản phẩm nổi bật
2. Đăng ký tài khoản → Nhập thông tin
3. Đăng nhập → Vào hệ thống
4. Tìm kiếm sản phẩm → Theo tên hoặc danh mục
5. Xem chi tiết → Thông tin sản phẩm
6. Thêm vào giỏ → Chọn số lượng
7. Thanh toán → Nhập địa chỉ giao hàng
8. Hoàn tất đơn hàng → Thông báo thành công

### Flow admin:
1. Đăng nhập với tài khoản admin
2. Truy cập Dashboard → Xem thống kê
3. Quản lý sản phẩm → CRUD operations
4. Quản lý đơn hàng → Cập nhật trạng thái
5. Quản lý người dùng → Xem danh sách

---

## 🐛 XỬ LÝ LỖI THƯỜNG GẶP

### 1. Lỗi kết nối database
```
Error: Communications link failure
```
**Giải pháp:** Kiểm tra MySQL đã chạy và thông tin kết nối đúng

### 2. Port đã được sử dụng
```
Port 8080 is already in use
```
**Giải pháp:** Thay đổi port trong `application.properties`:
```properties
server.port=8081
```

### 3. Dependencies không tải được
```
Could not resolve dependencies
```
**Giải pháp:** 
```bash
gradlew clean build --refresh-dependencies
```

### 4. Template không tìm thấy
```
TemplateInputException
```
**Giải pháp:** Kiểm tra đường dẫn template và tên file

---

## 📚 TÀI LIỆU THAM KHẢO

- [Spring Boot Docs](https://spring.io/projects/spring-boot)
- [Spring Security Reference](https://docs.spring.io/spring-security/reference/)
- [Thymeleaf Tutorial](https://www.thymeleaf.org/doc/tutorials/3.1/usingthymeleaf.html)
- [Bootstrap 5 Docs](https://getbootstrap.com/docs/5.3/)
- [MySQL Documentation](https://dev.mysql.com/doc/)

---

## 📝 TODO (Tùy chọn nâng cao)

- [ ] Upload hình ảnh lên server
- [ ] Email notifications
- [ ] Payment gateway integration
- [ ] Advanced search & filters
- [ ] Product reviews & ratings
- [ ] Wishlist functionality
- [ ] Order tracking
- [ ] Export reports (PDF, Excel)
- [ ] Real-time notifications
- [ ] Multi-language support

---

## 👨‍💻 TÁC GIẢ

Dự án được phát triển cho mục đích học tập môn Java Spring MVC

---

## 📄 LICENSE

This project is open source for educational purposes.

---

## 🎉 KẾT LUẬN

Dự án website bán hàng điện tử hoàn chỉnh với đầy đủ tính năng:
- ✅ Frontend responsive với Bootstrap 5
- ✅ Backend Spring Boot với Spring Security
- ✅ Database MySQL với quan hệ đầy đủ
- ✅ Authentication & Authorization
- ✅ Shopping cart & Checkout
- ✅ Admin panel
- ✅ Documentation đầy đủ

**Dự án sẵn sàng để demo và mở rộng!**

---

📧 **Hỗ trợ:** Xem file `SETUP_GUIDE.md` để biết thêm chi tiết!

✨ **Chúc bạn học tốt và code vui vẻ!**
