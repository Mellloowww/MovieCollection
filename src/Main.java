import model.Movie;
import model.MovieCollection;
import service.MovieReader;
import service.MovieService;

import java.io.IOException;
import java.util.List;

public class Main {
    public static void main(String[] args) {
        MovieReader reader = new MovieReader();
        MovieService service = new MovieService();

        try {
            MovieCollection collection = reader.readMovies("data/movies.json");

            List<Movie> foundMovies = service.findByPartialName(
                    collection.getMovies(), "HOBBIT"
            );

            service.showAllMovies(foundMovies);

        } catch (IOException e) {
            System.out.println("Ошибка чтения файла: " + e.getMessage());
        }
    }
}