import java.util.ArrayList;

public class DataStoreFile {
    private String moviesFile = "movies.txt";
    private String ratingsFile = "my_ratings.txt";
    private static ArrayList<Movie> movies;
    private static ArrayList<Rating> userRatings;

    public static ArrayList<Movie> loadMovies(String file) {
        return new ArrayList<Movie>();
    };

    public static ArrayList<Rating> loadRatings(String file) {
        return new ArrayList<Rating>();
    };

    public static void saveRatings(String file, Rating rating) {
        return;
    };

    public static ArrayList<Movie> getMovies() {
        return new ArrayList<Movie>();
    };

    public static ArrayList<Rating> getUserRatings() {
        return new ArrayList<Rating>();
    };

    public static void displayUserRatings() {
        return;
    };

    public static void displayListOfMovies() {
        return;
    };
}
