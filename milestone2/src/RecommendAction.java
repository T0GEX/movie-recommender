import java.util.ArrayList;

public class RecommendAction extends AbstractMenuAction implements MenuAction {
    public RecommendAction() {
        this.operationDescription = "Provides content-based movie recommendations based on your previous ratings.";
    }
    
    @Override
    public String execute() {
        try {
            ArrayList<Movie> movies = DataStoreFile.getMovies();
            ArrayList<Rating> ratings = DataStoreFile.getUserRatings();

            if (movies.isEmpty()) {
                return "No movies loaded. Please check your movies file.";
            }

            Recommender recommender = new Recommender();
            ArrayList<Movie> recommendations = recommender.recommend(movies, ratings);

            if (recommendations.isEmpty()) {
                return "No recommendations available at this time.";
            }

            StringBuilder sb = new StringBuilder("Recommend movies:\n");

            for (Movie m : recommendations) {
                sb.append(String.format("- %s, Avg Rating: %.1f\n", m.getMovieTitle(), m.getAvgRating()));
            }

            return sb.toString();
        } catch (Exception e) {
            return "Error generating recommendations: " + e.getMessage();
        }
    }

    @Override
    public void displayDescription() {
        System.out.println(this.operationDescription);
    }
}