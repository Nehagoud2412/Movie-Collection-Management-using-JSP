package com.codegnan.dao;

import java.util.List;
import com.codegnan.model.Movie;

public interface MovieDao {
    List<Movie> findAll();
    Movie findById(int id);
    void save(Movie m);
    void update(Movie m);
    void delete(int id);
}
