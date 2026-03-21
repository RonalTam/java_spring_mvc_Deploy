# HƯỚNG DẪN NHANH - SPRING BOOT REST API

## ✅ HOÀN THÀNH

Tôi đã hoàn thiện toàn bộ REST API cho dự án của bạn với các tính năng sau:

### 📦 Các API đã được tạo:

1. **Category API** - `/api/categories`
2. **Product API** - `/api/products`
3. **User API** - `/api/users`
4. **Order API** - `/api/orders`
5. **Order Item API** - `/api/order-items`

Mỗi API đều có đầy đủ 5 chức năng CRUD:
- ✅ GET all (Lấy danh sách)
- ✅ GET by ID (Lấy theo ID)
- ✅ POST (Tạo mới)
- ✅ PUT (Cập nhật)
- ✅ DELETE (Xóa)

---

## 🚀 CÁCH CHẠY DỰ ÁN

### Bước 1: Khởi động MySQL
**QUAN TRỌNG:** Bạn cần chạy MySQL trước!

- Nếu dùng XAMPP: Mở XAMPP Control Panel → Start MySQL
- Nếu dùng WAMP: Mở WAMP → Start MySQL
- Hoặc chạy MySQL Service trong Windows

### Bước 2: Tạo Database
Mở MySQL client (phpMyAdmin hoặc MySQL Workbench) và chạy:
```sql
CREATE DATABASE shop;
```

### Bước 3: Chạy ứng dụng
**Cách 1: Từ IntelliJ IDEA**
1. Mở file `DemoApplication.java`
2. Click vào nút Run (▶️) hoặc nhấn Shift+F10
3. Chờ ứng dụng khởi động

**Cách 2: Từ Terminal/Command Line**
```bash
cd D:\IdeaProjects\mohinh\DemoApplication
.\gradlew.bat bootRun
```

### Bước 4: Kiểm tra ứng dụng đã chạy
Khi thấy dòng này trong console là thành công:
```
Started DemoApplication in X.XXX seconds
```

Server sẽ chạy tại: **http://localhost:8080**

---

## 🧪 CÁCH TEST API BẰNG POSTMAN

### Cài đặt Postman Collection

1. Mở Postman
2. Click **Import** ở góc trên bên trái
3. Chọn file: `Postman_Collection.json` (trong thư mục dự án)
4. Click **Import**

Bạn sẽ thấy tất cả 25 API endpoints được tổ chức theo 5 nhóm!

### Test Nhanh

#### 1️⃣ Test GET All Categories
```
Method: GET
URL: http://localhost:8080/api/categories
```
Click **Send** → Kết quả: Danh sách categories (có thể rỗng lúc đầu)

#### 2️⃣ Test POST Create Category
```
Method: POST
URL: http://localhost:8080/api/categories
Headers: Content-Type: application/json
Body (raw JSON):
{
  "name": "Electronics",
  "thumbnail": "https://example.com/electronics.jpg"
}
```
Click **Send** → Kết quả: Status 201 Created

#### 3️⃣ Test GET by ID
```
Method: GET
URL: http://localhost:8080/api/categories/1
```
Click **Send** → Kết quả: Chi tiết category vừa tạo

#### 4️⃣ Test PUT Update
```
Method: PUT
URL: http://localhost:8080/api/categories/1
Headers: Content-Type: application/json
Body (raw JSON):
{
  "name": "Updated Electronics",
  "thumbnail": "https://example.com/new.jpg"
}
```

#### 5️⃣ Test DELETE
```
Method: DELETE
URL: http://localhost:8080/api/categories/1
```

---

## 📋 CẤU TRÚC DATABASE

Các bảng đã được tự động tạo bởi Hibernate:

### 1. categories
```sql
id          INT (PK, AUTO_INCREMENT)
name        VARCHAR(128)
thumbnail   VARCHAR(1024)
```

### 2. products
```sql
id          INT (PK, AUTO_INCREMENT)
name        VARCHAR(128)
description TEXT
price       DECIMAL
quantity    INT
view        INT
category_id INT (FK → categories.id)
created_at  TIMESTAMP
```

### 3. users
```sql
id       INT (PK, AUTO_INCREMENT)
email    VARCHAR(50)
password VARCHAR(255)
role     VARCHAR(45)
```

### 4. orders
```sql
id         INT (PK, AUTO_INCREMENT)
code       VARCHAR(1028)
status     VARCHAR(1028)
user_id    INT (FK → users.id)
created_at TIMESTAMP
```

### 5. order_items
```sql
id         INT (PK, AUTO_INCREMENT)
quantity   INT
price      DECIMAL
order_id   INT (FK → orders.id)
product_id INT (FK → products.id)
```

