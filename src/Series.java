/**
 * Represents a series in the catalog.
 */
public class Series extends Content {
    private String creator;
    private int seasons;
    private int noOfEpisodes;
    private static int seriesCount;

    /**
     * Creates a default series.
     */
    public Series() {
        this("", "", "", 0.0, new Date(1, 1, 2000), "", 0, 0);
    }

    /**
     * Creates a series with all details.
     *
     * @param contentId unique content identifier
     * @param title series title
     * @param genre genre name
     * @param rating audience rating
     * @param releaseYear release year holder
     * @param creator creator name
     * @param seasons number of seasons
     * @param noOfEpisodes number of episodes
     */
    public Series(String contentId, String title, String genre, double rating, Date releaseYear,
            String creator, int seasons, int noOfEpisodes) {
        super(contentId, title, genre, rating, releaseYear);
        this.creator = creator;
        this.seasons = seasons;
        this.noOfEpisodes = noOfEpisodes;
        seriesCount++;
    }

    /**
     * Returns the creator.
     *
     * @return creator name
     */
    public String getCreator() {
        return creator;
    }

    /**
     * Updates the creator.
     *
     * @param creator new creator name
     */
    public void setCreator(String creator) {
        this.creator = creator;
    }

    /**
     * Returns the number of seasons.
     *
     * @return season count
     */
    public int getSeasons() {
        return seasons;
    }

    /**
     * Updates the number of seasons.
     *
     * @param seasons new season count
     */
    public void setSeasons(int seasons) {
        this.seasons = seasons;
    }

    /**
     * Returns the episode count.
     *
     * @return number of episodes
     */
    public int getNoOfEpisodes() {
        return noOfEpisodes;
    }

    /**
     * Updates the episode count.
     *
     * @param noOfEpisodes new episode count
     */
    public void setNoOfEpisodes(int noOfEpisodes) {
        this.noOfEpisodes = noOfEpisodes;
    }

    /**
     * Returns the number of series instances created.
     *
     * @return series count
     */
    public static int getSeriesCount() {
        return seriesCount;
    }

    /**
     * Returns a formatted series description.
     *
     * @return series details
     */
    @Override
    public String toString() {
        return String.format(
                "[%s] %s | Genre: %s | Rating: %.1f | Release Year: %d | Type: Series | Creator: %s | Seasons: %d | Episodes: %d",
                getContentId(), getTitle(), getGenre(), getRating(), getReleaseYear().getYear(), creator, seasons,
                noOfEpisodes);
    }
}