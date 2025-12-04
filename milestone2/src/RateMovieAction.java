import java.util.Scanner;
import java.util.ArrayList;
import java.util.Calendar;

public class RateMovieAction extends AbstractMenuAction implements MenuAction {
    public RateMovieAction() {
        this.operationDescription = "Prompts the user to enter a movie name and provide a rating. Saves the rating in the user ratings file.";
    }
    
    @Override
    public String execute() {
        Scanner scanner = new Scanner(System.in);
        ArrayList<Movie> movies = DataStoreFile.getMovies();
        ArrayList<Rating> userRatings = DataStoreFile.getUserRatings();
        boolean foundMovie = false;
        Movie chosenMovie = new Movie();
        String movieNameInput;
        int ratingInput;
        String file = "milestone2/data/my_ratings.txt";

        //find the movie that the user wants to rate
        System.out.println("Please enter the name of the movie you would like to rate (spacing and upper/lower case do not matter):");
        movieNameInput = scanner.nextLine().replaceAll(" ", "").toLowerCase(); //remove spaces and uppercase

        for (Movie m : movies) {
            String mName = m.getMovieTitle().replaceAll(" ", "").toLowerCase(); 

            if (mName.equals(movieNameInput)) {
                foundMovie = true;
                chosenMovie = m;
                break;
            }
        }

        //movie not in movies.txt file -> stop operation
        if (!foundMovie) {
            scanner.close();
            return "Failure: Could not find movie in provided movies file.";
        }     

        //if user has already rated this movie
        for (Rating r : userRatings) {
            if (r.getMovieID() == chosenMovie.getMovieID()) {
                scanner.close();
                return "Failure: Movie has already been rated by user.";
            }
        }
        
        //get user's rating 
        System.out.println("Please enter your rating (1-5 inclusive):");
        try {
            ratingInput = scanner.nextInt();
        }
        catch (Exception e) {
            scanner.close();
            System.out.println("Invalid input: Input must be an integer." + e.getMessage());
            return "Failure: Invalid input.";
        }

        if (ratingInput < 1 || ratingInput > 5) {
            scanner.close();
            System.out.println("Invalid input: Input must be between 1 and 5 (inclusive).");
            return "Failure: Invalid input.";
        }

        //get date/timestamp
        Calendar calendar = Calendar.getInstance();
        String year = String.valueOf(calendar.get(Calendar.YEAR));
        String month = String.valueOf(calendar.get(Calendar.MONTH + 1));
        String day = String.valueOf(calendar.get(Calendar.DATE));

        if (Integer.parseInt(month) < 10) {
            month = "0" + month;
        }
        if (Integer.parseInt(day) < 10) {
            day = "0" + day;
        }
        
        String timestamp = year + "-" + month + "-" + day;
        
        //save rating
        Rating newRating = new Rating(chosenMovie.getMovieID(), ratingInput, timestamp);
        DataStoreFile.saveRatings(file, newRating);

        scanner.close();
        return "Success.";
    }

    @Override
    public void displayDescription() {
       System.out.println(this.operationDescription);
    }
}
