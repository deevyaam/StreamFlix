import java.awt.BorderLayout;
import java.awt.CardLayout;
import java.awt.Color;
import java.awt.Dimension;
import java.awt.Font;
import java.awt.GridLayout;
import javax.swing.BorderFactory;
import javax.swing.Box;
import javax.swing.BoxLayout;
import javax.swing.JButton;
import javax.swing.JComboBox;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JOptionPane;
import javax.swing.JPanel;
import javax.swing.JScrollPane;
import javax.swing.JTabbedPane;
import javax.swing.JTextArea;
import javax.swing.JTextField;
import javax.swing.SwingConstants;
import javax.swing.UIManager;

/**
 * Swing interface for the StreamFlix application.
 */
public class StreamFlixFrame extends JFrame {
    private final JTextArea catalogArea;
    private final JTextArea subscribersArea;
    private final JTextArea watchlistArea;
    private final JTextField searchGenreField;
    private final JTextField titleField;
    private final JTextField genreField;
    private final JTextField ratingField;
    private final JTextField releaseYearField;
    private final JComboBox<String> contentTypeBox;
    private final JPanel contentExtrasPanel;
    private final JTextField movieDirectorField;
    private final JTextField movieDurationField;
    private final JTextField seriesCreatorField;
    private final JTextField seriesSeasonsField;
    private final JTextField seriesEpisodesField;
    private final JTextField subscriberIdField;
    private final JTextField firstNameField;
    private final JTextField lastNameField;
    private final JTextField emailField;
    private final JComboBox<String> planBox;
    private final JTextField dobDayField;
    private final JTextField dobMonthField;
    private final JTextField dobYearField;
    private final JTextField memberDayField;
    private final JTextField memberMonthField;
    private final JTextField memberYearField;
    private final JTextField watchlistSubscriberField;
    private final JTextField watchlistContentField;
    private final JTextField viewWatchlistSubscriberField;

    /**
     * Creates the StreamFlix GUI window.
     */
    public StreamFlixFrame() {
        setTitle("StreamFlix");
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setSize(1100, 760);
        setMinimumSize(new Dimension(960, 680));
        setLocationRelativeTo(null);

        Color ink = new Color(25, 29, 44);
        Color canvas = new Color(244, 239, 231);
        Color accent = new Color(207, 63, 44);
        Color card = new Color(255, 251, 245);
        Color edge = new Color(219, 208, 191);

        JPanel root = new JPanel(new BorderLayout(16, 16));
        root.setBorder(BorderFactory.createEmptyBorder(16, 16, 16, 16));
        root.setBackground(canvas);

        JLabel header = new JLabel("StreamFlix Dashboard", SwingConstants.CENTER);
        header.setFont(new Font("Georgia", Font.BOLD, 26));
        header.setOpaque(true);
        header.setBackground(ink);
        header.setForeground(Color.WHITE);
        header.setBorder(BorderFactory.createEmptyBorder(18, 12, 18, 12));
        root.add(header, BorderLayout.NORTH);

        JTabbedPane tabs = new JTabbedPane();
        tabs.setBackground(canvas);
        tabs.setForeground(ink);

        catalogArea = buildOutputArea();
        subscribersArea = buildOutputArea();
        watchlistArea = buildOutputArea();
        searchGenreField = new JTextField();
        titleField = new JTextField();
        genreField = new JTextField();
        ratingField = new JTextField();
        releaseYearField = new JTextField();
        contentTypeBox = new JComboBox<String>(new String[] { "Movie", "Series" });
        movieDirectorField = new JTextField();
        movieDurationField = new JTextField();
        seriesCreatorField = new JTextField();
        seriesSeasonsField = new JTextField();
        seriesEpisodesField = new JTextField();
        subscriberIdField = new JTextField();
        firstNameField = new JTextField();
        lastNameField = new JTextField();
        emailField = new JTextField();
        planBox = new JComboBox<String>(new String[] { "Basic", "Standard", "Premium" });
        dobDayField = new JTextField();
        dobMonthField = new JTextField();
        dobYearField = new JTextField();
        memberDayField = new JTextField();
        memberMonthField = new JTextField();
        memberYearField = new JTextField();
        watchlistSubscriberField = new JTextField();
        watchlistContentField = new JTextField();
        viewWatchlistSubscriberField = new JTextField();

        contentExtrasPanel = new JPanel(new CardLayout());
        contentExtrasPanel.setOpaque(false);
        contentExtrasPanel.add(buildMovieFields(edge), "Movie");
        contentExtrasPanel.add(buildSeriesFields(edge), "Series");

        tabs.addTab("Catalog", buildCatalogTab(card, edge, accent));
        tabs.addTab("Subscribers", buildSubscribersTab(card, edge, accent));
        tabs.addTab("Watchlist", buildWatchlistTab(card, edge, accent));

        root.add(tabs, BorderLayout.CENTER);
        setContentPane(root);

        contentTypeBox.addActionListener(event -> {
            CardLayout layout = (CardLayout) contentExtrasPanel.getLayout();
            layout.show(contentExtrasPanel, (String) contentTypeBox.getSelectedItem());
        });

        try {
            UIManager.setLookAndFeel(UIManager.getSystemLookAndFeelClassName());
        } catch (Exception exception) {
            // The system look and feel is optional for this assignment UI.
        }

        refreshCatalog();
        refreshSubscribers();
        watchlistArea.setText("Select a subscriber ID to view a watchlist.");
    }

