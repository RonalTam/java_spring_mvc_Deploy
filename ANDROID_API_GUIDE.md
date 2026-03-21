# API Documentation for Android App
## E-Commerce REST API

### Base URL
```
http://localhost:8080
```
*Thay localhost bằng IP máy tính hoặc domain của bạn khi deploy*

---

## 📱 Hướng dẫn sử dụng với Android

### 1. Import Postman Collection
- Mở Postman
- Click **Import** → chọn file `Postman_Collection_Android_API.json`
- Collection sẽ được import với tất cả các API endpoint

### 2. Cấu hình Environment
- Trong Postman, tạo Environment mới
- Thêm biến `base_url` với giá trị `http://YOUR_IP:8080`
- Ví dụ: `http://192.168.1.100:8080` (IP máy tính chạy Spring Boot)

### 3. Test API
- Chạy ứng dụng Spring Boot trước
- Trong Postman, chọn request cần test và click **Send**

---

## 🔐 Authentication

### Login
**POST** `/api/auth/login`

**Request Body:**
```json
{
  "email": "admin@gmail.com",
  "password": "123456"
}
```

**Response Success (200):**
```json
{
  "success": true,
  "message": "Đăng nhập thành công",
  "user": {
    "id": 1,
    "email": "admin@gmail.com",
    "fullName": "Admin User",
    "phone": "0123456789",
    "address": "123 Address",
    "role": "ROLE_ADMIN"
  }
}
```

---

## 🛒 Cart API (ĐÃ FIX - SỬ DỤNG /api/cart)

### ⚠️ LƯU Ý QUAN TRỌNG
**Endpoints cũ `/shop/cart` trả về HTML, KHÔNG dùng cho Android!**
**Sử dụng endpoints mới `/api/cart` - Trả về JSON!**

### Get Cart
**GET** `/api/cart`

**Response (200):**
```json
{
  "success": true,
  "message": "Lấy giỏ hàng thành công",
  "cartItems": [
    {
      "id": 1,
      "quantity": 2,
      "product": {
        "id": 1,
        "name": "iPhone 15 Pro Max",
        "price": 29990000,
        "thumbnail": "https://example.com/image.jpg"
      },
      "subTotal": 59980000
    }
  ],
  "cartTotal": 59980000,
  "itemCount": 2
}
```

---

### Add to Cart
**POST** `/api/cart/add`

**Content-Type:** `application/json`

**Request Body:**
```json
{
  "productId": 1,
  "quantity": 1
}
```

**Response (200):**
```json
{
  "success": true,
  "message": "Đã thêm sản phẩm vào giỏ hàng",
  "cartItems": [...],
  "cartTotal": 29990000,
  "itemCount": 1
}
```

**Android Example:**
```java
// Model class
public class AddToCartRequest {
    private int productId;
    private int quantity;
    
    public AddToCartRequest(int productId, int quantity) {
        this.productId = productId;
        this.quantity = quantity;
    }
    // getters, setters
}

// Model Response
public class CartResponse {
    private boolean success;
    private String message;
    private List<CartItem> cartItems;
    private BigDecimal cartTotal;
    private int itemCount;
    // getters, setters
}

// Retrofit interface
@POST("api/cart/add")
Call<CartResponse> addToCart(@Body AddToCartRequest request);

// Usage
AddToCartRequest request = new AddToCartRequest(1, 1);
apiService.addToCart(request).enqueue(new Callback<CartResponse>() {
    @Override
    public void onResponse(Call<CartResponse> call, Response<CartResponse> response) {
        if (response.isSuccessful() && response.body() != null) {
            CartResponse cartResponse = response.body();
            if (cartResponse.isSuccess()) {
                Toast.makeText(context, cartResponse.getMessage(), Toast.LENGTH_SHORT).show();
                // Update UI with cartItems and cartTotal
            }
        }
    }
    
    @Override
    public void onFailure(Call<CartResponse> call, Throwable t) {
        Toast.makeText(context, "Error: " + t.getMessage(), Toast.LENGTH_SHORT).show();
    }
});
```

---

### Update Cart Item
**PUT** `/api/cart/update/{id}`

**Request Body:**
```json
{
  "quantity": 3
}
```

**Response (200):**
```json
{
  "success": true,
  "message": "Đã cập nhật giỏ hàng",
  "cartItems": [...],
  "cartTotal": 89970000,
  "itemCount": 3
}
```

**Android Example:**
```java
@PUT("api/cart/update/{id}")
Call<CartResponse> updateCartItem(@Path("id") int id, @Body Map<String, Integer> body);

// Usage
Map<String, Integer> body = new HashMap<>();
body.put("quantity", 3);
apiService.updateCartItem(1, body).enqueue(new Callback<CartResponse>() {
    @Override
    public void onResponse(Call<CartResponse> call, Response<CartResponse> response) {
        if (response.isSuccessful()) {
            // Update RecyclerView
        }
    }
    
    @Override
    public void onFailure(Call<CartResponse> call, Throwable t) {
        // Handle error
    }
});
```

