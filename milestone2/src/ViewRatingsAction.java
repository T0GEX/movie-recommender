import java.util.Map;
import java.util.HashMap;
import java.util.ArrayList;

public class ViewRatingsAction extends AbstractMenuAction implements MenuAction {
    public ViewRatingsAction() {
        this.operationDescription = "Lists the user's rating history provided by the user ratings file.";
    }
    
    @Override
    public String execute() {
        ArrayList<Rating> userRatings = DataStoreFile.getUserRatings();
        ArrayList<Movie> movies = DataStoreFile.getMovies();
        Map<Integer, String[]> movieInfo = new HashMap<>(); 
        
        System.out.println("Displaying user ratings:\n");

        //HashMap for movie info (key: movie ID, value: [movie name, movie genres]). Makes it more efficient to use the movieID from a Rating object to find the movie info
        for (Movie m : movies) {
            ArrayList<String> genres = m.getGenres();
            String genreString = "";

            //making a string containing all the genres of a movie in a readable format
            for (int i = 0; i < genres.size(); i++) {
                if (i == 0) {
                    genreString += genres.get(i);
                }
                else {
                    genreString += ", " + genres.get(i);
                }
            }

            String[] info = {m.getMovieTitle(), genreString};

            movieInfo.put(m.getMovieID(), info);
        }

        //print user ratings with other information (movie name and genres)
        if (userRatings.isEmpty()) {
            System.out.println("User currently has no ratings.\n");
        }
        else {
            for (Rating r : userRatings) {
                int movieID = r.getMovieID();

                System.out.println("Movie Title: " + movieInfo.get(movieID)[0]);
                System.out.println("Genres: " + movieInfo.get(movieID)[1]);
                System.out.println("Your rating on " + r.getTimestamp() + ": " + r.getRating() + "\n");
            }
        }

        return "Success.";
    }

    @Override
    public void displayDescription() {
        System.out.println(this.operationDescription);
    }
}
