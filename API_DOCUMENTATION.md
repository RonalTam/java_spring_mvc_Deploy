# API Documentation - Spring Boot RESTful API

## Tổng Quan Dự Án

Dự án Spring Boot với các REST API đầy đủ cho các entity: **Category, Product, User, Order, OrderItem**

## Cấu Trúc Dự Án

```
DemoApplication/
├── src/main/java/com/example/demo/
│   ├── DemoApplication.java (Main class)
│   ├── entity/
│   │   ├── Category.java
│   │   ├── Product.java
│   │   ├── User.java
│   │   ├── Order.java
│   │   └── OrderItem.java
│   ├── repository/
│   │   ├── CategoryRepository.java
│   │   ├── ProductRepository.java
│   │   ├── UserRepository.java
│   │   ├── OrderRepository.java
│   │   └── OrderItemRepository.java
│   ├── service/
│   │   ├── CategoryService.java
│   │   ├── ProductService.java
│   │   ├── UserService.java
│   │   ├── OrderService.java
│   │   ├── OrderItemService.java
│   │   └── impl/
│   │       ├── CategoryServiceImpl.java
│   │       ├── ProductServiceImpl.java
│   │       ├── UserServiceImpl.java
│   │       ├── OrderServiceImpl.java
│   │       └── OrderItemServiceImpl.java
│   └── controller/api/
│       ├── ApiCategoryController.java
│       ├── ApiProductController.java
│       ├── ApiUserController.java
│       ├── ApiOrderController.java
│       └── ApiOrderItemController.java
└── src/main/resources/
    └── application.properties
```

## Database Configuration

**application.properties:**
```properties
spring.datasource.url=jdbc:mysql://localhost:3306/shop
spring.datasource.username=root
spring.datasource.password=
spring.datasource.driver-class-name=com.mysql.cj.jdbc.Driver
spring.jpa.hibernate.ddl-auto=update
spring.jpa.show-sql=true
server.port=8080
```

**Lưu ý:** Bạn cần chạy MySQL server trước khi chạy ứng dụng!

## REST API Endpoints

### 1. Category API (`/api/categories`)

| Method | Endpoint | Description | Request Body |
|--------|----------|-------------|--------------|
| GET | `/api/categories` | Lấy tất cả categories | - |
| GET | `/api/categories/{id}` | Lấy category theo ID | - |
| POST | `/api/categories` | Tạo mới category | Category JSON |
| PUT | `/api/categories/{id}` | Cập nhật category | Category JSON |
| DELETE | `/api/categories/{id}` | Xóa category | - |

**Ví dụ Request Body (POST/PUT):**
```json
{
  "name": "Electronics",
  "thumbnail": "https://example.com/electronics.jpg"
}
```

### 2. Product API (`/api/products`)

| Method | Endpoint | Description | Request Body |
|--------|----------|-------------|--------------|
| GET | `/api/products` | Lấy tất cả products | - |
| GET | `/api/products/{id}` | Lấy product theo ID | - |
| POST | `/api/products` | Tạo mới product | Product JSON |
| PUT | `/api/products/{id}` | Cập nhật product | Product JSON |
| DELETE | `/api/products/{id}` | Xóa product | - |

**Ví dụ Request Body (POST/PUT):**
```json
{
  "name": "iPhone 15",
  "description": "Latest iPhone model",
  "price": 999.99,
  "quantity": 100,
  "view": 0,
  "category": {
    "id": 1
  }
}
```

### 3. User API (`/api/users`)

| Method | Endpoint | Description | Request Body |
|--------|----------|-------------|--------------|
| GET | `/api/users` | Lấy tất cả users | - |
| GET | `/api/users/{id}` | Lấy user theo ID | - |
| POST | `/api/users` | Tạo mới user | User JSON |
| PUT | `/api/users/{id}` | Cập nhật user | User JSON |
| DELETE | `/api/users/{id}` | Xóa user | - |

**Ví dụ Request Body (POST/PUT):**
```json
{
  "email": "user@example.com",
  "password": "password123",
  "role": "CUSTOMER"
}
```

### 4. Order API (`/api/orders`)

| Method | Endpoint | Description | Request Body |
|--------|----------|-------------|--------------|
| GET | `/api/orders` | Lấy tất cả orders | - |
| GET | `/api/orders/{id}` | Lấy order theo ID | - |
| POST | `/api/orders` | Tạo mới order | Order JSON |
| PUT | `/api/orders/{id}` | Cập nhật order | Order JSON |
| DELETE | `/api/orders/{id}` | Xóa order | - |

