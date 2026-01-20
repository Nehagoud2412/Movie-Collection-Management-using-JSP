package com.codegnan.controller;

import java.io.IOException;

import com.codegnan.service.MovieServiceImpl;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
@WebServlet("/movies")
public class ViewMoviesServlet extends HttpServlet {
    protected void doGet(HttpServletRequest req,HttpServletResponse res)
      throws ServletException,IOException {

        req.setAttribute("movies",
            new MovieServiceImpl().getAllMovies());
        req.getRequestDispatcher("movies.jsp").forward(req,res);
    }
}
