package com.codegnan.service;

import java.util.List;
import com.codegnan.dao.*;
import com.codegnan.model.Movie;

public class MovieServiceImpl implements MovieService {

    private MovieDao dao = new MovieDaoImpl();

    public List<Movie> getAllMovies() { return dao.findAll(); }
    public Movie getMovie(int id) { return dao.findById(id); }
    public void addMovie(Movie m) { dao.save(m); }
    public void updateMovie(Movie m) { dao.update(m); }
    public void deleteMovie(int id) { dao.delete(id); }
}
