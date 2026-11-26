import java.util.ArrayList;

/**
 * Represents a subscriber account in StreamFlix.
 */
public class Subscriber extends Person implements Watchable {
    private String subscriberId;
    private String email;
    private String plan;
    private Date memSince;
    private ArrayList<Content> watchList;

    /**
     * Creates a default subscriber.
     */
    public Subscriber() {
        this("", "", "", new Date(), "", "Basic", new Date(), new ArrayList<Content>());
    }

    /**
     * Creates a subscriber with all details.
     *
     * @param subscriberId unique subscriber identifier
     * @param fName first name
     * @param lName last name
     * @param dob date of birth
     * @param email email address
     * @param plan subscription plan
     * @param memSince membership start date
     * @param watchList subscriber watchlist
     */
    public Subscriber(String subscriberId, String fName, String lName, Date dob, String email, String plan,
            Date memSince, ArrayList<Content> watchList) {
        super(fName, lName, dob);
        this.subscriberId = subscriberId;
        this.email = email;
        this.plan = plan;
        this.memSince = memSince;
        this.watchList = watchList;
    }

    /**
     * Returns the subscriber ID.
     *
     * @return subscriber identifier
     */
    public String getSubscriberId() {
        return subscriberId;
    }

    /**
     * Updates the subscriber ID.
     *
     * @param subscriberId new subscriber ID
     */
    public void setSubscriberId(String subscriberId) {
        this.subscriberId = subscriberId;
    }

    /**
     * Returns the email.
     *
     * @return email address
     */
    public String getEmail() {
        return email;
    }

    /**
     * Updates the email.
     *
     * @param email new email address
     */
    public void setEmail(String email) {
        this.email = email;
    }

    /**
     * Returns the plan.
     *
     * @return subscription plan
     */
    public String getPlan() {
        return plan;
    }

    /**
     * Updates the plan.
     *
     * @param plan new plan name
     */
    public void setPlan(String plan) {
        this.plan = plan;
    }

    /**
     * Returns the membership date.
     *
     * @return membership start date
     */
    public Date getMemSince() {
        return memSince;
    }

    /**
     * Updates the membership date.
     *
     * @param memSince new membership date
     */
    public void setMemSince(Date memSince) {
        this.memSince = memSince;
    }

    /**
     * Returns the watchlist.
     *
     * @return watchlist contents
     */
    public ArrayList<Content> getWatchList() {
        return watchList;
    }

    /**
     * Updates the watchlist.
     *
     * @param watchList new watchlist reference
     */
    public void setWatchList(ArrayList<Content> watchList) {
        this.watchList = watchList;
    }

    /**
     * Returns the number of titles in the watchlist.
     *
     * @return watchlist size
     */
    public int watchListCount() {
        return watchList.size();
    }

    /**
     * Returns a formatted subscriber description.
     *
     * @return subscriber details
     */
    @Override
    public String toString() {
        return String.format("[%s] %s %s | Email: %s | Plan: %s | DOB: %s | Member Since: %s | Watchlist Items: %d",
                subscriberId, getFName(), getLName(), email, plan, getDob(), memSince, watchListCount());
    }
}