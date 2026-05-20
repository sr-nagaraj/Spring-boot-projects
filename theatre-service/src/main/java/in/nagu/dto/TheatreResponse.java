package in.nagu.dto;

public class TheatreResponse {

    private Long id;
    private String name;
    private String location;
    private Long movieId;
    private String showTime;

    public TheatreResponse(Long id, String name, String location, Long movieId, String showTime) {
        this.id = id;
        this.name = name;
        this.location = location;
        this.movieId = movieId;
        this.showTime = showTime;
    }

    // Getters
    public Long getId() { return id; }
    public String getName() { return name; }
    public String getLocation() { return location; }
    public Long getMovieId() { return movieId; }
    public String getShowTime() { return showTime; }
}