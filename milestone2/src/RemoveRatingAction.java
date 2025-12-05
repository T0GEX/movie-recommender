import java.util.Scanner;
import java.util.ArrayList;
import java.io.BufferedReader;
import java.io.FileReader;
import java.io.BufferedWriter;
import java.io.FileWriter;
import java.io.IOException;

public class RemoveRatingAction extends AbstractMenuAction implements MenuAction {
    public RemoveRatingAction() {
        this.operationDescription = "Prompts the user to enter the name of the movie for the rating they want to remove.\nThe rating of the movie (and other associated information) will be removed from the user ratings file.";
    }
    
    @Override
    public String execute() {
        Scanner scanner = new Scanner(System.in);
        ArrayList<Movie> movies = DataStoreFile.getMovies();
        ArrayList<Rating> userRatings = DataStoreFile.getUserRatings();
        boolean foundMovie = false;
        boolean foundRating = false;
        Movie chosenMovie = new Movie();
        String movieNameInput;
        String file = "milestone2/data/my_ratings.txt";

        //find the movie whose rating the user wants to remove
        System.out.println("Please enter the name of the movie whose rating you would like to remove (spacing and upper/lower case do not matter):");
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


        //determine if user has rated this movie
        for (Rating r : userRatings) {
            if (r.getMovieID() == chosenMovie.getMovieID()) {
                foundRating = true;
                break;
            }
        }
        
        //movie exists, but user has not rated it -> stop operation
        if (!foundRating) {
            scanner.close();
            return "Failure: Could not find rating in provided user ratings file.";
        }

        scanner.close();

        
        //find index of chosen movie in userRatings and remove it from the ArrayList
        for (int i = 0; i < userRatings.size(); i++) {
            int movieID = userRatings.get(i).getMovieID();
            
            if (movieID == chosenMovie.getMovieID()) {
                userRatings.remove(i);
                break;
            }
        }
        

        //write to my_ratings.txt file 
        try (BufferedWriter bw = new BufferedWriter(new FileWriter(file))) {
            bw.write("movie_id,rating,timestamp"); //preserving the format line in the file
            
            for (Rating r : userRatings) {
                int movieID = r.getMovieID();
                int rating = r.getRating();
                String timestamp = r.getTimestamp();
                
                bw.write(movieID + "," + rating + "," + timestamp);
            }

            bw.write(""); 

            bw.close();
        }
        catch (IOException e) {
            System.out.println("Error: Could not write to provided user ratings file: " + e.getMessage());
            return "Failure: I/O error.";
        }
        
        return "Success.";
    }

    @Override
    public void displayDescription() {
        System.out.println(this.operationDescription);
    }
}
