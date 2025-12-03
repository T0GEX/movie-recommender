public class Rating {
    private int movieID;
    private int rating;
    String timestamp;

    public Rating(int movieID, int rating, String timestamp) {
        this.movieID = movieID;
        this.rating = rating; 
        this.timestamp = timestamp;
    }

    public int getRating() {
        return rating;
    }

    public String getTimestamp() {
        return timestamp;
    }

    public int getMovieID() {
        return movieID;
    }

    public void updateRating(int newRating) {
        this.rating = newRating;
    }

    public void updateTimestamp(String newTimestamp) {
        this.timestamp = newTimestamp;
    }
}
