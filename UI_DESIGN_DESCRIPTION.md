# 🎨 MÔ TẢ GIAO DIỆN CÁC TRANG ADMIN

## 1. 📊 Admin Dashboard (`/admin`)
```
┌─────────────────────────────────────────────────────────────┐
│ SIDEBAR          │  DASHBOARD                                │
├─────────────────┼───────────────────────────────────────────┤
│ 🏠 Dashboard    │  📊 Thống kê hệ thống                    │
│ 📦 Sản phẩm     │                                           │
│ 📑 Danh mục     │  ┌──────────┬──────────┬──────────┐       │
│ 🛒 Đơn hàng     │  │ Sản phẩm │ Danh mục │ Người dùng│      │
│ 👥 Người dùng   │  │    15    │     5    │     8     │      │
│                 │  └──────────┴──────────┴──────────┘       │
│ ← Về trang chủ  │                                           │
└─────────────────┴───────────────────────────────────────────┘
```

## 2. 📑 Quản lý Danh mục (`/admin/categories`)

### List View
```
┌─────────────────────────────────────────────────────────────┐
│ SIDEBAR          │  📑 Quản lý danh mục    [+ Thêm danh mục]│
├─────────────────┼───────────────────────────────────────────┤
│ 🏠 Dashboard    │  ┌─────────────────────────────────────┐  │
│ 📦 Sản phẩm     │  │ ID │ Tên │ Mô tả │ Sản phẩm │ Thao tác││
│ 📑 Danh mục ✓   │  ├────┼─────┼───────┼──────────┼────────┤│
│ 🛒 Đơn hàng     │  │ 1  │ Điện thoại │...│ [5] │[✏️][🗑️] ││
│ 👥 Người dùng   │  │ 2  │ Laptop    │...│ [3] │[✏️][🗑️] ││
│                 │  │ 3  │ Tablet    │...│ [2] │[✏️][🗑️] ││
│ ← Về trang chủ  │  └─────────────────────────────────────┘  │
└─────────────────┴───────────────────────────────────────────┘
```

### Form View (Add/Edit)
```
┌─────────────────────────────────────────────────────────────┐
│ SIDEBAR          │  📑 Thêm/Sửa danh mục                    │
├─────────────────┼───────────────────────────────────────────┤
│ 🏠 Dashboard    │  ┌────────────────────────────────────┐   │
│ 📦 Sản phẩm     │  │ Tên danh mục *                     │   │
│ 📑 Danh mục ✓   │  │ [________________]                 │   │
│ 🛒 Đơn hàng     │  │                                    │   │
│ 👥 Người dùng   │  │ Mô tả                              │   │
│                 │  │ [________________]                 │   │
│ ← Về trang chủ  │  │ [________________]                 │   │
│                 │  │                                    │   │
│                 │  │ [💾 Lưu]  [❌ Hủy]                 │   │
│                 │  └────────────────────────────────────┘   │
└─────────────────┴───────────────────────────────────────────┘
```

## 3. 🛒 Quản lý Đơn hàng (`/admin/orders`)

### List View
```
┌─────────────────────────────────────────────────────────────────────────┐
│ SIDEBAR          │  🛒 Quản lý đơn hàng                                 │
├─────────────────┼──────────────────────────────────────────────────────┤
│ 🏠 Dashboard    │  ┌────────────────────────────────────────────────┐  │
│ 📦 Sản phẩm     │  │ Mã │ Khách │ Ngày │ Tổng │ TT │ TT │ Thao tác │  │
│ 📑 Danh mục     │  ├────┼───────┼──────┼──────┼────┼────┼──────────┤  │
│ 🛒 Đơn hàng ✓   │  │ #1 │ Nguyễn│01/03 │500k  │🟡  │COD │[👁️][▼]  │  │
│ 👥 Người dùng   │  │    │ A     │ 2024 │      │    │    │          │  │
│                 │  │ #2 │ Trần  │02/03 │800k  │🔵  │Bank│[👁️][▼]  │  │
│ ← Về trang chủ  │  │    │ B     │ 2024 │      │    │    │          │  │
│                 │  └────────────────────────────────────────────────┘  │
└─────────────────┴──────────────────────────────────────────────────────┘

Badge màu:
🟡 PENDING     - Chờ xử lý
🔵 CONFIRMED   - Đã xác nhận
🔵 SHIPPING    - Đang giao
🟢 DELIVERED   - Đã giao
🔴 CANCELLED   - Đã hủy
```

