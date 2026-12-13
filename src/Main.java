import model.MovieCollection;
import service.MovieReader;

import java.io.IOException;

import model.Movie;
import service.MovieService;

public class Main {
    public static void main(String[] args) {
        MovieReader reader = new MovieReader();
        MovieService service = new MovieService();

        try {
            MovieCollection collection = reader.readMovies("data/movies.json");

            service.showAllMovies(collection.getMovies());

        } catch (IOException e) {
            System.out.println("Ошибка чтения файла: " + e.getMessage());
        }
    }
}