import java.util.Scanner;
import java.util.ArrayList;
import java.util.Calendar;
import java.io.BufferedReader;
import java.io.FileReader;
import java.io.BufferedWriter;
import java.io.FileWriter;
import java.io.IOException;

public class EditRatingAction extends AbstractMenuAction implements MenuAction {
    public EditRatingAction() {
        this.operationDescription = "Prompts the user to enter the name of the movie for the rating they want to edit, and asks for the new rating.\nThe rating of the movie will be changed in the user ratings file.";   
    }
    
    @Override
    public String execute() {
        Scanner scanner = new Scanner(System.in);
        ArrayList<Movie> movies = DataStoreFile.getMovies();
        ArrayList<Rating> userRatings = DataStoreFile.getUserRatings();
        ArrayList<String> lines = new ArrayList<String>();
        boolean foundMovie = false;
        boolean foundRating = false;
        Movie chosenMovie = new Movie();
        String movieNameInput;
        int ratingInput;
        String file = "milestone2/data/my_ratings.txt";

        //find the movie whose rating the user wants to edit
        System.out.println("Please enter the name of the movie whose rating you would like to edit (spacing and upper/lower case do not matter):");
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
        

        //get user's new/changed rating 
        System.out.println("Please enter your new rating (1-5 inclusive):");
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

        scanner.close();

        //read my_ratings.txt file
        try (BufferedReader br = new BufferedReader(new FileReader(file));) {
            String line;

            //read all lines
            while ((line = br.readLine()) != null) {
                lines.add(line);
            }

            //find line with user's chosen movie and edit it
            for (int i = 0; i < lines.size(); i++) {
                String[] fields = lines.get(i).split(",");

                if (!fields[0].matches("[0-9]+")) {
                    throw new Exception("Error: Corrupted data in provided user ratings file.");
                }
                else if (fields.length != 3) {
                    throw new Exception("Error: Missing data in provided user ratings file.");
                }

                int movieID = Integer.parseInt(fields[0]);
                if (movieID == chosenMovie.getMovieID()) {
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
                    
                    fields[1] = String.valueOf(ratingInput);
                    fields[2] = timestamp;
                    String newLine = fields[0] + "," + fields[1] + "," + fields[2];

                    lines.set(i, newLine);
                    break;
                }
            }

            br.close();
        }
        catch (IOException e) {
            System.out.println("Error: Could not read provided user ratings file: " + e.getMessage());
            return "Failure: I/O error.";
        }
        catch (Exception e) {
            System.out.println(e);
            return "Failure.";
        }
        

        //write to my_ratings.txt file 
        try (BufferedWriter bw = new BufferedWriter(new FileWriter(file))) {
            for (String l : lines) {
                bw.write(l);
            }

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
