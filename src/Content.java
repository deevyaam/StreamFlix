/**
 * Base abstract class for all streamable content.
 */
public abstract class Content {
    private String contentId;
    private String title;
    private String genre;
    private double rating;
    private Date releaseYear;

    /**
     * Creates default content.
     */
    public Content() {
        this("", "", "", 0.0, new Date(1, 1, 2000));
    }

    /**
     * Creates content with the given values.
     *
     * @param contentId unique content identifier
     * @param title content title
     * @param genre content genre
     * @param rating content rating
     * @param releaseYear release year holder
     */
    public Content(String contentId, String title, String genre, double rating, Date releaseYear) {
        this.contentId = contentId;
        this.title = title;
        this.genre = genre;
        this.rating = rating;
        this.releaseYear = releaseYear;
    }

    /**
     * Returns the content ID.
     *
     * @return content ID
     */
    public String getContentId() {
        return contentId;
    }

    /**
     * Updates the content ID.
     *
     * @param contentId new content ID
     */
    public void setContentId(String contentId) {
        this.contentId = contentId;
    }

    /**
     * Returns the title.
     *
     * @return title value
     */
    public String getTitle() {
        return title;
    }

    /**
     * Updates the title.
     *
     * @param title new title
     */
    public void setTitle(String title) {
        this.title = title;
    }

    /**
     * Returns the genre.
     *
     * @return genre value
     */
    public String getGenre() {
        return genre;
    }

    /**
     * Updates the genre.
     *
     * @param genre new genre
     */
    public void setGenre(String genre) {
        this.genre = genre;
    }

    /**
     * Returns the rating.
     *
     * @return rating value
     */
    public double getRating() {
        return rating;
    }

    /**
     * Updates the rating.
     *
     * @param rating new rating
     */
    public void setRating(double rating) {
        this.rating = rating;
    }

    /**
     * Returns the release year date object.
     *
     * @return release year holder
     */
    public Date getReleaseYear() {
        return releaseYear;
    }

    /**
     * Updates the release year.
     *
     * @param releaseYear new release year holder
     */
    public void setReleaseYear(Date releaseYear) {
        this.releaseYear = releaseYear;
    }

    /**
     * Returns the content type name.
     *
     * @return simple class name
     */
    public String getType() {
        return getClass().getSimpleName();
    }

    /**
     * Returns a string representation of the content.
     *
     * @return content details
     */
    @Override
    public abstract String toString();
}