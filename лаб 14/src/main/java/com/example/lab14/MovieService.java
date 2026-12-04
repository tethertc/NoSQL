package com.example.lab14;

import java.util.ArrayList;
import java.util.List;

public class MovieService {
    private final List<Movie> movies = new ArrayList<>();

    public MovieService() {
        // Фантастика
        movies.add(new Movie("Матрица", "Фантастика", 1999, 8.7));
        movies.add(new Movie("Начало", "Фантастика", 2010, 8.8));
        movies.add(new Movie("Интерстеллар", "Фантастика", 2014, 8.6));
        movies.add(new Movie("Дюна: Часть вторая", "Фантастика", 2024, 8.5));
        movies.add(new Movie("Бегущий по лезвию 2049", "Фантастика", 2017, 8.0));

        // Драма
        movies.add(new Movie("Зелёная миля", "Драма", 1999, 9.1));
        movies.add(new Movie("Побег из Шоушенка", "Драма", 1994, 9.3));
        movies.add(new Movie("Форрест Гамп", "Драма", 1994, 8.9));
        movies.add(new Movie("Оппенгеймер", "Драма", 2023, 8.4));
        movies.add(new Movie("Список Шиндлера", "Драма", 1993, 9.0));

        // Боевик
        movies.add(new Movie("Тёмный рыцарь", "Боевик", 2008, 9.0));
        movies.add(new Movie("Джон Уик", "Боевик", 2014, 7.4));
        movies.add(new Movie("Гладиатор", "Боевик", 2000, 8.5));
        movies.add(new Movie("Безумный Макс: Дорога ярости", "Боевик", 2015, 8.1));

        // Комедия
        movies.add(new Movie("1+1", "Комедия", 2011, 8.8));
        movies.add(new Movie("Мальчишник в Вегасе", "Комедия", 2009, 7.7));
        movies.add(new Movie("Джентльмены", "Комедия", 2019, 8.6));
        movies.add(new Movie("Один дома", "Комедия", 1990, 8.3));

        // Триллер
        movies.add(new Movie("Остров проклятых", "Триллер", 2010, 8.5));
        movies.add(new Movie("Семь", "Триллер", 1995, 8.6));
        movies.add(new Movie("Паразиты", "Триллер", 2019, 8.5));

        // Приключения и Мультфильмы
        movies.add(new Movie("Властелин колец: Братство Кольца", "Приключения", 2001, 8.8));
        movies.add(new Movie("Пираты Карибского моря", "Приключения", 2003, 8.4));
        movies.add(new Movie("Унесённые призраками", "Мультфильм", 2001, 8.6));
        movies.add(new Movie("ВАЛЛ-И", "Мультфильм", 2008, 8.4));
    }


    public List<Movie> getMovies() {
        return movies;
    }

    public Movie addMovie(String title, String genre, String yearStr, String ratingStr) {
        if (title == null || title.trim().isEmpty()) {
            throw new IllegalArgumentException("Название фильма не может быть пустым!");
        }
        if (genre == null || genre.trim().isEmpty()) {
            throw new IllegalArgumentException("Выберите жанр фильма!");
        }

        int year;
        try {
            year = Integer.parseInt(yearStr.trim());
        } catch (NumberFormatException e) {
            throw new IllegalArgumentException("Год должен быть целым числом!");
        }
        if (year < 1895 || year > 2030) {
            throw new IllegalArgumentException("Год должен быть в диапазоне 1895–2030!");
        }

        double rating;
        try {
            rating = Double.parseDouble(ratingStr.trim().replace(",", "."));
        } catch (NumberFormatException e) {
            throw new IllegalArgumentException("Рейтинг должен быть числом (например, 8.5)!");
        }
        if (rating < 0.0 || rating > 10.0) {
            throw new IllegalArgumentException("Рейтинг должен быть от 0.0 до 10.0!");
        }

        Movie movie = new Movie(title.trim(), genre.trim(), year, rating);
        movies.add(movie);
        return movie;
    }

    public void deleteMovie(Movie movie) {
        if (movie == null) {
            throw new IllegalArgumentException("Выберите фильм для удаления!");
        }
        movies.remove(movie);
    }

    public List<Movie> searchAndFilter(String query, String genre) {
        String q = (query == null) ? "" : query.trim().toLowerCase();
        return movies.stream()
                .filter(m -> q.isEmpty() || m.getTitle().toLowerCase().contains(q))
                .filter(m -> genre == null || genre.equals("Все жанры") || m.getGenre().equalsIgnoreCase(genre))
                .toList();
    }
}
