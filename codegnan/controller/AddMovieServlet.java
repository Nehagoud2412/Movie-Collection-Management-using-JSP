package com.codegnan.controller;

import java.io.IOException;

import com.codegnan.model.Movie;
import com.codegnan.service.MovieServiceImpl;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
@WebServlet("/add-movie")
public class AddMovieServlet extends HttpServlet {

    protected void doGet(HttpServletRequest req,HttpServletResponse res)
      throws ServletException,IOException {
        req.getRequestDispatcher("add-movie.jsp").forward(req,res);
    }

    protected void doPost(HttpServletRequest req,HttpServletResponse res)
      throws IOException {

        Movie m = new Movie();
        m.setTitle(req.getParameter("title"));
        m.setGenre(req.getParameter("genre"));
        m.setYear(Integer.parseInt(req.getParameter("year")));

        new MovieServiceImpl().addMovie(m);
        res.sendRedirect(req.getContextPath() + "/movies");
    }
}
