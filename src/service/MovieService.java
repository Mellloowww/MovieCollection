package service;

import model.Movie;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;
import java.util.Comparator;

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

    public List<Movie> sortByYear(List<Movie> movies, boolean ascending) {
        List<Movie> result = new ArrayList<>(movies);

        Comparator<Movie> comparator = Comparator.comparingInt(Movie::getYear);

        if (!ascending) {
            comparator = comparator.reversed();
        }
        result.sort(comparator);

        return result;
    }

    public List<Movie> sortByName(List<Movie> movies, boolean ascending) {
        List<Movie> result = new ArrayList<>(movies);

        Comparator<Movie> comparator = Comparator.comparing(
                Movie::getName, String.CASE_INSENSITIVE_ORDER
        );
        if (!ascending) {
            comparator = comparator.reversed();
        }
        result.sort(comparator);
        return result;
    }
    public List<Movie> sortByDirector(List<Movie> movies, boolean ascending) {
        List<Movie> result = new ArrayList<>(movies);

        Comparator<Movie> comparator = Comparator.comparing(
                movie -> movie.getDirector().getFullName(),
                String.CASE_INSENSITIVE_ORDER
        );
        if (!ascending) {
            comparator = comparator.reversed();
        }
        result.sort(comparator);
        return result;
    }
}
