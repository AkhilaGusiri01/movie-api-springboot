package com.akhila.movieapi.controller;

import com.akhila.movieapi.model.Movie;
import com.akhila.movieapi.service.MovieService;
import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/movies")
public class MovieController {

    private final MovieService movieService;

    public MovieController(MovieService movieService) {
        this.movieService = movieService;
    }

    // 1) Add a new movie
    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    public Movie addMovie(@Valid @RequestBody Movie movie) {
        return movieService.addMovie(movie);
    }

    // 2) Get movie by id
    @GetMapping("/test")
    public String test() {
        return "Movie API is working!";
    }
   
}
