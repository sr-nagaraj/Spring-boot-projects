package in.nagu.util;

public final class Constants {

    public static final String MOVIE_API_BASE_PATH = "/api/v1/movies";
    public static final String MOVIE_NOT_FOUND_MESSAGE = "Movie not found with id: %d";
    public static final String VALIDATION_FAILED_MESSAGE = "Request validation failed";
    public static final String GENERIC_ERROR_MESSAGE = "An unexpected error occurred";

    private Constants() {
        throw new IllegalStateException("Utility class");
    }
}
