package in.nagu.service;

import java.util.List;

import org.springframework.data.domain.Sort;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;

import in.nagu.dto.MovieRequest;
import in.nagu.dto.MovieResponse;
import in.nagu.entity.Movie;
import in.nagu.exception.CustomException;
import in.nagu.repository.MovieRepository;
import in.nagu.util.Constants;

@Service
public class MovieService {

    private final MovieRepository repository;

    public MovieService(MovieRepository repository) {
        this.repository = repository;
    }

    public MovieResponse addMovie(MovieRequest request) {
        return MovieResponse.fromEntity(repository.save(mapToEntity(new Movie(), request)));
    }

    public List<MovieResponse> getAllMovies() {
        return repository.findAll(Sort.by(Sort.Direction.ASC, "id"))
                .stream()
                .map(MovieResponse::fromEntity)
                .toList();
    }

    public MovieResponse getMovieById(Long id) {
        return MovieResponse.fromEntity(findMovieById(id));
    }

    public MovieResponse updateMovie(Long id, MovieRequest request) {
        Movie movie = findMovieById(id);
        return MovieResponse.fromEntity(repository.save(mapToEntity(movie, request)));
    }

    public void deleteMovie(Long id) {
        repository.delete(findMovieById(id));
    }

    private Movie findMovieById(Long id) {
        return repository.findById(id)
                .orElseThrow(() -> new CustomException(
                        String.format(Constants.MOVIE_NOT_FOUND_MESSAGE, id),
                        HttpStatus.NOT_FOUND
                ));
    }

    private Movie mapToEntity(Movie movie, MovieRequest request) {
        movie.setName(request.getName().trim());
        movie.setLanguage(request.getLanguage().trim());
        movie.setGenre(request.getGenre().trim());
        movie.setDuration(request.getDuration());
        return movie;
    }
}