**Ví dụ Request Body (POST/PUT):**
```json
{
  "code": "ORD-2026-001",
  "status": "PENDING",
  "user": {
    "id": 1
  }
}
```

### 5. Order Item API (`/api/order-items`)

| Method | Endpoint | Description | Request Body |
|--------|----------|-------------|--------------|
| GET | `/api/order-items` | Lấy tất cả order items | - |
| GET | `/api/order-items/{id}` | Lấy order item theo ID | - |
| POST | `/api/order-items` | Tạo mới order item | OrderItem JSON |
| PUT | `/api/order-items/{id}` | Cập nhật order item | OrderItem JSON |
| DELETE | `/api/order-items/{id}` | Xóa order item | - |

**Ví dụ Request Body (POST/PUT):**
```json
{
  "quantity": 2,
  "price": 999.99,
  "order": {
    "id": 1
  },
  "product": {
    "id": 1
  }
}
```

## Cách Sử Dụng với Postman

### 1. GET Request
```
Method: GET
URL: http://localhost:8080/api/categories
Headers: Content-Type: application/json
```

### 2. POST Request (Create)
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

### 3. PUT Request (Update)
```
Method: PUT
URL: http://localhost:8080/api/categories/1
Headers: Content-Type: application/json
Body (raw JSON):
{
  "name": "Updated Electronics",
  "thumbnail": "https://example.com/new-electronics.jpg"
}
```

### 4. DELETE Request
```
Method: DELETE
URL: http://localhost:8080/api/categories/1
Headers: Content-Type: application/json
```

### 5. GET by ID Request
```
Method: GET
URL: http://localhost:8080/api/categories/1
Headers: Content-Type: application/json
```

## HTTP Status Codes

- **200 OK**: Request thành công (GET, PUT)
- **201 Created**: Tạo mới thành công (POST)
- **204 No Content**: Xóa thành công (DELETE)
- **404 Not Found**: Không tìm thấy resource

## Cách Chạy Ứng Dụng

### Bước 1: Khởi động MySQL Server
Đảm bảo MySQL đang chạy trên localhost:3306

### Bước 2: Tạo Database
```sql
CREATE DATABASE shop;
```

### Bước 3: Chạy ứng dụng
```bash
cd D:\IdeaProjects\mohinh\DemoApplication
.\gradlew.bat bootRun
```

Hoặc chạy từ IntelliJ IDEA: Run `DemoApplication.main()`

### Bước 4: Test API
Ứng dụng sẽ chạy tại: `http://localhost:8080`

Test với Postman hoặc trình duyệt:
- `http://localhost:8080/api/categories`
- `http://localhost:8080/api/products`
- `http://localhost:8080/api/users`
- `http://localhost:8080/api/orders`
- `http://localhost:8080/api/order-items`

## Troubleshooting

### Lỗi: Connection refused
**Nguyên nhân:** MySQL server không chạy

**Giải pháp:** 
1. Mở XAMPP/WAMP và start MySQL
2. Hoặc chạy MySQL service trong Windows Services

### Lỗi: Unknown database 'shop'
**Nguyên nhân:** Database chưa được tạo

**Giải pháp:**
```sql
CREATE DATABASE shop;
```

### Lỗi: Access denied for user 'root'
**Nguyên nhân:** Sai password MySQL

**Giải pháp:** 
Sửa file `application.properties`:
```properties
spring.datasource.password=your_mysql_password
```

## Entity Relationships

```
User (1) ---< (N) Order
Category (1) ---< (N) Product
Order (1) ---< (N) OrderItem
Product (1) ---< (N) OrderItem
```

## Technologies Used

- Spring Boot 4.0.1
- Spring Data JPA
- Hibernate 7.2.0
- MySQL 8.x
- Gradle 9.2.1
- Java 17

## Ghi Chú Quan Trọng

1. **@JsonIgnore** đã được thêm vào các relationship để tránh infinite recursion khi serialize JSON
2. Tất cả API đều trả về **ResponseEntity** với HTTP status codes chuẩn
3. Service layer sử dụng interface pattern để dễ dàng mở rộng
4. Tất cả controller đều nằm trong package `controller.api` theo cấu trúc RESTful

## File Giao Diện (JSP/Thymeleaf)

Nếu cần thêm giao diện web, có thể tạo trong:
```
src/main/resources/
└── templates/        # Thymeleaf templates
    └── static/       # CSS, JS, images
```

Hoặc cho JSP:
```
src/main/webapp/
└── WEB-INF/
    └── views/        # JSP files
```

---

**Tác giả:** AI Assistant  
**Ngày:** February 3, 2026  
**Version:** 1.0
