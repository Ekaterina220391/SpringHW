package org.skypro.skyshop.model.product;

import java.util.UUID;

public class BestResultNotFound extends Exception {
    public BestResultNotFound(String search) {
        super("Для поискового запроса '" + search + "' не нашлось подходящей статьи");
    }
}
