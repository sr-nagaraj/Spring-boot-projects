package in.nagu.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import in.nagu.entity.Theatre;

public interface TheatreRepository extends JpaRepository<Theatre, Long> {
}