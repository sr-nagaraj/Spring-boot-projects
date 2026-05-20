package in.nagu.service;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.assertThatThrownBy;

import java.util.List;

import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.transaction.annotation.Transactional;

import in.nagu.dto.MovieRequest;
import in.nagu.dto.MovieResponse;
import in.nagu.exception.CustomException;

@SpringBootTest
@Transactional
class MovieServiceIntegrationTest {

    @Autowired
    private MovieService movieService;

    @Test
    void shouldReturnSeededMovies() {
        List<MovieResponse> movies = movieService.getAllMovies();

        assertThat(movies).hasSize(2);
        assertThat(movies.get(0).getName()).isEqualTo("Interstellar");
        assertThat(movies.get(1).getName()).isEqualTo("96");
    }

    @Test
    void shouldCreateMovie() {
        MovieRequest request = buildRequest("The Dark Knight", "English", "Action", 152);

        MovieResponse response = movieService.addMovie(request);

        assertThat(response.getId()).isNotNull();
        assertThat(response.getName()).isEqualTo("The Dark Knight");
        assertThat(movieService.getAllMovies()).hasSize(3);
    }

    @Test
    void shouldUpdateMovie() {
        MovieRequest request = buildRequest("Interstellar Extended", "English", "Sci-Fi", 171);

        MovieResponse response = movieService.updateMovie(1L, request);

        assertThat(response.getId()).isEqualTo(1L);
        assertThat(response.getName()).isEqualTo("Interstellar Extended");
        assertThat(response.getDuration()).isEqualTo(171);
    }

    @Test
    void shouldDeleteMovie() {
        movieService.deleteMovie(2L);

        assertThat(movieService.getAllMovies()).hasSize(1);
        assertThatThrownBy(() -> movieService.getMovieById(2L))
                .isInstanceOf(CustomException.class)
                .hasMessage("Movie not found with id: 2");
    }

    @Test
    void shouldThrowWhenMovieDoesNotExist() {
        assertThatThrownBy(() -> movieService.getMovieById(999L))
                .isInstanceOf(CustomException.class)
                .hasMessage("Movie not found with id: 999");
    }

    private MovieRequest buildRequest(String name, String language, String genre, int duration) {
        MovieRequest request = new MovieRequest();
        request.setName(name);
        request.setLanguage(language);
        request.setGenre(genre);
        request.setDuration(duration);
        return request;
    }
}
