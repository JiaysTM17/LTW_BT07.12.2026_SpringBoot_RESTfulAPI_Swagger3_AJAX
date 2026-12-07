package vn.iotstar;

import java.util.Date;

import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.boot.context.properties.EnableConfigurationProperties;
import org.springframework.context.annotation.Bean;

import vn.iotstar.config.StorageProperties;
import vn.iotstar.entity.Category;
import vn.iotstar.entity.Product;
import vn.iotstar.service.ICategoryService;
import vn.iotstar.service.IProductService;
import vn.iotstar.service.IStorageService;

@SpringBootApplication
@EnableConfigurationProperties(StorageProperties.class)
public class RestfulSwaggerAjaxApplication {

    public static void main(String[] args) {
        SpringApplication.run(RestfulSwaggerAjaxApplication.class, args);
    }

    @Bean
    CommandLineRunner init(
            IStorageService storageService,
            ICategoryService categoryService,
            IProductService productService) {
        return args -> {
            storageService.init();

            if (categoryService.count() == 0) {
                Category c1 = categoryService.save(new Category(null, "Laptop & Ultrabook", null, null));
                Category c2 = categoryService.save(new Category(null, "Smartphone & Tablet", null, null));
                Category c3 = categoryService.save(new Category(null, "Phụ kiện & Audio", null, null));
                Category c4 = categoryService.save(new Category(null, "Thiết bị văn phòng", null, null));

                if (productService.count() == 0) {
                    Date now = new Date();
                    productService.save(new Product(null, "MacBook Air M3 13 inch", 15, 27990000, null,
                            "Chip Apple M3, 8GB RAM, 256GB SSD, màn hình Liquid Retina", 5.0, now, (short) 1, c1));
                    productService.save(new Product(null, "Dell XPS 13 9340", 8, 34500000, null,
                            "Intel Core Ultra 7, 16GB RAM, 512GB SSD, màn hình OLED 3K", 10.0, now, (short) 1, c1));
                    productService.save(new Product(null, "iPhone 16 Pro Max 256GB", 25, 32990000, null,
                            "Chip A18 Pro, Camera 48MP, Titan tự nhiên", 3.0, now, (short) 1, c2));
                    productService.save(new Product(null, "Samsung Galaxy S24 Ultra", 18, 28990000, null,
                            "Snapdragon 8 Gen 3, S-Pen tích hợp, Galaxy AI", 8.0, now, (short) 1, c2));
                    productService.save(new Product(null, "Sony WH-1000XM5", 30, 7490000, null,
                            "Tai nghe chống ồn chủ động hàng đầu, pin 30 giờ", 12.0, now, (short) 1, c3));
                    productService.save(new Product(null, "Logitech MX Master 3S", 40, 2390000, null,
                            "Chuột không dây ergonomic, cảm biến 8000 DPI", 0.0, now, (short) 1, c3));
                    productService.save(new Product(null, "Màn hình Dell UltraSharp U2723QE", 12, 13900000, null,
                            "27 inch 4K IPS Black, USB-C Hub 90W", 5.0, now, (short) 1, c4));
                }
            }
        };
    }
}
