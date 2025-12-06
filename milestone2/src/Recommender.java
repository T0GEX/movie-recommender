import java.util.ArrayList;
import java.util.HashMap;

public class Recommender {

    public ArrayList<Movie> recommend(ArrayList<Movie> movies, ArrayList<Rating> ratings) {

        ArrayList<Movie> recommendations = new ArrayList<>();
        HashMap<String, Double> genreWeights = new HashMap<>();
        
        // Build genre weights HashMap
        for (Rating r : ratings) {
            if (r.getRating() >= 4) {
                double weight = (r.getRating() / 5.0) * 2;

                for (Movie m : movies) {
                    if (m.getMovieID() == r.getMovieID()) {
                        for (String genre : m.getGenres()) {
                            genreWeights.put(genre, genreWeights.getOrDefault(genre, 0.0) + weight);
                        }
                        break;
                    }
                }
            }
        }

        // Handle cold start problem
        if (genreWeights.isEmpty()) {
            ArrayList<Movie> sorted = new ArrayList<>(movies);
            sorted.sort((a, b) -> Double.compare(b.getAvgRating() * b.getNumRatings(), a.getAvgRating() * a.getNumRatings()));
            return (sorted.size() > 10) ? new ArrayList<>(sorted.subList(0, 10)) : sorted;
        }

        // Score unrated movies
        HashMap<Movie, Double> scores = new HashMap<>();

        for (Movie m : movies) {
            boolean alreadyRated = false;

            // Check if movie has already been rated by user
            for (Rating r : ratings) {
                if (r.getMovieID() == m.getMovieID()) {
                    alreadyRated = true;
                    break;
                }
            }
            if (alreadyRated) continue;

            // Calculate each movie's genre score
            double genreSum = 0;
            for (String genre : m.getGenres()) {
                genreSum += genreWeights.getOrDefault(genre, 0.0);
            }
            double avgGenreWeight = genreSum / m.getGenres().size();

            // Calculate final score
            double score = (avgGenreWeight * 5) + (m.getAvgRating() * 2) + (m.getNumRatings() * 0.005);
            scores.put(m, score);
        }

        // Get top 10
        ArrayList<Movie> top10 = new ArrayList<>(scores.keySet());
        top10.sort((a, b) -> Double.compare(scores.get(b), scores.get(a)));
        return (top10.size() > 10) ? new ArrayList<>(top10.subList(0, 10)) : top10;
    }
}