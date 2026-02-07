package com.akhila.movieapi.service;

import com.akhila.movieapi.exception.MovieNotFoundException;
import com.akhila.movieapi.model.Movie;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.atomic.AtomicLong;

@Service
public class MovieService {

    private final List<Movie> movies = new ArrayList<>();
    private final AtomicLong idCounter = new AtomicLong(1);

    public Movie addMovie(Movie movie) {
        movie.setId(idCounter.getAndIncrement());
        movies.add(movie);
        return movie;
    }

    public Movie getMovieById(Long id) {
        return movies.stream()
                .filter(m -> m.getId().equals(id))
                .findFirst()
                .orElseThrow(() -> new MovieNotFoundException("Movie not found with id: " + id));
    }
}
