package org.skypro.skyshop.model.product;
import com.fasterxml.jackson.annotation.JsonIgnore;
import org.skypro.skyshop.model.model.search.Searchable;

import java.util.Objects;
import java.util.UUID;

public abstract class Product implements Searchable {
    protected final String name;
    private final UUID id;

    protected Product(UUID id,String name) {
        if (name == null || name.isBlank()) {
            throw new IllegalArgumentException("Название продукта не может быть пустым");
        }
        this.id = id;
        this.name = name;
    }

    public String getName() {
        return name;
    }

    public abstract int getPrice();
    public abstract boolean isSpecial();

    @Override
    public String getSearchTerm() {
        return getName();
    }

    @Override
    public String getType() {
        return "PRODUCT";
    }
    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (o == null || getClass() != o.getClass()) return false;
        Product product = (Product) o;
        return Objects.equals(name, product.name);
    }

    @Override
    public int hashCode() {
        return Objects.hash(name);
    }

    @Override
    public UUID getId() {
        return id;
    }
    @JsonIgnore  // ← Не показывать в JSON!
    private String searchTerm;

    @JsonIgnore
    private String contentType = "product";
}
