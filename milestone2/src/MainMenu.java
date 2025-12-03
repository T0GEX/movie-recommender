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

        operations.put('a', rateMovie);
        operations.put('b', removeRating);
        operations.put('c', editRating);
        operations.put('d', recommend);
        operations.put('e', viewRatings);
        operations.put('f', help);
        //TODO -- exit action?
    }

    public void executeOperation(String decision) {
        if (decision.length() == 1 && Character.isLetter(decision.charAt(0)) && decision.charAt(0) < 'h') {
            operations.get(decision.charAt(0)).execute();
        }
        else {
            System.out.println("placeholder error"); //TODO -- error: Invalid Input
        }

        //probably replace with try catch
    }

    public void addOperation(Character c, MenuAction ma) {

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
