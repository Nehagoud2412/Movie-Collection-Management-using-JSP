package com.codegnan.controller;

import java.io.IOException;

import com.codegnan.model.Movie;
import com.codegnan.service.MovieServiceImpl;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
@WebServlet("/edit-movie")
public class EditMovieServlet extends HttpServlet {

    protected void doGet(HttpServletRequest req,HttpServletResponse res)
      throws ServletException,IOException {

        int id = Integer.parseInt(req.getParameter("id"));
        req.setAttribute("movie",
            new MovieServiceImpl().getMovie(id));
        req.getRequestDispatcher("edit-movie.jsp").forward(req,res);
    }

    protected void doPost(HttpServletRequest req,HttpServletResponse res)
      throws IOException {

        Movie m = new Movie(
            Integer.parseInt(req.getParameter("id")),
            req.getParameter("title"),
            req.getParameter("genre"),
            Integer.parseInt(req.getParameter("year"))
        );

        new MovieServiceImpl().updateMovie(m);
        res.sendRedirect(req.getContextPath() + "/movies");
    }
}
