package org.skypro.skyshop.service;
import org.skypro.skyshop.model.model.search.SearchResult;
import org.skypro.skyshop.model.model.search.Searchable;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import java.util.Collection;
import java.util.List;
import java.util.stream.Collectors;

@Service
public class SearchService {

    private final StorageService storage;

    @Autowired
    public SearchService(StorageService storage) {
        this.storage = storage;
    }

    // Все Searchable из Storage
    private Collection<Searchable> getAllSearchable() {
        return storage.getAllSearchable();  // ← новый метод!
    }

    // Поиск!
    public List<SearchResult> search(String pattern) {
        return getAllSearchable().stream()
                .filter(s -> s.getStringRepresentation().toLowerCase()
                        .contains(pattern.toLowerCase()))
                .map(SearchResult::fromSearchable)
                .collect(Collectors.toList());
    }
}
