package com.example.lab14;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import java.util.List;
import static org.junit.jupiter.api.Assertions.*;

class MovieServiceTest {

    private MovieService service;

    @BeforeEach
    void setUp() {
        service = new MovieService();
    }

    @Test
    void acceptsValidAndBoundaryRatings() {
        int initialSize = service.getMovies().size();
        service.addMovie("Фильм Минимум", "Драма", "2020", "0.0");
        service.addMovie("Фильм Максимум", "Боевик", "2021", "10.0");
        assertEquals(initialSize + 2, service.getMovies().size());
    }

    @Test
    void rejectsEmptyTitle() {
        assertThrows(IllegalArgumentException.class,
                () -> service.addMovie("   ", "Драма", "2020", "8.5"));
    }

    @Test
    void rejectsOutOfRangeRating() {
        assertThrows(IllegalArgumentException.class,
                () -> service.addMovie("Тест", "Комедия", "2020", "-0.1"));
        assertThrows(IllegalArgumentException.class,
                () -> service.addMovie("Тест", "Комедия", "2020", "10.1"));
    }

    @Test
    void rejectsNonNumericRating() {
        assertThrows(IllegalArgumentException.class,
                () -> service.addMovie("Тест", "Комедия", "2020", "abc"));
    }

    @Test
    void searchIsCaseInsensitiveAndFiltersByGenre() {
        List<Movie> result = service.searchAndFilter("матрица", "Фантастика");
        assertEquals(1, result.size());
        assertEquals("Матрица", result.get(0).getTitle());

        List<Movie> wrongGenre = service.searchAndFilter("матрица", "Комедия");
        assertTrue(wrongGenre.isEmpty());
    }
}
