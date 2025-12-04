public class HelpAction extends AbstractMenuAction implements MenuAction{
    public HelpAction() {
        this.operationDescription = "Displays instructions on how to use the system.";
    }
    
    @Override
    public String execute() {
        StringBuilder instructions = new StringBuilder();
        instructions.append("=== Movie Recommendation System Help ===\n");
        instructions.append("a. Rate a Movie: Provide a rating for a selected movie.\n");
        instructions.append("b. Remove a Rating: Delete your rating for a selected movie.\n");
        instructions.append("c. Edit a Rating: Update your rating for an existing movie.\n");
        instructions.append("d. Get a Recommendation: Receive movie recommendations based on your ratings.\n");
        instructions.append("e. List User Ratings: Display your rating history.\n");
        instructions.append("f. Help: Display this help message.\n");
        instructions.append("g. Exit: Quit the program.\n");
        return instructions.toString();
    }

    @Override
    public void displayDescription() {
        System.out.println(this.operationDescription);
    }
}
