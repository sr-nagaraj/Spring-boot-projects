package in.nagu.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import in.nagu.entity.Movie;

public interface MovieRepository extends JpaRepository<Movie, Long> {
}
