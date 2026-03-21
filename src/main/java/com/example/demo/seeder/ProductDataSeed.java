package com.example.demo.seeder;

import com.example.demo.entity.Category;
import com.example.demo.entity.Product;
import com.example.demo.service.CategoryService;
import com.example.demo.service.ProductService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.CommandLineRunner;
import org.springframework.context.annotation.Profile;
import org.springframework.core.annotation.Order;
import org.springframework.stereotype.Component;

import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.util.List;

@Component
@Profile("dev")
@Order(2)
public class ProductDataSeed implements CommandLineRunner {

    @Autowired
    private CategoryService categoryService;

    @Autowired
    private ProductService productService;

    @Override
    public void run(String... args) throws Exception {
        if (!productService.getAllProducts().isEmpty()) {
            return;
        }
        System.out.println(">>> Seeding products...");

        List<Category> categories = categoryService.findAll();
        if (categories.isEmpty()) {
            System.out.println(">>> No categories found. Run CategoryDataSeed first.");
            return;
        }

        List<ProductEntry> entries = List.of(
                entry("iPhone 15 Pro Max 256GB", "Điện thoại flagship với chip A17 Pro, camera 48MP, màn hình Super Retina XDR 6.7 inch. Thiết kế titan cao cấp.", 32990000, 50, "Điện tử", "https://images.unsplash.com/photo-1592750475338-74b7b21085ab?w=400"),
                entry("Samsung Galaxy S24 Ultra", "Flagship Android với bút S Pen, camera 200MP, màn hình Dynamic AMOLED 2X. Công nghệ AI tích hợp.", 28990000, 45, "Điện tử", "https://images.unsplash.com/photo-1610945265064-0e34e5519bbf?w=400"),
                entry("Tai nghe Sony WH-1000XM5", "Tai nghe chống ồn chủ động hàng đầu thế giới. Pin 30 giờ, âm thanh lossless.", 8990000, 80, "Điện tử", "https://images.unsplash.com/photo-1546435770-a3e426bf472b?w=400"),
                entry("Apple Watch Series 9", "Đồng hồ thông minh với chip S9, màn hình Always-On, theo dõi sức khỏe toàn diện.", 9990000, 60, "Điện tử", "https://images.unsplash.com/photo-1434493789847-2f02dc6ca35d?w=400"),
                entry("MacBook Air M3", "Laptop mỏng nhẹ với chip M3, màn hình Retina 13.6 inch. Thời lượng pin 18 giờ.", 26990000, 30, "Điện tử", "https://images.unsplash.com/photo-1517336714731-489689fd1ca8?w=400"),
                entry("Áo khoác denim nam cao cấp", "Chất liệu denim Nhật Bản, form dáng slim fit. Phù hợp mọi phong cách từ casual đến streetwear.", 890000, 120, "Thời trang", "https://images.unsplash.com/photo-1551028719-00167b16eac5?w=400"),
                entry("Váy maxi hoa nhí nữ", "Váy dạ hội lụa cao cấp, họa tiết hoa nhí thanh lịch. Thiết kế ôm dáng, phù hợp tiệc và sự kiện.", 650000, 85, "Thời trang", "https://images.unsplash.com/photo-1595777457583-95e059d581b8?w=400"),
                entry("Giày sneaker unisex", "Thiết kế minimalist, đế cao su êm ái. Màu sắc trung tính dễ phối đồ.", 450000, 200, "Thời trang", "https://images.unsplash.com/photo-1542291026-7eec264c27ff?w=400"),
                entry("Túi xách da thật", "Da bò Ý cao cấp, thiết kế timeless. Ngăn đựng laptop 14 inch.", 1200000, 40, "Thời trang", "https://images.unsplash.com/photo-1548036328-c9fa89d128fa?w=400"),
                entry("Máy pha cà phê espresso", "Công suất 1350W, bình hơi 1.8L. Pha espresso và cappuccino chuyên nghiệp tại nhà.", 3500000, 25, "Đồ gia dụng", "https://images.unsplash.com/photo-1517668808822-9ebb02f2a0e6?w=400"),
                entry("Nồi cơm điện tử cao tầng", "Dung tích 1.8L, nấu nhiều chế độ. Công nghệ nấu bằng áp suất.", 2500000, 55, "Đồ gia dụng", "https://images.unsplash.com/photo-1585659722983-3a675dabf23d?w=400"),
                entry("Máy hút bụi không dây", "Pin lithium 40 phút, lực hút mạnh. Đa chức năng hút sàn, hút bàn, hút xe hơi.", 1890000, 70, "Đồ gia dụng", "https://images.unsplash.com/photo-1558317374-067fb5f30001?w=400"),
                entry("Serum vitamin C dưỡng sáng da", "Nồng độ 20% vitamin C, giảm thâm nám, làm sáng da. Dùng được cho mọi loại da.", 420000, 150, "Mỹ phẩm", "https://images.unsplash.com/photo-1620916566398-39f1143ab7be?w=400"),
                entry("Kem chống nắng SPF50+", "Chống nước 80 phút, không gây nhờn. Bảo vệ da khỏi tia UV và ô nhiễm.", 280000, 200, "Mỹ phẩm", "https://images.unsplash.com/photo-1556228720-195a672e8a03?w=400"),
                entry("Son lì không trôi", "Màu lên chuẩn, lâu trôi 12 giờ. Công thức mềm môi, không khô.", 180000, 180, "Mỹ phẩm", "https://images.unsplash.com/photo-1586495777744-4413f21062fa?w=400"),
                entry("Combo hạt dinh dưỡng", "Mix hạnh nhân, óc chó, macca, hạt điều. Tốt cho sức khỏe tim mạch.", 250000, 100, "Thực phẩm", "https://images.unsplash.com/photo-1599599810769-bcde5a160d32?w=400"),
                entry("Mật ong nguyên chất 500ml", "Mật ong rừng Tây Bắc, không pha đường. Giàu enzyme và vitamin.", 180000, 80, "Thực phẩm", "https://images.unsplash.com/photo-1587049352846-4a222e784d38?w=400"),
                entry("Cà phê hạt rang xay 500g", "Arabica Đắk Lắk, rang medium. Hương vị đậm đà, ít chua.", 120000, 120, "Thực phẩm", "https://images.unsplash.com/photo-1447933601403-0c6688de566e?w=400"),
                entry("Bộ xếp hình LEGO", "500 mảnh, phát triển tư duy và sự khéo léo. Phù hợp trẻ 6-12 tuổi.", 350000, 60, "Đồ chơi", "https://images.unsplash.com/photo-1587654780291-39c9404d746b?w=400"),
                entry("Gấu bông cao cấp 50cm", "Chất liệu bông mềm mại, an toàn cho trẻ. Thiết kế đáng yêu.", 220000, 90, "Đồ chơi", "https://images.unsplash.com/photo-1530325553241-4f6e7690cf36?w=400"),
                entry("Sách Đắc Nhân Tâm", "Bản dịch mới, bìa cứng cao cấp. Kỹ năng giao tiếp và thu phục lòng người.", 89000, 200, "Sách & Văn phòng phẩm", "https://images.unsplash.com/photo-1544947950-fa07a98d237f?w=400"),
                entry("Bộ bút gel 12 màu", "Mực gel mượt mà, màu sắc tươi sáng. Phù hợp học tập và sáng tạo.", 45000, 300, "Sách & Văn phòng phẩm", "https://images.unsplash.com/photo-1513542789411-b6a5d4f31634?w=400"),
                entry("Giày chạy bộ nam", "Đế EVA nhẹ, êm ái. Thiết kế thông thoáng, phù hợp chạy đường dài.", 650000, 75, "Thể thao", "https://images.unsplash.com/photo-1542291026-7eec264c27ff?w=400"),
                entry("Thảm yoga cao cấp", "Độ dày 6mm, chống trượt. Kích thước 183x61cm.", 280000, 100, "Thể thao", "https://images.unsplash.com/photo-1601925260368-ae2f83cf8b7f?w=400")
        );

        for (ProductEntry e : entries) {
            Category cat = categories.stream()
                    .filter(c -> e.categoryName.equals(c.getName()))
                    .findFirst()
                    .orElse(categories.get(0));

            Product p = new Product();
            p.setName(e.name);
            p.setDescription(e.description);
            p.setThumbnail(e.thumbnail);
            p.setPrice(BigDecimal.valueOf(e.price));
            p.setQuantity(e.quantity);
            p.setView(0);
            p.setCategory(cat);
            p.setCreatedAt(LocalDateTime.now());
            productService.saveProduct(p);
        }

        System.out.println(">>> Seeded " + entries.size() + " products.");
    }

    private static ProductEntry entry(String name, String desc, int price, int qty, String categoryName, String thumbnail) {
        return new ProductEntry(name, desc, price, qty, categoryName, thumbnail);
    }

    private record ProductEntry(String name, String description, int price, int quantity, String categoryName, String thumbnail) {}
}
