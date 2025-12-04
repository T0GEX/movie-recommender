import java.util.ArrayList;

public class ViewRatingsAction extends AbstractMenuAction implements MenuAction {
    public ViewRatingsAction() {
        this.operationDescription = "Lists the user's rating history provided by the user ratings file.";
    }
    
    @Override
    public String execute() {
        ArrayList<Rating> userRatings = DataStoreFile.getUserRatings();
        
        System.out.println("Displaying user ratings:\n");

        if (userRatings.isEmpty()) {
            System.out.println("User currently has no ratings.\n");
        }
        else {
            for (Rating r : userRatings) {
                System.out.println("Movie ID: " + r.getMovieID());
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
