/**
 * Utility date class used for birthdays, membership dates, and release years.
 */
public class Date {
    private int day;
    private int month;
    private int year;

    /**
     * Creates a default date.
     */
    public Date() {
        this(1, 1, 2000);
    }

    /**
     * Creates a date with all fields.
     *
     * @param day day of month
     * @param month month of year
     * @param year year value
     */
    public Date(int day, int month, int year) {
        this.day = day;
        this.month = month;
        this.year = year;
    }

    /**
     * Returns the day.
     *
     * @return day value
     */
    public int getDay() {
        return day;
    }

    /**
     * Updates the day.
     *
     * @param day new day value
     */
    public void setDay(int day) {
        this.day = day;
    }

    /**
     * Returns the month.
     *
     * @return month value
     */
    public int getMonth() {
        return month;
    }

    /**
     * Updates the month.
     *
     * @param month new month value
     */
    public void setMonth(int month) {
        this.month = month;
    }

    /**
     * Returns the year.
     *
     * @return year value
     */
    public int getYear() {
        return year;
    }

    /**
     * Updates the year.
     *
     * @param year new year value
     */
    public void setYear(int year) {
        this.year = year;
    }

    /**
     * Returns a simple date format.
     *
     * @return formatted date text
     */
    @Override
    public String toString() {
        return String.format("%02d/%02d/%04d", day, month, year);
    }
}