package org.skypro.skyshop;
import org.skypro.skyshop.model.product.*;
import org.skypro.skyshop.service.StorageService;
import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.annotation.Bean;

@SpringBootApplication
public class SkyshopApplication {

    public static void main(String[] args) {
        SpringApplication.run(SkyshopApplication.class, args);
    }

    // @Bean ВНЕ main()!
    @Bean
    CommandLineRunner testStorage(StorageService storage) {
        return args -> {
            System.out.println("=== StorageService ===");
            System.out.println("Продуктов: " + storage.getAllProducts().size());
            System.out.println("Статьей: " + storage.getAllArticles().size());

            for (Product p : storage.getAllProducts()) {
                System.out.println(p.getName() + " ID: " + p.getId());
            }
        };
    }
}







