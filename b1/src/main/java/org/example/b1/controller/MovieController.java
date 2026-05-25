package org.example.b1.controller;

import org.example.b1.entity.Movie;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

@RestController
@RequestMapping("/api/v1/movies")
public class MovieController {
    List<Movie> movies = new ArrayList<>(Arrays.asList(new Movie("M001", "Inception", "Sci-Fi", 8.8),new Movie("M002", "Parasite", "Drama", 8.6)));
    @GetMapping
    public ResponseEntity<List<Movie>> getMovies() {
        return ResponseEntity.ok(movies);
    }
}