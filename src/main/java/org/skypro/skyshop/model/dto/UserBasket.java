package org.skypro.skyshop.model.dto;

import java.util.List;

public record UserBasket(List<BasketItem> items, int total) { }