    /**
     * Builds the catalog tab.
     *
     * @param card card color
     * @param edge border color
     * @param accent accent color
     * @return tab panel
     */
    public JPanel buildCatalogTab(Color card, Color edge, Color accent) {
        JPanel panel = new JPanel(new GridLayout(1, 2, 16, 16));
        panel.setOpaque(false);
        panel.add(buildCard("Add Title", card, edge, buildCatalogForm(accent)));
        panel.add(buildCard("Catalog View", card, edge, buildCatalogBrowser(accent)));
        return panel;
    }

    /**
     * Builds the subscribers tab.
     *
     * @param card card color
     * @param edge border color
     * @param accent accent color
     * @return tab panel
     */
    public JPanel buildSubscribersTab(Color card, Color edge, Color accent) {
        JPanel panel = new JPanel(new GridLayout(1, 2, 16, 16));
        panel.setOpaque(false);
        panel.add(buildCard("Register Subscriber", card, edge, buildSubscriberForm(accent)));
        panel.add(buildCard("Subscriber List", card, edge, buildSubscribersBrowser(accent)));
        return panel;
    }

    /**
     * Builds the watchlist tab.
     *
     * @param card card color
     * @param edge border color
     * @param accent accent color
     * @return tab panel
     */
    public JPanel buildWatchlistTab(Color card, Color edge, Color accent) {
        JPanel panel = new JPanel(new GridLayout(1, 2, 16, 16));
        panel.setOpaque(false);
        panel.add(buildCard("Manage Watchlist", card, edge, buildWatchlistControls(accent)));
        panel.add(buildCard("Watchlist View", card, edge, new JScrollPane(watchlistArea)));
        return panel;
    }

    /**
     * Builds the catalog entry form.
     *
     * @param accent accent color
     * @return form panel
     */
    public JPanel buildCatalogForm(Color accent) {
        JPanel panel = createVerticalPanel();
        panel.add(buildLabeledField("Type", contentTypeBox));
        panel.add(buildLabeledField("Title", titleField));
        panel.add(buildLabeledField("Genre", genreField));
        panel.add(buildLabeledField("Rating", ratingField));
        panel.add(buildLabeledField("Release Year", releaseYearField));
        panel.add(contentExtrasPanel);

        JButton addButton = createActionButton("Add Title", accent);
        addButton.addActionListener(event -> handleAddTitle());
        panel.add(Box.createVerticalStrut(10));
        panel.add(addButton);
        return panel;
    }