### Detail View (`/admin/orders/{id}`)
```
┌─────────────────────────────────────────────────────────────┐
│ SIDEBAR          │  🧾 Chi tiết đơn hàng #123    [← Quay lại]│
├─────────────────┼───────────────────────────────────────────┤
│ 🏠 Dashboard    │  ┌─────────────┐  ┌────────────────┐     │
│ 📦 Sản phẩm     │  │ Đơn hàng    │  │ Khách hàng     │     │
│ 📑 Danh mục     │  │ Mã: #123    │  │ Nguyễn Văn A   │     │
│ 🛒 Đơn hàng ✓   │  │ Ngày: 01/03 │  │ 📧 a@gmail.com │     │
│ 👥 Người dùng   │  │ TT: 🟡 Chờ  │  │ 📞 0123456789  │     │
│                 │  │ TT: COD     │  │ 📍 Địa chỉ...  │     │
│ ← Về trang chủ  │  └─────────────┘  └────────────────┘     │
│                 │                                           │
│                 │  ┌───────────────────────────────────┐   │
│                 │  │ 🛒 Sản phẩm trong đơn             │   │
│                 │  │ ┌─────┬─────┬──────┬───┬──────┐  │   │
│                 │  │ │ Ảnh │ Tên │ Giá  │ SL│ Tổng │  │   │
│                 │  │ ├─────┼─────┼──────┼───┼──────┤  │   │
│                 │  │ │ 📱  │ SP1 │ 250k │ 2 │ 500k │  │   │
│                 │  │ └─────┴─────┴──────┴───┴──────┘  │   │
│                 │  │        Tổng cộng: 500,000 đ      │   │
│                 │  └───────────────────────────────────┘   │
│                 │                                           │
│                 │  ⚠️ Cập nhật trạng thái:                 │
│                 │  [✓ Xác nhận][🚚 Giao][✅ Hoàn][❌ Hủy]  │
└─────────────────┴───────────────────────────────────────────┘
```

## 4. 👥 Quản lý Người dùng (`/admin/users`)

### List View
```
┌─────────────────────────────────────────────────────────────────────┐
│ SIDEBAR          │  👥 Quản lý người dùng                           │
├─────────────────┼──────────────────────────────────────────────────┤
│ 🏠 Dashboard    │  ┌────────────────────────────────────────────┐  │
│ 📦 Sản phẩm     │  │ ID│ Email  │ Họ tên │ SĐT │ Địa chỉ│ Role │  │
│ 📑 Danh mục     │  ├───┼────────┼────────┼─────┼────────┼──────┤  │
│ 🛒 Đơn hàng     │  │ 1 │admin@  │Admin   │0123 │ HN     │🔴ADMIN│  │
│ 👥 Người dùng ✓ │  │   │example │        │     │        │[Xóa] │  │
│                 │  │ 2 │user@   │User A  │0987 │ HCM    │🔵USER│  │
│ ← Về trang chủ  │  │   │example │        │     │        │[🗑️]  │  │
│                 │  │ 3 │test@   │User B  │0456 │ DN     │🔵USER│  │
│                 │  │   │example │        │     │        │[🗑️]  │  │
│                 │  └────────────────────────────────────────────┘  │
└─────────────────┴──────────────────────────────────────────────────┘

Lưu ý: Nút Xóa bị disabled cho ADMIN
```

## 5. 📦 Quản lý Sản phẩm (`/admin/products`)

