import java.util.ArrayList;
import java.util.Scanner;
import javax.swing.JOptionPane;
import javax.swing.SwingUtilities;

/**
 * Console application entry point for the StreamFlix assignment.
 */
public class StreamFlix {
    private static final Scanner SCANNER = new Scanner(System.in);
    private static final ArrayList<Content> catalog = new ArrayList<Content>();
    private static final ArrayList<Subscriber> subscribers = new ArrayList<Subscriber>();
    private static int movieSequence = 1;
    private static int seriesSequence = 1;

    /**
     * Runs the StreamFlix console application.
     *
     * @param args command line arguments
     */
    public static void main(String[] args) {
        seedSampleData();
        if (args.length > 0 && args[0].equalsIgnoreCase("console")) {
            runConsoleApp();
            return;
        }

        launchGui();
    }

    /**
     * Launches the Swing interface.
     */
    public static void launchGui() {
        SwingUtilities.invokeLater(() -> {
            try {
                StreamFlixFrame frame = new StreamFlixFrame();
                frame.setVisible(true);
                frame.toFront();
                frame.requestFocus();
                frame.setAlwaysOnTop(true);
                frame.setAlwaysOnTop(false);
            } catch (Exception exception) {
                exception.printStackTrace();
                JOptionPane.showMessageDialog(null,
                        "Failed to open StreamFlix GUI: " + exception.getMessage(),
                        "StreamFlix Startup Error",
                        JOptionPane.ERROR_MESSAGE);
            }
        });
    }

    /**
     * Runs the console version of the application.
     */
    public static void runConsoleApp() {
        System.out.println("Welcome to StreamFlix!");

        boolean running = true;
        while (running) {
            int mainChoice = readMenuChoice("\nStreamFlix\n1. Catalog\n2. Subscribers\n3. Quit\nEnter your choice > ", 1, 3);
            switch (mainChoice) {
                case 1:
                    openCatalogMenu();
                    break;
                case 2:
                    openSubscribersMenu();
                    break;
                case 3:
                    running = false;
                    System.out.println("Thank you for using StreamFlix. Goodbye!");
                    break;
                default:
                    break;
            }
        }

        SCANNER.close();
    }

    /**
     * Returns the shared catalog.
     *
     * @return catalog list
     */
    public static ArrayList<Content> getCatalog() {
        return catalog;
    }

    /**
     * Returns the shared subscriber list.
     *
     * @return subscriber list
     */
    public static ArrayList<Subscriber> getSubscribers() {
        return subscribers;
    }

    /**
     * Displays and handles the catalog menu.
     */
    public static void openCatalogMenu() {
        boolean inCatalog = true;
        while (inCatalog) {
            int choice = readMenuChoice(
                    "\nCatalog\n1. Add Title (Movie or Series)\n2. View All Titles\n3. Search by Genre\n4. Back\nEnter your choice > ",
                    1, 4);

            switch (choice) {
                case 1:
                    addTitle();
                    break;
                case 2:
                    viewAllTitles();
                    break;
                case 3:
                    searchByGenre();
                    break;
                case 4:
                    inCatalog = false;
                    break;
                default:
                    break;
            }
        }
    }

    /**
     * Displays and handles the subscriber menu.
     */
    public static void openSubscribersMenu() {
        boolean inSubscribers = true;
        while (inSubscribers) {
            int choice = readMenuChoice(
                    "\nSubscribers\n1. Register Subscriber\n2. View All Subscribers\n3. Add to Watchlist\n4. View Watchlist\n5. Back\nEnter your choice > ",
                    1, 5);

            switch (choice) {
                case 1:
                    registerSubscriber();
                    break;
                case 2:
                    viewAllSubscribers();
                    break;
                case 3:
                    addToWatchlist();
                    break;
                case 4:
                    viewWatchlist();
                    break;
                case 5:
                    inSubscribers = false;
                    break;
                default:
                    break;
            }
        }
    }

    /**
     * Prompts the user to add a movie or series.
     */
    public static void addTitle() {
        int typeChoice = readMenuChoice("\nAdd Title\n1. Movie\n2. Series\nEnter your choice > ", 1, 2);
        String title = readRequiredString("Enter title: ");
        String genre = readRequiredString("Enter genre: ");
        double rating = readDouble("Enter rating: ");
        int releaseYear = readInt("Enter release year: ");

        if (typeChoice == 1) {
            String director = readRequiredString("Enter director: ");
            int duration = readInt("Enter duration in minutes: ");
            String contentId = addMovie(title, genre, rating, releaseYear, director, duration);
            System.out.println("Movie added successfully with ID " + contentId + ".");
        } else {
            String creator = readRequiredString("Enter creator: ");
            int seasons = readInt("Enter number of seasons: ");
            int episodes = readInt("Enter number of episodes: ");
            String contentId = addSeries(title, genre, rating, releaseYear, creator, seasons, episodes);
            System.out.println("Series added successfully with ID " + contentId + ".");
        }
    }

