import java.util.Map;
import java.util.HashMap;
import java.lang.Character;

public class MainMenu {
    private Map<Character, MenuAction> operations = new HashMap<>(); 

    public MainMenu() {
        RateMovieAction rateMovie = new RateMovieAction();
        RemoveRatingAction removeRating = new RemoveRatingAction();
        EditRatingAction editRating = new EditRatingAction();
        RecommendAction recommend = new RecommendAction();
        ViewRatingsAction viewRatings = new ViewRatingsAction();
        HelpAction help = new HelpAction();

        //HashMap
        operations.put('a', rateMovie);
        operations.put('b', removeRating);
        operations.put('c', editRating);
        operations.put('d', recommend);
        operations.put('e', viewRatings);
        operations.put('f', help);
    }

    public void executeOperation(String decision) { 
        try {
            if (decision.length() != 1) {
                throw new Exception("Invalid input: Input must be a single character.");
            }

            Character charInput = decision.charAt(0);

            if (!Character.isLetter(charInput)) {
                throw new Exception("Invalid input: Input must be a letter.");
            }
            else if (charInput > 'g') {
                throw new Exception("Invalid input: Input must be a letter from a to g (inclusive).");
            }

            if (charInput.equals('g')) {
                System.out.println("Exiting program.");
                System.exit(0);
            }
            
            String msg = operations.get(charInput).execute();
            System.out.println(msg);
        }
        catch (Exception e) {
            System.out.println(e);
        }
    }

    public void displayOperations() {
        System.out.println("\n");
        System.out.println("Enter a letter to perform the associated operation:");
        System.out.println("a. Rate a Movie");
        System.out.println("b. Remove a Rating");
        System.out.println("c. Edit a Rating");
        System.out.println("d. Get a Recommendation");
        System.out.println("e. List User Ratings");
        System.out.println("f. Help");
        System.out.println("g. Exit");
        System.out.println("\n");
    }
}
