package com.example.demo.seeder;

import com.example.demo.entity.Category;
import com.example.demo.service.CategoryService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.CommandLineRunner;
import org.springframework.context.annotation.Profile;
import org.springframework.core.annotation.Order;
import org.springframework.stereotype.Component;

import java.util.List;

@Component
@Profile("dev")
@Order(1)
public class CategoryDataSeed implements CommandLineRunner {

    @Autowired
    private CategoryService categoryService;

    @Override
    public void run(String... args) throws Exception {
        if (!categoryService.findAll().isEmpty()) {
            return;
        }
        System.out.println(">>> Seeding categories...");

        List<Category> categories = List.of(
                createCategory("Điện tử", "https://images.unsplash.com/photo-1498049794561-7780e7231661?w=400"),
                createCategory("Thời trang", "https://images.unsplash.com/photo-1445205170230-053b83016050?w=400"),
                createCategory("Đồ gia dụng", "https://images.unsplash.com/photo-1556909114-f6e7ad7d3136?w=400"),
                createCategory("Mỹ phẩm", "https://images.unsplash.com/photo-1596462502278-27bfdc403348?w=400"),
                createCategory("Thực phẩm", "https://images.unsplash.com/photo-1542838132-92c53300491e?w=400"),
                createCategory("Đồ chơi", "https://images.unsplash.com/photo-1587654780291-39c9404d746b?w=400"),
                createCategory("Sách & Văn phòng phẩm", "https://images.unsplash.com/photo-1512820790803-83ca734da794?w=400"),
                createCategory("Thể thao", "https://images.unsplash.com/photo-1461896836934-voicesearch?w=400")
        );

        categories.forEach(categoryService::save);
        System.out.println(">>> Seeded " + categories.size() + " categories.");
    }

    private Category createCategory(String name, String thumbnail) {
        Category c = new Category();
        c.setName(name);
        c.setThumbnail(thumbnail);
        return c;
    }
}
