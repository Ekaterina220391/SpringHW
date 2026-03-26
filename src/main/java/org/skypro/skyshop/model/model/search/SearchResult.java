package org.skypro.skyshop.model.model.search;

import java.util.UUID;

public class SearchResult {
    private final UUID id;
    private final String name;
    private final String contentType;

    private SearchResult(UUID id, String name, String contentType) {
        this.id = id;
        this.name = name;
        this.contentType = contentType;
    }

    // Статический фабричный метод!
    public static SearchResult fromSearchable(Searchable searchable) {
        String contentType = searchable instanceof org.skypro.skyshop.model.product.Product ? "product" : "article";
        return new SearchResult(searchable.getId(),
                searchable.getStringRepresentation(),
                contentType);
    }

    // Геттеры (для JSON)
    public UUID getId() { return id; }
    public String getName() { return name; }
    public String getContentType() { return contentType; }
}
