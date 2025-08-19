package com.bao03.Model.Dao;

import com.bao03.Model.Entity.Movie;
import com.bao03.utils.ConnectionDB;
import org.springframework.stereotype.Repository;

import java.sql.CallableStatement;
import java.sql.Connection;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

@Repository
public class MovieDao {
    public List<Movie> getMovies() {
        List<Movie> movies = new ArrayList<Movie>();
        Connection conn = null;
        CallableStatement stmt = null;
        try{
            conn = ConnectionDB.getConnection();
            stmt = conn.prepareCall("{CALL showAllMovie()}");
            ResultSet rs = stmt.executeQuery();
            while(rs.next()){
                Movie movie = new Movie();
                movie.setId(rs.getInt("id"));
                movie.setTitle(rs.getString("title"));
                movie.setDirector(rs.getString("director"));
                movie.setGenre(rs.getString("genre"));
                movie.setDuration(rs.getInt("duration"));
                movie.setLanguage(rs.getString("language"));
                movies.add(movie);
            }
        } catch (SQLException e){
            e.printStackTrace();
        } finally {
            ConnectionDB.closeConnection(conn);
        }
        return movies;
    }

    public Movie findMovieById(int id) {
        Connection conn = null;
        CallableStatement stmt = null;
        Movie movie = null;
        try{
            conn = ConnectionDB.getConnection();
            stmt = conn.prepareCall("call findMovieById(?)");
            ResultSet rs = stmt.executeQuery();
            if(rs.next()){
                movie = new Movie();
                movie.setId(rs.getInt("id"));
                movie.setTitle(rs.getString("title"));
                movie.setDirector(rs.getString("director"));
                movie.setGenre(rs.getString("genre"));
                movie.setDescription(rs.getString("description"));
                movie.setDuration(rs.getInt("duration"));
                movie.setLanguage(rs.getString("language"));
            }
        } catch (SQLException e){
            e.printStackTrace();
        } finally {
            ConnectionDB.closeConnection(conn);
        }
        return movie;
    }
}
