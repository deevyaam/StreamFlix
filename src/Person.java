/**
 * Base abstract class for people in the StreamFlix system.
 */
public abstract class Person {
    private String fName;
    private String lName;
    private Date dob;

    /**
     * Creates a default person.
     */
    public Person() {
        this("", "", new Date());
    }

    /**
     * Creates a person with the given details.
     *
     * @param fName first name
     * @param lName last name
     * @param dob date of birth
     */
    public Person(String fName, String lName, Date dob) {
        this.fName = fName;
        this.lName = lName;
        this.dob = dob;
    }

    /**
     * Returns the first name.
     *
     * @return first name
     */
    public String getFName() {
        return fName;
    }

    /**
     * Updates the first name.
     *
     * @param fName new first name
     */
    public void setFName(String fName) {
        this.fName = fName;
    }

    /**
     * Returns the last name.
     *
     * @return last name
     */
    public String getLName() {
        return lName;
    }

    /**
     * Updates the last name.
     *
     * @param lName new last name
     */
    public void setLName(String lName) {
        this.lName = lName;
    }

    /**
     * Returns the date of birth.
     *
     * @return date of birth
     */
    public Date getDob() {
        return dob;
    }

    /**
     * Updates the date of birth.
     *
     * @param dob new date of birth
     */
    public void setDob(Date dob) {
        this.dob = dob;
    }

    /**
     * Returns a string representation of the person.
     *
     * @return person details
     */
    @Override
    public abstract String toString();
}