    /**
     * Builds the catalog browser panel.
     *
     * @param accent accent color
     * @return browser panel
     */
    public JPanel buildCatalogBrowser(Color accent) {
        JPanel panel = createVerticalPanel();
        JPanel searchRow = new JPanel(new BorderLayout(8, 0));
        searchRow.setOpaque(false);
        searchRow.add(searchGenreField, BorderLayout.CENTER);

        JButton searchButton = createActionButton("Search Genre", accent);
        searchButton.addActionListener(event -> handleSearchGenre());
        searchRow.add(searchButton, BorderLayout.EAST);
        panel.add(buildLabeledSection("Genre Search", searchRow));

        JButton refreshButton = createActionButton("View All Titles", accent.darker());
        refreshButton.addActionListener(event -> refreshCatalog());
        panel.add(Box.createVerticalStrut(8));
        panel.add(refreshButton);
        panel.add(Box.createVerticalStrut(12));
        panel.add(new JScrollPane(catalogArea));
        return panel;
    }

    /**
     * Builds the subscriber form.
     *
     * @param accent accent color
     * @return form panel
     */
    public JPanel buildSubscriberForm(Color accent) {
        JPanel panel = createVerticalPanel();
        panel.add(buildLabeledField("Subscriber ID", subscriberIdField));
        panel.add(buildLabeledField("First Name", firstNameField));
        panel.add(buildLabeledField("Last Name", lastNameField));
        panel.add(buildLabeledField("Email", emailField));
        panel.add(buildLabeledField("Plan", planBox));
        panel.add(buildDateGroup("Date of Birth", dobDayField, dobMonthField, dobYearField));
        panel.add(buildDateGroup("Member Since", memberDayField, memberMonthField, memberYearField));

        JButton registerButton = createActionButton("Register Subscriber", accent);
        registerButton.addActionListener(event -> handleRegisterSubscriber());
        panel.add(Box.createVerticalStrut(10));
        panel.add(registerButton);
        return panel;
    }

    /**
     * Builds the subscriber browser panel.
     *
     * @param accent accent color
     * @return browser panel
     */
    public JPanel buildSubscribersBrowser(Color accent) {
        JPanel panel = createVerticalPanel();
        JButton refreshButton = createActionButton("View All Subscribers", accent.darker());
        refreshButton.addActionListener(event -> refreshSubscribers());
        panel.add(refreshButton);
        panel.add(Box.createVerticalStrut(12));
        panel.add(new JScrollPane(subscribersArea));
        return panel;
    }

    /**
     * Builds watchlist control buttons and fields.
     *
     * @param accent accent color
     * @return control panel
     */
    public JPanel buildWatchlistControls(Color accent) {
        JPanel panel = createVerticalPanel();
        panel.add(buildLabeledField("Subscriber ID", watchlistSubscriberField));
        panel.add(buildLabeledField("Content ID", watchlistContentField));

        JButton addButton = createActionButton("Add To Watchlist", accent);
        addButton.addActionListener(event -> handleAddToWatchlist());
        panel.add(addButton);
        panel.add(Box.createVerticalStrut(24));

        panel.add(buildLabeledField("View Watchlist For Subscriber", viewWatchlistSubscriberField));
        JButton viewButton = createActionButton("View Watchlist", accent.darker());
        viewButton.addActionListener(event -> handleViewWatchlist());
        panel.add(Box.createVerticalStrut(10));
        panel.add(viewButton);
        return panel;
    }

    /**
     * Handles adding a new title from the GUI.
     */
    public void handleAddTitle() {
        try {
            String title = requireText(titleField, "Title is required.");
            String genre = requireText(genreField, "Genre is required.");
            double rating = parseDouble(ratingField.getText(), "Rating must be a valid number.");
            int releaseYear = parseInt(releaseYearField.getText(), "Release year must be a whole number.");
            String type = (String) contentTypeBox.getSelectedItem();
            String contentId;

            if ("Movie".equals(type)) {
                String director = requireText(movieDirectorField, "Director is required.");
                int duration = parseInt(movieDurationField.getText(), "Duration must be a whole number.");
                contentId = StreamFlix.addMovie(title, genre, rating, releaseYear, director, duration);
            } else {
                String creator = requireText(seriesCreatorField, "Creator is required.");
                int seasons = parseInt(seriesSeasonsField.getText(), "Seasons must be a whole number.");
                int episodes = parseInt(seriesEpisodesField.getText(), "Episodes must be a whole number.");
                contentId = StreamFlix.addSeries(title, genre, rating, releaseYear, creator, seasons, episodes);
            }

            refreshCatalog();
            clearCatalogForm();
            showInfo("Title added successfully with ID " + contentId + ".");
        } catch (IllegalArgumentException exception) {
            showError(exception.getMessage());
        }
    }

