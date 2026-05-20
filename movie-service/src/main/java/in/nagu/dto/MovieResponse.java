package in.nagu.dto;

import in.nagu.entity.Movie;

public class MovieResponse {

    private Long id;
    private String name;
    private String language;
    private String genre;
    private int duration;

    public MovieResponse(Long id, String name, String language, String genre, int duration) {
        this.id = id;
        this.name = name;
        this.language = language;
        this.genre = genre;
        this.duration = duration;
    }

    public static MovieResponse fromEntity(Movie movie) {
        return new MovieResponse(
                movie.getId(),
                movie.getName(),
                movie.getLanguage(),
                movie.getGenre(),
                movie.getDuration()
        );
    }

    public Long getId() { return id; }
    public String getName() { return name; }
    public String getLanguage() { return language; }
    public String getGenre() { return genre; }
    public int getDuration() { return duration; }
}
