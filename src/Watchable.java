import java.util.ArrayList;

/**
 * Defines watchlist related behavior.
 */
public interface Watchable {

    /**
     * Adds a catalog item to a subscriber watchlist when all checks pass.
     *
     * @param subscribers list of subscribers
     * @param catalog list of content
     * @param subscriberId target subscriber identifier
     * @param contentId target content identifier
     * @return true when the item is added, otherwise false
     */
    static boolean addToWatchList(ArrayList<Subscriber> subscribers, ArrayList<Content> catalog,
            String subscriberId, String contentId) {
        Subscriber matchedSubscriber = null;
        Content matchedContent = null;

        for (Subscriber subscriber : subscribers) {
            if (subscriber.getSubscriberId().equalsIgnoreCase(subscriberId)) {
                matchedSubscriber = subscriber;
                break;
            }
        }

        if (matchedSubscriber == null) {
            return false;
        }

        for (Content content : catalog) {
            if (content.getContentId().equalsIgnoreCase(contentId)) {
                matchedContent = content;
                break;
            }
        }

        if (matchedContent == null) {
            return false;
        }

        for (Content content : matchedSubscriber.getWatchList()) {
            if (content.getContentId().equalsIgnoreCase(contentId)) {
                return false;
            }
        }

        matchedSubscriber.getWatchList().add(matchedContent);
        return true;
    }
}