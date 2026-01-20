package com.codegnan.dao;

import java.sql.*;
import java.util.*;
import com.codegnan.factories.ConnectionFactory;
import com.codegnan.model.Movie;

public class MovieDaoImpl implements MovieDao {

    public List<Movie> findAll() {
        List<Movie> list = new ArrayList<>();
        try (Connection con = ConnectionFactory.getConnection();
             PreparedStatement ps = con.prepareStatement("SELECT * FROM movies");
             ResultSet rs = ps.executeQuery()) {

            while (rs.next()) {
                list.add(new Movie(
                    rs.getInt("id"),
                    rs.getString("title"),
                    rs.getString("genre"),
                    rs.getInt("year")
                ));
            }
        } catch (Exception e) { e.printStackTrace(); }
        return list;
    }

    public Movie findById(int id) {
        Movie m = null;
        try (Connection con = ConnectionFactory.getConnection();
             PreparedStatement ps =
               con.prepareStatement("SELECT * FROM movies WHERE id=?")) {

            ps.setInt(1, id);
            ResultSet rs = ps.executeQuery();
            if (rs.next()) {
                m = new Movie(
                    rs.getInt("id"),
                    rs.getString("title"),
                    rs.getString("genre"),
                    rs.getInt("year")
                );
            }
        } catch (Exception e) { e.printStackTrace(); }
        return m;
    }

    public void save(Movie m) {
        try (Connection con = ConnectionFactory.getConnection();
             PreparedStatement ps =
               con.prepareStatement("INSERT INTO movies(title,genre,year) VALUES(?,?,?)")) {

            ps.setString(1, m.getTitle());
            ps.setString(2, m.getGenre());
            ps.setInt(3, m.getYear());
            ps.executeUpdate();
        } catch (Exception e) { e.printStackTrace(); }
    }

    public void update(Movie m) {
        try (Connection con = ConnectionFactory.getConnection();
             PreparedStatement ps =
               con.prepareStatement("UPDATE movies SET title=?,genre=?,year=? WHERE id=?")) {

            ps.setString(1, m.getTitle());
            ps.setString(2, m.getGenre());
            ps.setInt(3, m.getYear());
            ps.setInt(4, m.getId());
            ps.executeUpdate();
        } catch (Exception e) { e.printStackTrace(); }
    }

    public void delete(int id) {
        try (Connection con = ConnectionFactory.getConnection();
             PreparedStatement ps =
               con.prepareStatement("DELETE FROM movies WHERE id=?")) {

            ps.setInt(1, id);
            ps.executeUpdate();
        } catch (Exception e) { e.printStackTrace(); }
    }
}