    /**
     * Displays every title in the catalog.
     */
    public static void viewAllTitles() {
        if (catalog.isEmpty()) {
            System.out.println("Catalog is currently empty.");
            return;
        }

        System.out.println("\nAll Titles");
        for (Content content : catalog) {
            System.out.println(content);
        }
    }

    /**
     * Finds titles by genre.
     */
    public static void searchByGenre() {
        if (catalog.isEmpty()) {
            System.out.println("Catalog is currently empty.");
            return;
        }

        String genre = readRequiredString("Enter genre to search: ");
        boolean found = false;
        System.out.println("\nSearch Results");
        for (Content content : catalog) {
            if (content.getGenre().equalsIgnoreCase(genre)) {
                System.out.println(content);
                found = true;
            }
        }

        if (!found) {
            System.out.println("No titles found for genre '" + genre + "'.");
        }
    }

    /**
     * Registers a new subscriber.
     */
    public static void registerSubscriber() {
        String subscriberId = readRequiredString("Enter subscriber ID: ");
        if (findSubscriberById(subscriberId) != null) {
            System.out.println("A subscriber with that ID already exists.");
            return;
        }

        String firstName = readRequiredString("Enter first name: ");
        String lastName = readRequiredString("Enter last name: ");
        String email = readRequiredString("Enter email: ");
        String plan = readPlan();

        System.out.println("Enter date of birth:");
        Date dob = readDate();

        System.out.println("Enter membership start date:");
        Date memberSince = readDate();

        boolean registered = registerSubscriber(subscriberId, firstName, lastName, email, plan, dob, memberSince);
        if (registered) {
            System.out.println("Subscriber registered successfully.");
        } else {
            System.out.println("A subscriber with that ID already exists.");
        }
    }

    /**
     * Displays every subscriber.
     */
    public static void viewAllSubscribers() {
        if (subscribers.isEmpty()) {
            System.out.println("No subscribers have been registered yet.");
            return;
        }

        System.out.println("\nAll Subscribers");
        for (Subscriber subscriber : subscribers) {
            System.out.println(subscriber);
        }
    }

    /**
     * Adds content to a subscriber watchlist.
     */
    public static void addToWatchlist() {
        if (subscribers.isEmpty()) {
            System.out.println("No subscribers have been registered yet.");
            return;
        }

        if (catalog.isEmpty()) {
            System.out.println("Catalog is currently empty.");
            return;
        }

        String subscriberId = readRequiredString("Enter subscriber ID: ");
        String contentId = readRequiredString("Enter content ID: ");

        boolean added = Watchable.addToWatchList(subscribers, catalog, subscriberId, contentId);
        if (added) {
            System.out.println("Title added to watchlist successfully.");
        } else {
            System.out.println("Unable to add title to watchlist. Check IDs or duplicate entry.");
        }
    }

    /**
     * Displays the watchlist for one subscriber.
     */
    public static void viewWatchlist() {
        String subscriberId = readRequiredString("Enter subscriber ID: ");
        Subscriber subscriber = findSubscriberById(subscriberId);

        if (subscriber == null) {
            System.out.println("Subscriber not found.");
            return;
        }

        if (subscriber.getWatchList().isEmpty()) {
            System.out.println("This subscriber has an empty watchlist.");
            return;
        }

        System.out.println("\nWatchlist for " + subscriber.getFName() + " " + subscriber.getLName());
        for (Content content : subscriber.getWatchList()) {
            System.out.println(content);
        }
    }

    /**
     * Locates a subscriber by ID.
     *
     * @param subscriberId subscriber identifier
     * @return matching subscriber or null
     */
    public static Subscriber findSubscriberById(String subscriberId) {
        for (Subscriber subscriber : subscribers) {
            if (subscriber.getSubscriberId().equalsIgnoreCase(subscriberId)) {
                return subscriber;
            }
        }
        return null;
    }

    /**
     * Locates a content item by ID.
     *
     * @param contentId content identifier
     * @return matching content or null
     */
    public static Content findContentById(String contentId) {
        for (Content content : catalog) {
            if (content.getContentId().equalsIgnoreCase(contentId)) {
                return content;
            }
        }
        return null;
    }

    /**
     * Adds a movie to the catalog.
     *
     * @param title movie title
     * @param genre movie genre
     * @param rating movie rating
     * @param releaseYear release year
     * @param director director name
     * @param duration duration in minutes
     * @return generated content ID
     */
    public static String addMovie(String title, String genre, double rating, int releaseYear, String director,
            int duration) {
        String contentId = generateMovieId();
        catalog.add(new Movie(contentId, title, genre, rating, new Date(1, 1, releaseYear), director, duration));
        return contentId;
    }

