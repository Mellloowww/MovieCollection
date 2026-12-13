package service;

import model.Movie;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public class MovieService {

    public void showAllMovies(List<Movie> movies) {
        for (Movie movie : movies) {
            System.out.println(movie);
            System.out.println("--------------------");
        }
    }
    public List<Movie> findByExactName(List<Movie> movies, String name) {
      List<Movie> result = new ArrayList<>();

      for (Movie movie : movies) {
          if (movie.getName().equalsIgnoreCase(name)) {
              result.add(movie);
          }
      }
      return result;
    }
    public List<Movie> findByPartialName(List<Movie> movies, String name) {
        List<Movie> result = new ArrayList<>();

        for (Movie movie : movies) {
            if (movie.getName().toLowerCase(Locale.ROOT)
                    .contains(name.toLowerCase(Locale.ROOT))) {
                result.add(movie);
            }
        }

        return result;
    }
}