    /**
     * Handles searching titles by genre.
     */
    public void handleSearchGenre() {
        String genre = searchGenreField.getText().trim();
        if (genre.isEmpty()) {
            refreshCatalog();
            return;
        }

        StringBuilder builder = new StringBuilder();
        for (Content content : StreamFlix.getCatalog()) {
            if (content.getGenre().equalsIgnoreCase(genre)) {
                builder.append(content).append("\n\n");
            }
        }

        if (builder.length() == 0) {
            catalogArea.setText("No titles found for genre '" + genre + "'.");
            return;
        }

        catalogArea.setText(builder.toString().trim());
    }

    /**
     * Handles registering a subscriber from the GUI.
     */
    public void handleRegisterSubscriber() {
        try {
            boolean registered = StreamFlix.registerSubscriber(
                    requireText(subscriberIdField, "Subscriber ID is required."),
                    requireText(firstNameField, "First name is required."),
                    requireText(lastNameField, "Last name is required."),
                    requireText(emailField, "Email is required."),
                    (String) planBox.getSelectedItem(),
                    buildDate(dobDayField, dobMonthField, dobYearField, "date of birth"),
                    buildDate(memberDayField, memberMonthField, memberYearField, "member since date"));

            if (!registered) {
                showError("A subscriber with that ID already exists.");
                return;
            }

            refreshSubscribers();
            clearSubscriberForm();
            showInfo("Subscriber registered successfully.");
        } catch (IllegalArgumentException exception) {
            showError(exception.getMessage());
        }
    }

    /**
     * Handles adding an item to a watchlist.
     */
    public void handleAddToWatchlist() {
        String subscriberId = watchlistSubscriberField.getText().trim();
        String contentId = watchlistContentField.getText().trim();
        if (subscriberId.isEmpty() || contentId.isEmpty()) {
            showError("Subscriber ID and Content ID are required.");
            return;
        }

        boolean added = Watchable.addToWatchList(StreamFlix.getSubscribers(), StreamFlix.getCatalog(), subscriberId,
                contentId);
        if (!added) {
            showError("Unable to add title to watchlist. Check IDs or duplicate entry.");
            return;
        }

        handleViewWatchlist();
        showInfo("Title added to watchlist successfully.");
    }

    /**
     * Handles displaying one subscriber's watchlist.
     */
    public void handleViewWatchlist() {
        String subscriberId = viewWatchlistSubscriberField.getText().trim();
        if (subscriberId.isEmpty()) {
            subscriberId = watchlistSubscriberField.getText().trim();
        }

        if (subscriberId.isEmpty()) {
            showError("Enter a subscriber ID to view the watchlist.");
            return;
        }

        Subscriber subscriber = StreamFlix.findSubscriberById(subscriberId);
        if (subscriber == null) {
            showError("Subscriber not found.");
            return;
        }

        if (subscriber.getWatchList().isEmpty()) {
            watchlistArea.setText("This subscriber has an empty watchlist.");
            return;
        }

        StringBuilder builder = new StringBuilder();
        builder.append("Watchlist for ")
                .append(subscriber.getFName())
                .append(' ')
                .append(subscriber.getLName())
                .append("\n\n");

        for (Content content : subscriber.getWatchList()) {
            builder.append(content).append("\n\n");
        }

        watchlistArea.setText(builder.toString().trim());
    }

    /**
     * Refreshes the catalog display.
     */
    public void refreshCatalog() {
        if (StreamFlix.getCatalog().isEmpty()) {
            catalogArea.setText("Catalog is currently empty.");
            return;
        }

        StringBuilder builder = new StringBuilder();
        for (Content content : StreamFlix.getCatalog()) {
            builder.append(content).append("\n\n");
        }
        catalogArea.setText(builder.toString().trim());
    }

