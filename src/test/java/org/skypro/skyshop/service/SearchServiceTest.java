package org.skypro.skyshop.service;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;
import org.skypro.skyshop.model.model.search.SearchResult;
import org.skypro.skyshop.model.model.search.Searchable;

import java.util.Arrays;
import java.util.Collections;
import java.util.List;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;

@ExtendWith(MockitoExtension.class)
class SearchServiceTest {

    @Mock
    private StorageService storageService;

    @InjectMocks
    private SearchService searchService;

    @Test
    void search_emptyStorage_returnsEmpty() {
        // Arrange: пустой storage
        when(storageService.getAllSearchable()).thenReturn(Collections.emptyList());

        // Act
        List<SearchResult> result = searchService.search("test");

        // Assert
        assertTrue(result.isEmpty());
        verify(storageService).getAllSearchable();
    }

    @Test
    void search_noMatches_returnsEmpty() {
        // Arrange: есть объекты, но не подходят
        Searchable searchable = mock(Searchable.class);
        when(searchable.getStringRepresentation()).thenReturn("other");
        when(storageService.getAllSearchable()).thenReturn(List.of(searchable));

        // Act
        List<SearchResult> result = searchService.search("test");

        // Assert
        assertTrue(result.isEmpty());
    }

    @Test
    void search_found_returnsMatches() {
        // Arrange: есть подходящий объект
        Searchable searchable = mock(Searchable.class);
        when(searchable.getStringRepresentation()).thenReturn("test product");
        when(storageService.getAllSearchable()).thenReturn(List.of(searchable));

        // Act
        List<SearchResult> result = searchService.search("test");

        // Assert
        assertEquals(1, result.size());
        verify(storageService).getAllSearchable();
    }
}