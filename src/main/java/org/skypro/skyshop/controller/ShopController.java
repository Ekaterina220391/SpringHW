package org.skypro.skyshop.controller;
import org.skypro.skyshop.model.article.Article;
import org.skypro.skyshop.model.dto.UserBasket;
import org.skypro.skyshop.model.model.search.SearchResult;
import org.skypro.skyshop.model.product.Product;
import org.skypro.skyshop.service.BasketService;
import org.skypro.skyshop.service.SearchService;
import org.skypro.skyshop.service.StorageService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import java.util.Collection;
import java.util.UUID;

import org.skypro.skyshop.service.StorageService;
import org.skypro.skyshop.model.product.*;
import org.skypro.skyshop.model.article.Article;
import java.util.Collection;
import org.skypro.skyshop.service.BasketService;
import org.skypro.skyshop.model.dto.UserBasket;
import java.util.UUID;

@RestController
public class ShopController {

    private final StorageService storage;
    private final BasketService basketService;
    private final SearchService searchService;


    @Autowired
    public ShopController(StorageService storage, BasketService basketService, SearchService searchService) {
        this.storage = storage;
        this.basketService = basketService;
        this.searchService = searchService;
    }

    @GetMapping("/products")
    public Collection<Product> getAllProducts() {
        return storage.getAllProducts();
    }

    @GetMapping("/articles")
    public Collection<Article> getAllArticles() {
        return storage.getAllArticles();
    }


    @GetMapping("/search")
    public Collection<SearchResult> search(@RequestParam String pattern) {
        return searchService.search(pattern);
    }
    @GetMapping("/basket/{id}")
    public String addProduct(@PathVariable("id") UUID id) {
        basketService.addProductToBasket(id);
        return "Продукт успешно добавлен";
    }

    @GetMapping("/basket")
    public UserBasket getUserBasket() {
        return basketService.getUserBasket();
    }
}
