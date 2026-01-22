package com.miniflix.movie.controller;

import com.miniflix.movie.model.Movie;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@RestController
@RequestMapping("/api/movies")
public class MovieController {

    @GetMapping
    public List<Movie> getMovies() {
        return List.of(
                new Movie(1L, "Inception", "Sci-Fi", "https://via.placeholder.com/200x250"),
                new Movie(2L, "Interstellar", "Sci-Fi", "https://via.placeholder.com/200x250"),
                new Movie(3L, "Dark Knight", "Action", "https://via.placeholder.com/200x250")
        );
    }
}
