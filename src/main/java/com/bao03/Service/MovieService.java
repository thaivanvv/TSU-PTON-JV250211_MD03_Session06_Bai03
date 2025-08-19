package com.bao03.Service;

import com.bao03.Model.Dao.MovieDao;
import com.bao03.Model.Entity.Movie;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class MovieService {
    @Autowired
    private MovieDao movieDao;

    public List<Movie> getMovies() {
        return movieDao.getMovies();
    }

    public Movie findMovieById(int id) {
        return movieDao.findMovieById(id);
    }
}
