package org.skypro.skyshop.controller;
import org.skypro.skyshop.controller.ShopController;
import org.skypro.skyshop.model.model.search.SearchResult;
import org.skypro.skyshop.service.SearchService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;
import org.skypro.skyshop.service.StorageService;
import org.skypro.skyshop.model.product.*;
import org.skypro.skyshop.model.article.Article;
import java.util.Collection;

@RestController  // ← JSON API!
public class ShopController {

    private final StorageService storage;

    @Autowired  // ← Spring внедрит StorageService!
    public ShopController(StorageService storage) {
        this.storage = storage;
    }

    @GetMapping("/products")  // ← localhost:8080/products
    public Collection<Product> getAllProducts() {
        return storage.getAllProducts();
    }

    @GetMapping("/articles")  // ← localhost:8080/articles
    public Collection<Article> getAllArticles() {
        return storage.getAllArticles();
    }
    @Autowired
    private SearchService searchService;

    @GetMapping("/search")
    public Collection<SearchResult> search(@RequestParam String pattern) {
        return searchService.search(pattern);
    }
}