---

## 🎯 WORKFLOW TESTING MẪU

### Tạo một đơn hàng hoàn chỉnh:

**1. Tạo Category:**
```json
POST /api/categories
{
  "name": "Electronics",
  "thumbnail": "https://example.com/electronics.jpg"
}
```
→ Nhận id: 1

**2. Tạo Product:**
```json
POST /api/products
{
  "name": "iPhone 15",
  "description": "Latest iPhone",
  "price": 999.99,
  "quantity": 100,
  "view": 0,
  "category": { "id": 1 }
}
```
→ Nhận id: 1

**3. Tạo User:**
```json
POST /api/users
{
  "email": "customer@example.com",
  "password": "password123",
  "role": "CUSTOMER"
}
```
→ Nhận id: 1

**4. Tạo Order:**
```json
POST /api/orders
{
  "code": "ORD-2026-001",
  "status": "PENDING",
  "user": { "id": 1 }
}
```
→ Nhận id: 1

**5. Tạo Order Item:**
```json
POST /api/order-items
{
  "quantity": 2,
  "price": 999.99,
  "order": { "id": 1 },
  "product": { "id": 1 }
}
```

---

## ⚠️ XỬ LÝ LỖI THƯỜNG GẶP

### Lỗi 1: Connection refused
```
Caused by: java.net.ConnectException: Connection refused
```
**Nguyên nhân:** MySQL không chạy  
**Giải pháp:** Khởi động MySQL server (XAMPP/WAMP)

### Lỗi 2: Unknown database 'shop'
```
Unknown database 'shop'
```
**Nguyên nhân:** Chưa tạo database  
**Giải pháp:** Chạy `CREATE DATABASE shop;`

### Lỗi 3: Access denied for user 'root'
```
Access denied for user 'root'@'localhost'
```
**Nguyên nhân:** Sai password MySQL  
**Giải pháp:** Sửa file `application.properties`:
```properties
spring.datasource.password=your_password_here
```

### Lỗi 4: Port 8080 already in use
```
Port 8080 is already in use
```
**Nguyên nhân:** Port đang được dùng  
**Giải pháp:** Đổi port trong `application.properties`:
```properties
server.port=8081
```

---

## 📁 FILES QUAN TRỌNG

1. **API_DOCUMENTATION.md** - Tài liệu chi tiết về API
2. **Postman_Collection.json** - Import vào Postman để test
3. **application.properties** - Cấu hình database

---

## 🔧 CẤU HÌNH DATABASE

File: `src/main/resources/application.properties`
```properties
# Database
spring.datasource.url=jdbc:mysql://localhost:3306/shop
spring.datasource.username=root
spring.datasource.password=

# JPA/Hibernate
spring.jpa.hibernate.ddl-auto=update
spring.jpa.show-sql=true

# Server
server.port=8080
```

---

## 🎨 VỀ GIAO DIỆN (JSP/Thymeleaf)

Nếu bạn muốn thêm giao diện web:

### Thêm Thymeleaf (Khuyến nghị)
1. Thêm dependency vào `build.gradle`:
```gradle
implementation 'org.springframework.boot:spring-boot-starter-thymeleaf'
```

2. Tạo file HTML trong:
```
src/main/resources/templates/
└── index.html
└── categories.html
└── products.html
```

### Hoặc dùng JSP
1. Tạo thư mục:
```
src/main/webapp/WEB-INF/views/
```

2. Thêm dependency JSP vào `build.gradle`

---

## ✨ TÍNH NĂNG ĐÃ BỔ SUNG

- ✅ Tất cả entities có đầy đủ getters/setters
- ✅ JsonIgnore để tránh infinite loop khi serialize
- ✅ Service layer với interface pattern
- ✅ Repository layer kế thừa JpaRepository
- ✅ Controller trả về ResponseEntity với HTTP status chuẩn
- ✅ Tất cả relationship được map đúng
- ✅ Auto-increment ID cho tất cả entities
- ✅ Timestamp tự động cho created_at

---

## 📞 HỖ TRỢ

Nếu gặp lỗi, hãy check:
1. ✅ MySQL đã chạy chưa?
2. ✅ Database 'shop' đã tạo chưa?
3. ✅ Port 8080 có bị chiếm không?
4. ✅ Xem console log để biết lỗi cụ thể

---

**Chúc bạn code vui vẻ! 🚀**

Nếu cần hỗ trợ thêm về:
- Thêm validation
- Security/Authentication
- Giao diện web
- Pagination
- Search/Filter
- File upload

Hãy cho tôi biết nhé! 😊