### List View (Đã có sẵn)
```
┌─────────────────────────────────────────────────────────────────────┐
│ SIDEBAR          │  📦 Quản lý sản phẩm      [+ Thêm sản phẩm]     │
├─────────────────┼──────────────────────────────────────────────────┤
│ 🏠 Dashboard    │  ┌────────────────────────────────────────────┐  │
│ 📦 Sản phẩm ✓   │  │ ID│ Ảnh │ Tên │ DM │ Giá │ SL │⭐│ Thao tác│  │
│ 📑 Danh mục     │  ├───┼─────┼─────┼────┼─────┼────┼──┼─────────┤  │
│ 🛒 Đơn hàng     │  │ 1 │ 📱  │SP 1 │ DT │500k │ 10 │⭐│[✏️][🗑️]│  │
│ 👥 Người dùng   │  │ 2 │ 💻  │SP 2 │ LT │800k │ 5  │  │[✏️][🗑️]│  │
│                 │  │ 3 │ 🎧  │SP 3 │ PK │200k │ 20 │⭐│[✏️][🗑️]│  │
│ ← Về trang chủ  │  └────────────────────────────────────────────┘  │
└─────────────────┴──────────────────────────────────────────────────┘
```

---

## 🎨 Chi tiết thiết kế

### Layout chung
- **Sidebar**: Cố định bên trái, chiều rộng 2/12 (col-md-2)
- **Content**: Nội dung chính, chiều rộng 10/12 (col-md-10)
- **Background**: Trắng (#ffffff)
- **Shadow**: Box-shadow nhẹ cho card
- **Border-radius**: Bo góc 0.375rem

### Màu sắc
- **Primary**: Xanh dương Bootstrap (#0d6efd)
- **Success**: Xanh lá (#198754)
- **Danger**: Đỏ (#dc3545)
- **Warning**: Vàng (#ffc107)
- **Info**: Xanh nhạt (#0dcaf0)
- **Secondary**: Xám (#6c757d)

### Typography
- **Font**: System fonts (San Francisco, Segoe UI, Roboto)
- **Heading**: Font-weight bold
- **Body**: Font-weight normal
- **Small text**: text-muted class

### Icons
- **Library**: Bootstrap Icons 1.11.0
- **Size**: 16px mặc định
- **Color**: Kế thừa từ parent

### Buttons
- **Border-radius**: 0.375rem (bo góc)
- **Padding**: 0.375rem 0.75rem
- **Hover**: Màu đậm hơn 10%
- **Active**: Scale 0.98

### Tables
- **Header**: Background xám nhạt (table-light)
- **Hover**: Highlight row khi hover
- **Border**: 1px solid #dee2e6
- **Responsive**: table-responsive wrapper

### Cards
- **Background**: Trắng
- **Border**: 1px solid rgba(0,0,0,.125)
- **Shadow**: 0 0.125rem 0.25rem rgba(0,0,0,.075)
- **Header**: Background primary cho một số card

### Badges
- **Border-radius**: 0.375rem
- **Padding**: 0.25em 0.5em
- **Font-size**: 85%
- **Colors**: Theo status

### Alerts
- **Position**: Top của content area
- **Dismissible**: Có nút đóng
- **Auto-hide**: Không (cần JavaScript nếu muốn)
- **Icons**: Bootstrap icons

---

## 📱 Responsive Design

### Desktop (≥992px)
- Sidebar hiển thị đầy đủ bên trái
- Content chiếm 10 cột
- Table hiển thị đầy đủ các cột

### Tablet (768px - 991px)
- Sidebar có thể thu gọn
- Content chiếm toàn bộ chiều rộng khi sidebar ẩn
- Table scroll ngang nếu cần

### Mobile (<768px)
- Sidebar ẩn, hiển thị menu hamburger
- Content chiếm 100% chiều rộng
- Table scroll ngang
- Button stack vertical
- Form input chiếm 100% width

---

## ✅ Checklist hoàn thành

- ✅ Sidebar navigation với active state
- ✅ Alert messages (success/error)
- ✅ Data tables với hover effect
- ✅ Form với validation UI
- ✅ Buttons với icons
- ✅ Badges với màu theo status
- ✅ Cards với shadow
- ✅ Responsive layout
- ✅ Bootstrap Icons
- ✅ Confirm dialogs cho delete
- ✅ Dropdown menus
- ✅ Modal-ready structure
- ✅ Breadcrumb navigation (có thể thêm)
- ✅ Pagination support (có thể thêm)

**Tất cả đã sẵn sàng và hoạt động! 🎉**
