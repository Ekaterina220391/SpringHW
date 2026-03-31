package org.skypro.skyshop.service;  // ← ТВОЙ ПАКЕТ!

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;
import org.skypro.skyshop.exception.NoSuchProductException;
import org.skypro.skyshop.model.basket.ProductBasket;
import org.skypro.skyshop.model.dto.BasketItem;
import org.skypro.skyshop.model.dto.UserBasket;
import org.skypro.skyshop.model.product.Product;

import java.util.*;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;

@ExtendWith(MockitoExtension.class)
class BasketServiceTest {

    @Mock
    private ProductBasket basket;

    @Mock
    private StorageService storage;

    @InjectMocks
    private BasketService basketService;

    @Test
    void addProductToBasket_nonExistent_throwsException() {
        UUID nonExistentId = UUID.randomUUID();
        when(storage.getProductById(nonExistentId)).thenReturn(Optional.empty());

        assertThrows(NoSuchProductException.class,
                () -> basketService.addProductToBasket(nonExistentId));
    }

    @Test
    void addProductToBasket_existent_callsAddProduct() {
        UUID productId = UUID.randomUUID();
        Product product = mock(Product.class);
        when(storage.getProductById(productId)).thenReturn(Optional.of(product));

        basketService.addProductToBasket(productId);

        verify(basket).addProduct(productId);
    }

    @Test
    void getUserBasket_empty_returnsEmpty() {
        when(basket.getProducts()).thenReturn(Collections.emptyMap());

        UserBasket result = basketService.getUserBasket();

        assertTrue(result.items().isEmpty());
        assertEquals(0, result.total());
    }

    @Test
    void getUserBasket_withProducts_returnsBasket() {
        UUID productId = UUID.randomUUID();
        Product product = mock(Product.class);
        when(product.getPrice()).thenReturn(100);
        when(storage.getProductById(productId)).thenReturn(Optional.of(product));
        when(basket.getProducts()).thenReturn(Map.of(productId, 2));

        UserBasket result = basketService.getUserBasket();

        assertEquals(1, result.items().size());
        assertEquals(200, result.total());  // 100 * 2
    }
}