package service;

import model.Movie;
import java.util.List;

public class MovieService {

    public void showAllMovies(List<Movie> movies) {
        for (Movie movie : movies) {
            System.out.println(movie);
            System.out.println("--------------------");
        }
    }
}
