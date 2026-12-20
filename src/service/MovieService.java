package service;

import model.Movie;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;
import java.util.Comparator;
import model.Actor;
import java.util.Map;
import java.util.HashMap;
import java.util.TreeMap;
import java.util.Set;
import java.util.HashSet;
import java.util.function.Predicate;

public class MovieService {

    public void showAllMovies(List<Movie> movies) {
        movies.forEach(movie -> {
            System.out.println(movie);
            System.out.println("--------------------");
        });
    }
    private List<Movie> filterMovies(List<Movie> movies,
                                     Predicate<Movie> condition) {
        List<Movie> result = new ArrayList<>();
        movies.forEach(movie -> {
            if (condition.test(movie)) {
                result.add(movie);
            }
        });
        return result;
    }

    public  List<Movie> findByExactName(List<Movie> movies, String name) {
        return filterMovies(movies,
                movie -> movie.getName().equalsIgnoreCase(name));
    }

    public List<Movie> findByPartialName(List<Movie> movies, String name) {
        String searchName = name.toLowerCase(Locale.ROOT);

        return filterMovies(movies,movie ->
                movie.getName().toLowerCase(Locale.ROOT).contains(searchName));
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

    public Map<String, List<Movie>> groupByActor(List<Movie> movies) {
        Map<String, List<Movie>> result = new HashMap<>();

        movies.forEach(movie -> {
            movie.getCast().forEach(actor -> {
                String name = actor.getFullName().toLowerCase(Locale.ROOT);

                result.computeIfAbsent(name, key -> new ArrayList<>())
                        .add(movie);
            });
        });

        return result;
    }

    public List<Movie> findByActor(List<Movie> movies, String actorName) {
        Map<String, List<Movie>> actors = groupByActor(movies);

        String name = actorName.toLowerCase(Locale.ROOT);
        return actors.getOrDefault(name, new ArrayList<>());
    }

    public Map<String, List<Movie>> groupByDirector(List<Movie> movies) {
        Map<String, List<Movie>> result = new HashMap<>();

        movies.forEach(movie -> {
            String name = movie.getDirector().getFullName()
                    .toLowerCase(Locale.ROOT);

            result.computeIfAbsent(name, key -> new ArrayList<>())
                    .add(movie);
        });

        return result;
    }

    public List<Movie> findByDirector(List<Movie> movies, String directorName) {
        Map<String, List<Movie>> directors = groupByDirector(movies);

        String name = directorName.toLowerCase(Locale.ROOT);

        return directors.getOrDefault(name, new ArrayList<>());
    }

    public Map<Integer, List<Movie>> groupByYear(List<Movie> movies) {
        Map<Integer, List<Movie>> result = new HashMap<>();

        movies.forEach(movie ->
                result.computeIfAbsent(movie.getYear(), year -> new ArrayList<>())
                        .add(movie)
        );

        return result;
    }

    public List<Movie> findByYear(List<Movie> movies, int year) {
        Map<Integer, List<Movie>> years = groupByYear(movies);

        return years.getOrDefault(year, new ArrayList<>());
    }
    public void showActorRoles(List<Movie> movies, String actorName) {
        List<Movie> foundMovies = findByActor(movies, actorName);

        foundMovies.forEach(movie -> {
            movie.getCast().forEach(actor -> {
                if (actor.getFullName().equalsIgnoreCase(actorName)) {
                    System.out.println(movie.getName() + " — " + actor.getRole());
                }
            });
        });
    }

    public Map<String, Set<String>> groupActorRoles(List<Movie> movies) {
        Map<String, Set<String>> result = new TreeMap<>(
                String.CASE_INSENSITIVE_ORDER
        );

        movies.forEach(movie -> {
            movie.getCast().forEach(actor -> {
                String name = actor.getFullName().trim();
                String role = actor.getRole().trim();

                result.computeIfAbsent(name, key -> new HashSet<>())
                        .add(role);
            });
        });

        return result;
    }

    public void showAllActorRoles(List<Movie> movies) {
        Map<String, Set<String>> actors = groupActorRoles(movies);

        actors.forEach((name, roles) ->
                System.out.println(name + " — " + roles)
        );
    }
}