---

### Remove from Cart
**DELETE** `/api/cart/remove/{id}`

**Response (200):**
```json
{
  "success": true,
  "message": "Đã xóa sản phẩm khỏi giỏ hàng",
  "cartItems": [],
  "cartTotal": 0,
  "itemCount": 0
}
```

**Android Example:**
```java
@DELETE("api/cart/remove/{id}")
Call<CartResponse> removeFromCart(@Path("id") int cartItemId);

// Usage
apiService.removeFromCart(1).enqueue(...);
```

---

### Clear Cart
**DELETE** `/api/cart/clear`

**Response (200):**
```json
{
  "success": true,
  "message": "Đã xóa toàn bộ giỏ hàng",
  "cartItems": [],
  "cartTotal": 0
}
```

**Android Example:**
```java
@DELETE("api/cart/clear")
Call<CartResponse> clearCart();
```

---

### Get Cart Count
**GET** `/api/cart/count`

**Response (200):**
```json
{
  "success": true,
  "count": 5
}
```

**Android Example:**
```java
@GET("api/cart/count")
Call<Map<String, Object>> getCartCount();

// Usage - hiển thị badge số lượng items trong giỏ
apiService.getCartCount().enqueue(new Callback<Map<String, Object>>() {
    @Override
    public void onResponse(Call<Map<String, Object>> call, Response<Map<String, Object>> response) {
        if (response.isSuccessful() && response.body() != null) {
            Double count = (Double) response.body().get("count");
            // Update cart badge
            if (count != null) {
                cartBadge.setText(String.valueOf(count.intValue()));
                cartBadge.setVisibility(count > 0 ? View.VISIBLE : View.GONE);
            }
        }
    }
    
    @Override
    public void onFailure(Call<Map<String, Object>> call, Throwable t) {
        Log.e("Cart", "Error getting count: " + t.getMessage());
    }
});
```

---

## 📦 Products API

### Get All Products
**GET** `/api/products`

**Response (200):**
```json
[
  {
    "id": 1,
    "name": "iPhone 15 Pro Max",
    "description": "Điện thoại cao cấp",
    "price": 29990000,
    "quantity": 50,
    "thumbnail": "https://example.com/image.jpg",
    "featured": true,
    "view": 100,
    "category": {
      "id": 1,
      "name": "Điện thoại"
    }
  }
]
```

---

## 📚 Model Classes cho Android

### CartItem.java
```java
public class CartItem {
    private int id;
    private int quantity;
    private Product product;
    private BigDecimal subTotal;
    
    // Constructor, getters, setters
    public int getId() { return id; }
    public void setId(int id) { this.id = id; }
    
    public int getQuantity() { return quantity; }
    public void setQuantity(int quantity) { this.quantity = quantity; }
    
    public Product getProduct() { return product; }
    public void setProduct(Product product) { this.product = product; }
    
    public BigDecimal getSubTotal() { return subTotal; }
    public void setSubTotal(BigDecimal subTotal) { this.subTotal = subTotal; }
}
```

### CartResponse.java
```java
public class CartResponse {
    private boolean success;
    private String message;
    private List<CartItem> cartItems;
    private BigDecimal cartTotal;
    private int itemCount;
    
    // Getters and setters
    public boolean isSuccess() { return success; }
    public void setSuccess(boolean success) { this.success = success; }
    
    public String getMessage() { return message; }
    public void setMessage(String message) { this.message = message; }
    
    public List<CartItem> getCartItems() { return cartItems; }
    public void setCartItems(List<CartItem> cartItems) { this.cartItems = cartItems; }
    
    public BigDecimal getCartTotal() { return cartTotal; }
    public void setCartTotal(BigDecimal cartTotal) { this.cartTotal = cartTotal; }
    
    public int getItemCount() { return itemCount; }
    public void setItemCount(int itemCount) { this.itemCount = itemCount; }
}
```

### AddToCartRequest.java
```java
public class AddToCartRequest {
    private int productId;
    private int quantity;
    
    public AddToCartRequest(int productId, int quantity) {
        this.productId = productId;
        this.quantity = quantity;
    }
    
    public int getProductId() { return productId; }
    public void setProductId(int productId) { this.productId = productId; }
    
    public int getQuantity() { return quantity; }
    public void setQuantity(int quantity) { this.quantity = quantity; }
}
```

---

## 🎯 Complete Android Example - Cart Feature

### ApiService Interface
```java
public interface ApiService {
    
    // Cart APIs
    @GET("api/cart")
    Call<CartResponse> getCart();
    
    @POST("api/cart/add")
    Call<CartResponse> addToCart(@Body AddToCartRequest request);
    
    @PUT("api/cart/update/{id}")
    Call<CartResponse> updateCartItem(@Path("id") int id, @Body Map<String, Integer> body);
    
    @DELETE("api/cart/remove/{id}")
    Call<CartResponse> removeFromCart(@Path("id") int id);
    
    @DELETE("api/cart/clear")
    Call<CartResponse> clearCart();
    
    @GET("api/cart/count")
    Call<Map<String, Object>> getCartCount();
}
```

