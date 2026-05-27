package com.bt1;



import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.ArrayList;
import java.util.List;

@RestController
@RequestMapping("/api/v1/movies")
public class MovieController {

    static class Movie {
        private String movieId;
        private String title;
        private String genre;
        private double rating;

        public Movie(String movieId, String title, String genre, double rating) {
            this.movieId = movieId;
            this.title = title;
            this.genre = genre;
            this.rating = rating;
        }

        // Getters & setters bắt buộc để Jackson serialize thành JSON
        public String getMovieId() { return movieId; }
        public void setMovieId(String movieId) { this.movieId = movieId; }

        public String getTitle() { return title; }
        public void setTitle(String title) { this.title = title; }

        public String getGenre() { return genre; }
        public void setGenre(String genre) { this.genre = genre; }

        public double getRating() { return rating; }
        public void setRating(double rating) { this.rating = rating; }
    }

    @GetMapping
    public List<Movie> getMovies() {
        List<Movie> movies = new ArrayList<>();
        movies.add(new Movie("M001", "Inception", "Sci-Fi", 8.8));
        movies.add(new Movie("M002", "Parasite", "Drama", 8.6));
        return movies;
    }
}
//Trong Java, khi gọi toString() trên một List<Movie>, nó sẽ in ra chuỗi mặc định của từng đối tượng Movie, ví dụ: [Movie@3a1b2c3d, Movie@4f2e1a0b].
//
//Đây là biểu diễn địa chỉ bộ nhớ của object, không phải JSON.
//
//Vì vậy client frontend không thể parse dữ liệu, dẫn đến lỗi hiển thị.
