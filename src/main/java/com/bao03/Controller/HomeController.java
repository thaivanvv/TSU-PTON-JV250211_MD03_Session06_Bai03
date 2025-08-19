package com.bao03.Controller;

import com.bao03.Model.Entity.Movie;
import com.bao03.Service.MovieService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;

import java.util.List;

@Controller
public class HomeController {
    @Autowired
    private MovieService movieService;

    @GetMapping("/home")
    public String home(Model model) {
        List<Movie> movies = movieService.getMovies();
        model.addAttribute("movies", movies);
        return "home";
    }

    @GetMapping("/detailMovie/{id}")
    public String detailsMovie(Model model, @PathVariable("id") int id) {
        Movie movie = movieService.findMovieById(id);
        model.addAttribute("movie", movie);
        return "detailsMovie";
    }
}
