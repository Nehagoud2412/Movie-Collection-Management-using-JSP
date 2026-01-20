package com.codegnan.controller;

import java.io.IOException;

import com.codegnan.service.MovieServiceImpl;

import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
@WebServlet("/delete-movie")
public class DeleteMovieServlet extends HttpServlet {

    protected void doPost(HttpServletRequest req,HttpServletResponse res)
      throws IOException {

        int id = Integer.parseInt(req.getParameter("id"));
        new MovieServiceImpl().deleteMovie(id);
        res.sendRedirect(req.getContextPath() + "/movies");
    }
}