    /**
     * Refreshes the subscriber display.
     */
    public void refreshSubscribers() {
        if (StreamFlix.getSubscribers().isEmpty()) {
            subscribersArea.setText("No subscribers have been registered yet.");
            return;
        }

        StringBuilder builder = new StringBuilder();
        for (Subscriber subscriber : StreamFlix.getSubscribers()) {
            builder.append(subscriber).append("\n\n");
        }
        subscribersArea.setText(builder.toString().trim());
    }

    /**
     * Creates the movie-specific fields panel.
     *
     * @param edge border color
     * @return movie fields panel
     */
    public JPanel buildMovieFields(Color edge) {
        JPanel panel = createVerticalPanel();
        panel.setBorder(BorderFactory.createCompoundBorder(
                BorderFactory.createLineBorder(edge, 1),
                BorderFactory.createEmptyBorder(10, 10, 10, 10)));
        panel.add(buildLabeledField("Director", movieDirectorField));
        panel.add(buildLabeledField("Duration (mins)", movieDurationField));
        return panel;
    }

    /**
     * Creates the series-specific fields panel.
     *
     * @param edge border color
     * @return series fields panel
     */
    public JPanel buildSeriesFields(Color edge) {
        JPanel panel = createVerticalPanel();
        panel.setBorder(BorderFactory.createCompoundBorder(
                BorderFactory.createLineBorder(edge, 1),
                BorderFactory.createEmptyBorder(10, 10, 10, 10)));
        panel.add(buildLabeledField("Creator", seriesCreatorField));
        panel.add(buildLabeledField("Seasons", seriesSeasonsField));
        panel.add(buildLabeledField("Episodes", seriesEpisodesField));
        return panel;
    }

    /**
     * Wraps content in a styled card.
     *
     * @param title card title
     * @param card card background color
     * @param edge border color
     * @param content card body
     * @return card panel
     */
    public JPanel buildCard(String title, Color card, Color edge, java.awt.Component content) {
        JPanel panel = new JPanel(new BorderLayout(0, 12));
        panel.setBackground(card);
        panel.setBorder(BorderFactory.createCompoundBorder(
                BorderFactory.createLineBorder(edge, 1),
                BorderFactory.createEmptyBorder(14, 14, 14, 14)));

        JLabel label = new JLabel(title);
        label.setFont(new Font("Georgia", Font.BOLD, 18));
        panel.add(label, BorderLayout.NORTH);
        panel.add(content, BorderLayout.CENTER);
        return panel;
    }

    /**
     * Creates a vertically stacked panel.
     *
     * @return vertical panel
     */
    public JPanel createVerticalPanel() {
        JPanel panel = new JPanel();
        panel.setOpaque(false);
        panel.setLayout(new BoxLayout(panel, BoxLayout.Y_AXIS));
        return panel;
    }

    /**
     * Creates a labelled field row.
     *
     * @param label label text
     * @param component field component
     * @return row panel
     */
    public JPanel buildLabeledField(String label, java.awt.Component component) {
        JPanel row = createVerticalPanel();
        JLabel fieldLabel = new JLabel(label);
        fieldLabel.setBorder(BorderFactory.createEmptyBorder(0, 0, 4, 0));
        row.add(fieldLabel);
        row.add(component);
        row.add(Box.createVerticalStrut(10));
        return row;
    }

    /**
     * Creates a labelled section row.
     *
     * @param label label text
     * @param component section component
     * @return row panel
     */
    public JPanel buildLabeledSection(String label, java.awt.Component component) {
        JPanel row = createVerticalPanel();
        JLabel fieldLabel = new JLabel(label);
        fieldLabel.setBorder(BorderFactory.createEmptyBorder(0, 0, 4, 0));
        row.add(fieldLabel);
        row.add(component);
        return row;
    }

    /**
     * Creates a three-field date editor.
     *
     * @param label group label
     * @param dayField day field
     * @param monthField month field
     * @param yearField year field
     * @return group panel
     */
    public JPanel buildDateGroup(String label, JTextField dayField, JTextField monthField, JTextField yearField) {
        JPanel row = createVerticalPanel();
        JLabel fieldLabel = new JLabel(label + " (DD / MM / YYYY)");
        fieldLabel.setBorder(BorderFactory.createEmptyBorder(0, 0, 4, 0));
        JPanel dateRow = new JPanel(new GridLayout(1, 3, 8, 0));
        dateRow.setOpaque(false);
        dateRow.add(dayField);
        dateRow.add(monthField);
        dateRow.add(yearField);
        row.add(fieldLabel);
        row.add(dateRow);
        row.add(Box.createVerticalStrut(10));
        return row;
    }