    /**
     * Adds a series to the catalog.
     *
     * @param title series title
     * @param genre series genre
     * @param rating series rating
     * @param releaseYear release year
     * @param creator creator name
     * @param seasons season count
     * @param episodes episode count
     * @return generated content ID
     */
    public static String addSeries(String title, String genre, double rating, int releaseYear, String creator,
            int seasons, int episodes) {
        String contentId = generateSeriesId();
        catalog.add(new Series(contentId, title, genre, rating, new Date(1, 1, releaseYear), creator, seasons,
                episodes));
        return contentId;
    }

    /**
     * Registers a new subscriber when the ID is unique.
     *
     * @param subscriberId subscriber identifier
     * @param firstName first name
     * @param lastName last name
     * @param email email address
     * @param plan subscription plan
     * @param dob date of birth
     * @param memberSince membership start date
     * @return true when registration succeeds
     */
    public static boolean registerSubscriber(String subscriberId, String firstName, String lastName, String email,
            String plan, Date dob, Date memberSince) {
        if (findSubscriberById(subscriberId) != null) {
            return false;
        }

        subscribers.add(new Subscriber(subscriberId, firstName, lastName, dob, email, normalizePlan(plan),
                memberSince, new ArrayList<Content>()));
        return true;
    }

    /**
     * Normalizes a plan name for storage.
     *
     * @param plan raw plan text
     * @return normalized plan text
     */
    public static String normalizePlan(String plan) {
        String lowerPlan = plan.trim().toLowerCase();
        return Character.toUpperCase(lowerPlan.charAt(0)) + lowerPlan.substring(1);
    }

    /**
     * Reads a numeric menu choice in a bounded range.
     *
     * @param prompt prompt to show
     * @param min minimum accepted value
     * @param max maximum accepted value
     * @return valid choice
     */
    public static int readMenuChoice(String prompt, int min, int max) {
        while (true) {
            int choice = readInt(prompt);
            if (choice >= min && choice <= max) {
                return choice;
            }
            System.out.println("Please enter a number between " + min + " and " + max + ".");
        }
    }

    /**
     * Reads an integer value.
     *
     * @param prompt prompt to show
     * @return integer value
     */
    public static int readInt(String prompt) {
        while (true) {
            System.out.print(prompt);
            String value = SCANNER.nextLine().trim();
            try {
                return Integer.parseInt(value);
            } catch (NumberFormatException exception) {
                System.out.println("Invalid input. Please enter a whole number.");
            }
        }
    }

    /**
     * Reads a decimal value.
     *
     * @param prompt prompt to show
     * @return decimal value
     */
    public static double readDouble(String prompt) {
        while (true) {
            System.out.print(prompt);
            String value = SCANNER.nextLine().trim();
            try {
                return Double.parseDouble(value);
            } catch (NumberFormatException exception) {
                System.out.println("Invalid input. Please enter a valid decimal number.");
            }
        }
    }

    /**
     * Reads a required string value.
     *
     * @param prompt prompt to show
     * @return non-empty string
     */
    public static String readRequiredString(String prompt) {
        while (true) {
            System.out.print(prompt);
            String value = SCANNER.nextLine().trim();
            if (!value.isEmpty()) {
                return value;
            }
            System.out.println("This field is required.");
        }
    }

    /**
     * Reads a plan value.
     *
     * @return plan name
     */
    public static String readPlan() {
        while (true) {
            String plan = readRequiredString("Enter plan (Basic/Standard/Premium): ");
            if (plan.equalsIgnoreCase("Basic") || plan.equalsIgnoreCase("Standard")
                    || plan.equalsIgnoreCase("Premium")) {
                return normalizePlan(plan);
            }
            System.out.println("Plan must be Basic, Standard, or Premium.");
        }
    }

    /**
     * Reads a full date from console input.
     *
     * @return created date
     */
    public static Date readDate() {
        int day = readInt("Day: ");
        int month = readInt("Month: ");
        int year = readInt("Year: ");
        return new Date(day, month, year);
    }

    /**
     * Generates the next movie identifier.
     *
     * @return movie identifier
     */
    public static String generateMovieId() {
        return String.format("MOV%03d", movieSequence++);
    }

    /**
     * Generates the next series identifier.
     *
     * @return series identifier
     */
    public static String generateSeriesId() {
        return String.format("SER%03d", seriesSequence++);
    }

    /**
     * Seeds a small dataset to make the app easier to demonstrate.
     */
    public static void seedSampleData() {
        if (!catalog.isEmpty() || !subscribers.isEmpty()) {
            return;
        }

        catalog.add(new Movie(generateMovieId(), "The Cipher", "Thriller", 8.1, new Date(1, 1, 2024),
                "Mira Khan", 118));
        catalog.add(new Series(generateSeriesId(), "Blue Horizon", "Drama", 8.7, new Date(1, 1, 2023),
                "Daniel Shore", 3, 24));

        subscribers.add(new Subscriber("SUB001", "Ava", "Raman", new Date(14, 5, 2002), "ava@example.com",
                "Premium", new Date(1, 6, 2026), new ArrayList<Content>()));
    }
}