### CartActivity.java Example
```java
public class CartActivity extends AppCompatActivity {
    
    private RecyclerView recyclerView;
    private CartAdapter adapter;
    private TextView tvTotal;
    private Button btnCheckout;
    private ApiService apiService;
    
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_cart);
        
        apiService = RetrofitClient.getApiService();
        
        recyclerView = findViewById(R.id.recyclerView);
        tvTotal = findViewById(R.id.tvTotal);
        btnCheckout = findViewById(R.id.btnCheckout);
        
        loadCart();
        
        btnCheckout.setOnClickListener(v -> {
            // Navigate to checkout
        });
    }
    
    private void loadCart() {
        apiService.getCart().enqueue(new Callback<CartResponse>() {
            @Override
            public void onResponse(Call<CartResponse> call, Response<CartResponse> response) {
                if (response.isSuccessful() && response.body() != null) {
                    CartResponse cartResponse = response.body();
                    if (cartResponse.isSuccess()) {
                        List<CartItem> items = cartResponse.getCartItems();
                        adapter = new CartAdapter(items, CartActivity.this);
                        recyclerView.setAdapter(adapter);
                        
                        // Format total
                        NumberFormat formatter = NumberFormat.getCurrencyInstance(new Locale("vi", "VN"));
                        tvTotal.setText(formatter.format(cartResponse.getCartTotal()));
                    }
                }
            }
            
            @Override
            public void onFailure(Call<CartResponse> call, Throwable t) {
                Toast.makeText(CartActivity.this, 
                    "Lỗi: " + t.getMessage(), 
                    Toast.LENGTH_SHORT).show();
            }
        });
    }
    
    private void updateQuantity(int cartItemId, int newQuantity) {
        Map<String, Integer> body = new HashMap<>();
        body.put("quantity", newQuantity);
        
        apiService.updateCartItem(cartItemId, body).enqueue(new Callback<CartResponse>() {
            @Override
            public void onResponse(Call<CartResponse> call, Response<CartResponse> response) {
                if (response.isSuccessful()) {
                    loadCart(); // Reload cart
                }
            }
            
            @Override
            public void onFailure(Call<CartResponse> call, Throwable t) {
                Toast.makeText(CartActivity.this, "Lỗi cập nhật", Toast.LENGTH_SHORT).show();
            }
        });
    }
    
    private void removeItem(int cartItemId) {
        apiService.removeFromCart(cartItemId).enqueue(new Callback<CartResponse>() {
            @Override
            public void onResponse(Call<CartResponse> call, Response<CartResponse> response) {
                if (response.isSuccessful()) {
                    Toast.makeText(CartActivity.this, "Đã xóa sản phẩm", Toast.LENGTH_SHORT).show();
                    loadCart(); // Reload cart
                }
            }
            
            @Override
            public void onFailure(Call<CartResponse> call, Throwable t) {
                Toast.makeText(CartActivity.this, "Lỗi xóa", Toast.LENGTH_SHORT).show();
            }
        });
    }
}
```

---

## 🐛 Troubleshooting

### ❌ Lỗi: "Use JsonReader.setLenient(true) to accept malformed JSON"

**Nguyên nhân:** API endpoint đang trả về HTML thay vì JSON

**Giải pháp:**
- ✅ **SỬ DỤNG:** `/api/cart` → Trả về JSON
- ❌ **KHÔNG DÙNG:** `/shop/cart` → Trả về HTML (cho web browser)

**Đảm bảo đang gọi đúng endpoint:**
```java
// ✅ ĐÚNG
@GET("api/cart")
Call<CartResponse> getCart();

// ❌ SAI - endpoint này trả về HTML
@GET("shop/cart")
Call<CartResponse> getCart();
```

---

### ❌ Lỗi: 401 Unauthorized khi gọi Cart API

**Nguyên nhân:** Chưa login hoặc session hết hạn

**Giải pháp:**
1. Gọi API `/api/auth/login` trước
2. Đảm bảo OkHttp CookieJar đã được setup
3. Cookie sẽ tự động được lưu và gửi trong các request tiếp theo

```java
// Setup CookieJar trong RetrofitClient
OkHttpClient client = new OkHttpClient.Builder()
    .cookieJar(new JavaNetCookieJar(new CookieManager()))
    .build();
```

---

## ✅ Checklist Cart Integration

- [ ] Import Postman Collection mới
- [ ] Test API `/api/cart` trong Postman (sau khi login)
- [ ] Tạo Model classes: CartItem, CartResponse, AddToCartRequest
- [ ] Thêm Cart endpoints vào ApiService interface
- [ ] Implement loadCart() method
- [ ] Implement addToCart() method
- [ ] Implement updateQuantity() method
- [ ] Implement removeItem() method
- [ ] Hiển thị cart count badge
- [ ] Test trên emulator/device

---

**Happy Coding! 🚀**
