package com.codegnan.service;

import java.util.List;
import com.codegnan.model.Movie;

public interface MovieService {
    List<Movie> getAllMovies();
    Movie getMovie(int id);
    void addMovie(Movie m);
    void updateMovie(Movie m);
    void deleteMovie(int id);
}
