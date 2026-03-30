package org.skypro.skyshop.service;
import org.skypro.skyshop.model.model.search.Searchable;
import org.skypro.skyshop.model.product.*;
import org.skypro.skyshop.model.article.Article;
import java.util.*;

import org.skypro.skyshop.model.product.DiscountedProduct;
import org.skypro.skyshop.model.product.FixPriceProduct;
import org.skypro.skyshop.model.product.Product;
import org.skypro.skyshop.model.product.SimpleProduct;
import org.springframework.stereotype.Service;
import java.util.UUID;
import java.util.Map;
import java.util.HashMap;
import java.util.Collection;

@Service  // ← Spring управляет!
public class StorageService {

    private final Map<UUID, Product> products;
    private final Map<UUID, Article> articles;

    public StorageService() {
        this.products = new HashMap<>();
        this.articles = new HashMap<>();
        initData();  // ← заполняем тестовыми!
    }

    private void initData() {
        // Тестовые данные из твоего main!

        // Продукты
        UUID хлебId = UUID.randomUUID();
        products.put(хлебId, new SimpleProduct(хлебId, "Хлеб", 50));

        UUID молокоId = UUID.randomUUID();
        products.put(молокоId, new DiscountedProduct(молокоId, "Молоко", 100, 20));

        UUID абонId = UUID.randomUUID();
        products.put(абонId, new FixPriceProduct(абонId, "Абонемент"));

        // Статьи
        UUID молокоСтатьяId = UUID.randomUUID();
        articles.put(молокоСтатьяId, new Article(молокоСтатьяId, "О молоке", "Молоко полезно"));

        UUID хлебСтатьяId = UUID.randomUUID();
        articles.put(хлебСтатьяId, new Article(хлебСтатьяId, "Хлебушек", "Свежий хлеб"));
    }

    // Геттеры коллекций
    public Collection<Product> getAllProducts() {
        return products.values();
    }

    public Collection<Article> getAllArticles() {
        return articles.values();
    }
    public Collection<Searchable> getAllSearchable() {
        List<Searchable> all = new ArrayList<>();
        all.addAll((Collection<? extends Searchable>) getAllProducts());
        all.addAll((Collection<? extends Searchable>) getAllArticles());
        return all;
    }
    public Optional<Product> getProductById(UUID id) {
        return Optional.ofNullable(products.get(id));
    }
}
