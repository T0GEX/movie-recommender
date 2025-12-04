import java.util.ArrayList;

public class Movie {
    private int movieID;
    private String title;
    private String director;
    private int year;
    private ArrayList<String> genres;
    private double avgRating;
    private int numRatings;

    public Movie(int movieID, String title, String director, int year, ArrayList<String> genres, double avgRating, int numRatings) {
        this.movieID = movieID;
        this.title = title;
        this.director = director;
        this.year = year;
        this.genres = genres;
        this.avgRating = avgRating;
        this.numRatings = numRatings;
    }

    public Movie() {
        
    }

    public int getNumRatings() {
        return numRatings;
    }

    public double getAvgRating() {
        return avgRating;
    }

    public int getMovieID() {
        return movieID;
    }

    public String getMovieTitle() {
        return title;
    }

    public ArrayList<String> getGenres() {
        return genres;
    }

    public void updateAvgRating(double newRating) {
        this.avgRating = newRating;
    }

    public void updateNumRatings(int newNumRatings) {
        this.numRatings = newNumRatings;
    }
}
