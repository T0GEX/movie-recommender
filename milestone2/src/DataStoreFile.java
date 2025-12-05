import java.io.BufferedReader;
import java.io.FileReader;
import java.io.IOException;
import java.util.ArrayList;
import java.io.FileWriter;

public class DataStoreFile {
    private String moviesFile = "movies.txt";
    private String ratingsFile = "my_ratings.txt";
    private static ArrayList<Movie> movies = new ArrayList<Movie>();
    private static ArrayList<Rating> userRatings = new ArrayList<Rating>();

    public static ArrayList<Movie> loadMovies(String file) {
        String separator = ",";

        try (BufferedReader reader = new BufferedReader(new FileReader(file));) {
            String line;

            while ((line = reader.readLine()) != null) {
                // split read line by the separator
                String[] sections = line.split(separator);

                if (sections.length != 7) {
                    continue; // an error with parsing occured
                }

                try {
                    // retrieve information
                    int movieID = Integer.parseInt(sections[0]);
                    String title = sections[1];
                    String director = sections[2];
                    int year = Integer.parseInt(sections[3]);

                    String[] genres = sections[4].split(";");
                    ArrayList<String> listOfGenres = new ArrayList<String>();
                    for (String genre : genres) {
                        listOfGenres.add(genre);
                    }

                    double avgRating = Double.parseDouble(sections[5]);
                    int numRatings = Integer.parseInt(sections[6]);

                    Movie movie = new Movie(movieID, title, director, year, listOfGenres, avgRating, numRatings);

                    movies.add(movie);
                } catch(NumberFormatException e) {
                    continue; // invalid line
                }
            }

        } catch (IOException e) {
            System.out.println("Error: Could not read provided movies file: " + e.getMessage());
        }

        return movies;
    };

    public static ArrayList<Rating> loadRatings(String file) {
        String separator = ",";

        try (BufferedReader reader = new BufferedReader(new FileReader(file));) {
            String line;

            while ((line = reader.readLine()) != null) {
                // split read line by the separator
                String[] sections = line.split(separator);

                if (sections.length != 3) {
                    continue; // an error with parsing occured
                }

                try {
                    // retrieve information
                    int movieID = Integer.parseInt(sections[0]);
                    int rating = Integer.parseInt(sections[1]);
                    String timestamp = sections[2];

                    Rating ratingObject = new Rating(movieID, rating, timestamp);

                    userRatings.add(ratingObject);
                } catch(NumberFormatException e) {
                    continue; // invalid line
                }
                
            }

        } catch (IOException e) {
            System.out.println("Error: Could not read provided user ratings file: " + e.getMessage());
        }

        return userRatings;
    };

    public static void saveRatings(String file, Rating rating) {
        String line = rating.getMovieID() + "," + rating.getRating() + "," + rating.getTimestamp();

        try {
            // append flag set to true
            FileWriter writer = new FileWriter(file, true);
            writer.write(line + System.lineSeparator());
            writer.close();
            System.out.println("Successfully rated movie!");
            userRatings.add(rating);
        } catch (IOException e) {
            System.err.println("Could not append rating to file: " + e.getMessage());
        }

    };

    public static ArrayList<Movie> getMovies() {
        return movies;
    };

    public static ArrayList<Rating> getUserRatings() {
        return userRatings;
    };

    public static void displayUserRatings() {
        for (int i = 0; i < userRatings.size(); i++) {
            System.out.println("Movie ID: " + userRatings.get(i).getMovieID() + " | User Rating: " + userRatings.get(i).getRating() + " | Timestamp: " + userRatings.get(i).getTimestamp());
        }
    };

    public static void displayListOfMovies() {
        for (int i = 0; i < movies.size(); i++) {
            Movie movie = movies.get(i);
            System.out.println("Movie ID: " + movie.getMovieID() + " | Movie Title: " + movie.getMovieTitle());
            System.out.print("Genres: ");
            for (String genre : movie.getGenres()) {
                System.out.print(genre + "; ");
            }
            System.out.println("Movie Rating: " + movie.getAvgRating() + " | Number of Ratings: " + movie.getNumRatings());
        }
    };
}