    /**
     * Creates a consistent action button.
     *
     * @param title button text
     * @param color background color
     * @return configured button
     */
    public JButton createActionButton(String title, Color color) {
        JButton button = new JButton(title);
        button.setBackground(color);
        button.setForeground(Color.WHITE);
        button.setFocusPainted(false);
        button.setBorder(BorderFactory.createEmptyBorder(10, 12, 10, 12));
        return button;
    }

    /**
     * Creates a read-only output area.
     *
     * @return configured text area
     */
    public JTextArea buildOutputArea() {
        JTextArea area = new JTextArea();
        area.setEditable(false);
        area.setLineWrap(true);
        area.setWrapStyleWord(true);
        area.setFont(new Font("Consolas", Font.PLAIN, 13));
        area.setBorder(BorderFactory.createEmptyBorder(10, 10, 10, 10));
        return area;
    }

    /**
     * Validates and returns a required text field value.
     *
     * @param field text field
     * @param message validation message
     * @return trimmed field value
     */
    public String requireText(JTextField field, String message) {
        String value = field.getText().trim();
        if (value.isEmpty()) {
            throw new IllegalArgumentException(message);
        }
        return value;
    }

    /**
     * Parses an integer with a friendly error.
     *
     * @param value raw input
     * @param message validation message
     * @return integer value
     */
    public int parseInt(String value, String message) {
        try {
            return Integer.parseInt(value.trim());
        } catch (NumberFormatException exception) {
            throw new IllegalArgumentException(message);
        }
    }

    /**
     * Parses a decimal with a friendly error.
     *
     * @param value raw input
     * @param message validation message
     * @return decimal value
     */
    public double parseDouble(String value, String message) {
        try {
            return Double.parseDouble(value.trim());
        } catch (NumberFormatException exception) {
            throw new IllegalArgumentException(message);
        }
    }

    /**
     * Builds a Date from three fields.
     *
     * @param dayField day field
     * @param monthField month field
     * @param yearField year field
     * @param label logical label for errors
     * @return created date
     */
    public Date buildDate(JTextField dayField, JTextField monthField, JTextField yearField, String label) {
        int day = parseInt(dayField.getText(), "Invalid day for " + label + ".");
        int month = parseInt(monthField.getText(), "Invalid month for " + label + ".");
        int year = parseInt(yearField.getText(), "Invalid year for " + label + ".");
        return new Date(day, month, year);
    }

    /**
     * Clears the title form fields.
     */
    public void clearCatalogForm() {
        titleField.setText("");
        genreField.setText("");
        ratingField.setText("");
        releaseYearField.setText("");
        movieDirectorField.setText("");
        movieDurationField.setText("");
        seriesCreatorField.setText("");
        seriesSeasonsField.setText("");
        seriesEpisodesField.setText("");
    }

    /**
     * Clears the subscriber form fields.
     */
    public void clearSubscriberForm() {
        subscriberIdField.setText("");
        firstNameField.setText("");
        lastNameField.setText("");
        emailField.setText("");
        dobDayField.setText("");
        dobMonthField.setText("");
        dobYearField.setText("");
        memberDayField.setText("");
        memberMonthField.setText("");
        memberYearField.setText("");
        planBox.setSelectedIndex(0);
    }

    /**
     * Shows an information dialog.
     *
     * @param message dialog message
     */
    public void showInfo(String message) {
        JOptionPane.showMessageDialog(this, message, "StreamFlix", JOptionPane.INFORMATION_MESSAGE);
    }

    /**
     * Shows an error dialog.
     *
     * @param message dialog message
     */
    public void showError(String message) {
        JOptionPane.showMessageDialog(this, message, "StreamFlix", JOptionPane.ERROR_MESSAGE);
    }
}