package service;

import com.fasterxml.jackson.databind.ObjectMapper;

import model.MovieCollection;
import java.io.File;
import java.io.IOException;

public class MovieReader {
    private final ObjectMapper mapper = new ObjectMapper();

    public MovieCollection readMovies(String filePath) throws IOException {
        return mapper.readValue(new File(filePath), MovieCollection.class);
    }
}