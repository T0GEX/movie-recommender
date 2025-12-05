import java.util.Scanner;

public class MovieRecommendationSystem {

    private DataStoreFile dataStore;
    private Recommender recommender;
    private MainMenu mainMenu;
    private Scanner scanner;

    public MovieRecommendationSystem() {
        try {
            // Initialize subsystems
            this.dataStore = new DataStoreFile();
            this.recommender = new Recommender();
            this.mainMenu = new MainMenu();
            this.scanner = new Scanner(System.in);

            // Load data files
            DataStoreFile.loadMovies("milestone2/data/movies.txt");
            DataStoreFile.loadRatings("milestone2/data/my_ratings.txt");
        } catch (Exception e) {
            System.out.println("Error during system initialization: " + e.getMessage());
            e.printStackTrace();
        }
    }

    public void start() {
        while (true) {
            try {
                mainMenu.displayOperations();
                System.out.println("Enter your choice: ");
                String input = scanner.nextLine().trim();
                mainMenu.executeOperation(input);
            } catch (Exception e) {
                System.out.println("Error executing operation: " + e.getMessage());
                e.printStackTrace();
            }
        }
    }

    public static void main(String args[]) {
        MovieRecommendationSystem system = new MovieRecommendationSystem();
        system.start();
    }
}
