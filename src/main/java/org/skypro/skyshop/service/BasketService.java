package org.skypro.skyshop.service;

import org.skypro.skyshop.exception.NoSuchProductException;
import org.skypro.skyshop.model.basket.ProductBasket;
import org.skypro.skyshop.model.dto.BasketItem;
import org.skypro.skyshop.model.dto.UserBasket;
import org.skypro.skyshop.model.product.Product;
import org.springframework.stereotype.Service;
import java.util.*;
import java.util.stream.Collectors;

@Service
public class BasketService {

    private final ProductBasket basket;
    private final StorageService storage;

    public BasketService(ProductBasket basket, StorageService storage) {
        this.basket = basket;
        this.storage = storage;
    }

    public void addProductToBasket(UUID id) {
        Product product = storage.getProductById(id)
                .orElseThrow(() -> new NoSuchProductException("Товар не найден"));

        basket.addProduct(id);
    }

    public UserBasket getUserBasket() {
        Map<UUID, Integer> basketItems = basket.getProducts();

        List<BasketItem> items = basketItems.entrySet().stream()
                .map(entry -> {
                    UUID id = entry.getKey();
                    int quantity = entry.getValue();
                    Product product = storage.getProductById(id)
                            .orElseThrow(() -> new NoSuchProductException("Товар не найден"));
                    return new BasketItem(product, quantity);
                })
                .collect(Collectors.toList());

        int total = items.stream()
                .mapToInt(item -> item.product().getPrice() * item.quantity())
                .sum();

        return new UserBasket(items, total);
    }
}
