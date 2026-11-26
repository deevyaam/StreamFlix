/**
 * Represents a movie in the catalog.
 */
public class Movie extends Content {
    private String director;
    private int durationMins;
    private static int movieCount;

    /**
     * Creates a default movie.
     */
    public Movie() {
        this("", "", "", 0.0, new Date(1, 1, 2000), "", 0);
    }

    /**
     * Creates a movie with all details.
     *
     * @param contentId unique content identifier
     * @param title movie title
     * @param genre genre name
     * @param rating audience rating
     * @param releaseYear release year holder
     * @param director director name
     * @param durationMins runtime in minutes
     */
    public Movie(String contentId, String title, String genre, double rating, Date releaseYear,
            String director, int durationMins) {
        super(contentId, title, genre, rating, releaseYear);
        this.director = director;
        this.durationMins = durationMins;
        movieCount++;
    }

    /**
     * Returns the director.
     *
     * @return director name
     */
    public String getDirector() {
        return director;
    }

    /**
     * Updates the director.
     *
     * @param director new director name
     */
    public void setDirector(String director) {
        this.director = director;
    }

    /**
     * Returns the duration in minutes.
     *
     * @return movie duration
     */
    public int getDurationMins() {
        return durationMins;
    }

    /**
     * Updates the duration in minutes.
     *
     * @param durationMins new duration
     */
    public void setDurationMins(int durationMins) {
        this.durationMins = durationMins;
    }

    /**
     * Returns the number of movie instances created.
     *
     * @return movie count
     */
    public static int getMovieCount() {
        return movieCount;
    }

    /**
     * Returns a formatted movie description.
     *
     * @return movie details
     */
    @Override
    public String toString() {
        return String.format(
                "[%s] %s | Genre: %s | Rating: %.1f | Release Year: %d | Type: Movie | Director: %s | Duration: %d mins",
                getContentId(), getTitle(), getGenre(), getRating(), getReleaseYear().getYear(), director, durationMins);
    }
}