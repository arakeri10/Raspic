package fr.arakeri10.raspik.software;

import fr.arakeri10.raspik.artist.Group;
import fr.arakeri10.raspik.artist.Solo;
import fr.arakeri10.raspik.data.fileManager.FileManager;
import fr.arakeri10.raspik.data.serializer.Serializer;
import fr.arakeri10.raspik.songs.Albums;
import fr.arakeri10.raspik.songs.Playlist;
import fr.arakeri10.raspik.songs.Review;
import fr.arakeri10.raspik.songs.Track;
import fr.arakeri10.raspik.users.Administrator;
import fr.arakeri10.raspik.users.Subscribed;
import fr.arakeri10.raspik.users.User;
import fr.arakeri10.raspik.users.Visitor;

import javafx.application.Application;
import javafx.application.Platform;
import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import javafx.geometry.Insets;
import javafx.geometry.Pos;
import javafx.scene.Scene;
import javafx.scene.control.*;
import javafx.scene.layout.*;
import javafx.scene.paint.Color;
import javafx.scene.text.Font;
import javafx.scene.text.FontWeight;
import javafx.scene.text.Text;
import javafx.stage.Stage;

import java.io.File;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.stream.Collectors;

public class SoftwareGUI extends Application {

    // ==================== Mêmes attributs que Software ====================
    private ArrayList<User> users;
    private ArrayList<Albums> albums;
    private ArrayList<Track> tracks;
    private ArrayList<Playlist> playlists;
    private ArrayList<Group> groups;
    private ArrayList<Solo> solos;
    private ArrayList<Review> reviews;

    private FileManager fileManager = new FileManager();
    private Serializer serializer = new Serializer();

    private File directory = new File("Data");
    private HashMap<String, String> files = new HashMap<>();

    private User currentUser;
    private Visitor currentVisitor;

    // ==================== JavaFX ====================
    private Stage primaryStage;
    private BorderPane rootPane;
    private VBox contentArea;

    // Couleurs du thème
    private static final String BG_COLOR = "#1a1a2e";
    private static final String CARD_COLOR = "#16213e";
    private static final String ACCENT_COLOR = "#e94560";
    private static final String ACCENT_HOVER = "#ff6b81";
    private static final String TEXT_COLOR = "#eaeaea";
    private static final String TEXT_MUTED = "#a0a0b0";
    private static final String INPUT_BG = "#0f3460";
    private static final String SUCCESS_COLOR = "#2ed573";
    private static final String WARNING_COLOR = "#ffa502";

    public SoftwareGUI() {
        this.users = new ArrayList<>();
        this.albums = new ArrayList<>();
        this.tracks = new ArrayList<>();
        this.playlists = new ArrayList<>();
        this.groups = new ArrayList<>();
        this.solos = new ArrayList<>();
        this.reviews = new ArrayList<>();

        this.users.add(new Administrator("toto@tata.com", "toto"));

        initFile();
    }

    @Override
    public void start(Stage primaryStage) {
        this.primaryStage = primaryStage;
        primaryStage.setTitle("Raspik - Music Manager");
        primaryStage.setMinWidth(900);
        primaryStage.setMinHeight(650);

        rootPane = new BorderPane();
        rootPane.setStyle("-fx-background-color: " + BG_COLOR + ";");

        contentArea = new VBox(15);
        contentArea.setPadding(new Insets(30));
        contentArea.setAlignment(Pos.TOP_CENTER);

        ScrollPane scrollPane = new ScrollPane(contentArea);
        scrollPane.setFitToWidth(true);
        scrollPane.setStyle("-fx-background: " + BG_COLOR + "; -fx-background-color: " + BG_COLOR + ";");

        rootPane.setCenter(scrollPane);

        Scene scene = new Scene(rootPane, 900, 650);
        primaryStage.setScene(scene);
        primaryStage.setOnCloseRequest(e -> {
            saveFile();
            Platform.exit();
        });
        primaryStage.show();

        showMainMenu();
    }

    // ==================== Écrans Principaux ====================

    private void showMainMenu() {
        clearContent();
        currentUser = null;
        currentVisitor = null;
        updateHeader(null);

        Text title = createTitle("Raspik");
        Text subtitle = createSubtitle("Your Personal Music Manager");

        Button loginBtn = createButton("Login", ACCENT_COLOR);
        loginBtn.setOnAction(e -> showLoginMenu());

        Button createAccountBtn = createButton("Create an Account", INPUT_BG);
        createAccountBtn.setOnAction(e -> showCreateAccountScreen());

        Button visitorBtn = createButton("Continue as Visitor", INPUT_BG);
        visitorBtn.setOnAction(e -> {
            currentVisitor = new Visitor();
            showVisitorMenu();
        });

        Button exitBtn = createButton("Exit", "#333345");
        exitBtn.setOnAction(e -> {
            saveFile();
            Platform.exit();
        });

        VBox menuBox = createCard();
        menuBox.getChildren().addAll(title, subtitle, createSpacer(20), loginBtn, createAccountBtn, visitorBtn, exitBtn);
        contentArea.getChildren().add(menuBox);
    }

    private void showLoginMenu() {
        clearContent();
        Text title = createTitle("Login");

        Button adminBtn = createButton("Admin Login", ACCENT_COLOR);
        adminBtn.setOnAction(e -> showLoginForm(true));

        Button subscribedBtn = createButton("Subscriber Login", INPUT_BG);
        subscribedBtn.setOnAction(e -> showLoginForm(false));

        Button backBtn = createButton("Back", "#333345");
        backBtn.setOnAction(e -> showMainMenu());

        VBox menuBox = createCard();
        menuBox.getChildren().addAll(title, createSpacer(10), adminBtn, subscribedBtn, backBtn);
        contentArea.getChildren().add(menuBox);
    }

    private void showLoginForm(boolean isAdmin) {
        clearContent();
        Text title = createTitle(isAdmin ? "Admin Login" : "Subscriber Login");

        TextField emailField = createTextField("Email");
        PasswordField passwordField = createPasswordField("Password");
        Label statusLabel = createStatusLabel();

        Button loginBtn = createButton("Login", ACCENT_COLOR);
        loginBtn.setOnAction(e -> {
            String email = emailField.getText().trim();
            String password = passwordField.getText();

            if (email.isEmpty() || !User.isValidEmail(email)) {
                showStatus(statusLabel, "Invalid email format.", false);
                return;
            }
            if (password.isEmpty()) {
                showStatus(statusLabel, "Password cannot be empty.", false);
                return;
            }

            if (isAdmin) {
                currentUser = Administrator.login(users, email, password);
                if (currentUser != null) showAdminMenu();
                else showStatus(statusLabel, "Admin not found.", false);
            } else {
                currentUser = Subscribed.login(users, email, password);
                if (currentUser != null) showSubscribedMenu();
                else showStatus(statusLabel, "Subscriber not found.", false);
            }
        });

        Button backBtn = createButton("Back", "#333345");
        backBtn.setOnAction(e -> showLoginMenu());

        VBox formBox = createCard();
        formBox.getChildren().addAll(title, createSpacer(10), emailField, passwordField, statusLabel, loginBtn, backBtn);
        contentArea.getChildren().add(formBox);
    }

    private void showCreateAccountScreen() {
        clearContent();
        Text title = createTitle("Create Account");

        TextField firstNameField = createTextField("First Name");
        TextField lastNameField = createTextField("Last Name");
        TextField emailField = createTextField("Email");
        TextField pseudoField = createTextField("Pseudo");
        PasswordField passwordField = createPasswordField("Password");
        Label statusLabel = createStatusLabel();

        Button createBtn = createButton("Create", SUCCESS_COLOR);
        createBtn.setOnAction(e -> {
            String firstName = firstNameField.getText().trim();
            String lastName = lastNameField.getText().trim();
            String email = emailField.getText().trim();
            String pseudo = pseudoField.getText().trim();
            String password = passwordField.getText();

            if (firstName.isEmpty() || lastName.isEmpty() || pseudo.isEmpty() || password.isEmpty()) {
                showStatus(statusLabel, "All fields are required.", false);
                return;
            }
            if (!User.isValidEmail(email)) {
                showStatus(statusLabel, "Invalid email format.", false);
                return;
            }

            currentUser = new Subscribed(firstName, lastName, email, pseudo, password);
            users.add(currentUser);
            showSubscribedMenu();
        });

        Button backBtn = createButton("Back", "#333345");
        backBtn.setOnAction(e -> showMainMenu());

        VBox formBox = createCard();
        formBox.getChildren().addAll(title, createSpacer(10),
                firstNameField, lastNameField, emailField, pseudoField, passwordField,
                statusLabel, createBtn, backBtn);
        contentArea.getChildren().add(formBox);
    }

    // ==================== Menu Visiteur ====================

    private void showVisitorMenu() {
        clearContent();
        updateHeader("Visitor");
        Text title = createTitle("Visitor Mode");
        Text info = createSubtitle("Listening: " + currentVisitor.getListenRemaining() + " remaining");

        Button catalogueBtn = createButton("Browse Catalogue", ACCENT_COLOR);
        catalogueBtn.setOnAction(e -> showCatalogueMenu());

        Button backBtn = createButton("Back to Main Menu", "#333345");
        backBtn.setOnAction(e -> showMainMenu());

        VBox menuBox = createCard();
        menuBox.getChildren().addAll(title, info, createSpacer(10), catalogueBtn, backBtn);
        contentArea.getChildren().add(menuBox);
    }

    // ==================== Menu Abonné ====================

    private void showSubscribedMenu() {
        clearContent();
        updateHeader(currentUser.getFirstName());
        Text title = createTitle("Welcome, " + currentUser.getFirstName() + "!");

        Button listenBtn = createButton("Listen to Music", ACCENT_COLOR);
        listenBtn.setOnAction(e -> showCatalogueMenu());

        Button createPlaylistBtn = createButton("Create a Playlist", INPUT_BG);
        createPlaylistBtn.setOnAction(e -> showCreatePlaylistScreen());

        Button managePlaylistBtn = createButton("Manage Playlists", INPUT_BG);
        managePlaylistBtn.setOnAction(e -> showManagePlaylistScreen());

        Button historyBtn = createButton("View History", INPUT_BG);
        historyBtn.setOnAction(e -> showHistoryScreen());

        Button reviewBtn = createButton("Rate & Review a Track", WARNING_COLOR);
        reviewBtn.setOnAction(e -> showReviewScreen());

        Button viewReviewsBtn = createButton("View Track Reviews", INPUT_BG);
        viewReviewsBtn.setOnAction(e -> showViewReviewsScreen());

        Button collabBtn = createButton("Collaborative Playlists", ACCENT_COLOR);
        collabBtn.setOnAction(e -> showCollaborativePlaylistMenu());

        Button logoutBtn = createButton("Log Out", "#333345");
        logoutBtn.setOnAction(e -> showMainMenu());

        VBox menuBox = createCard();
        menuBox.getChildren().addAll(title, createSpacer(10),
                listenBtn, createPlaylistBtn, managePlaylistBtn, historyBtn,
                reviewBtn, viewReviewsBtn, collabBtn, logoutBtn);
        contentArea.getChildren().add(menuBox);
    }

    // ==================== Menu Admin ====================

    private void showAdminMenu() {
        clearContent();
        updateHeader("Admin");
        Text title = createTitle("Admin Panel");

        Button manageArtistsBtn = createButton("Manage Artists", INPUT_BG);
        // TODO manageArtistsBtn.setOnAction(e -> ...);

        Button manageAlbumsBtn = createButton("Manage Albums", INPUT_BG);
        // TODO manageAlbumsBtn.setOnAction(e -> ...);

        Button manageTracksBtn = createButton("Manage Tracks", INPUT_BG);
        // TODO manageTracksBtn.setOnAction(e -> ...);

        Button statsBtn = createButton("View Statistics", INPUT_BG);
        // TODO statsBtn.setOnAction(e -> ...);

        Button allReviewsBtn = createButton("View All Reviews", WARNING_COLOR);
        allReviewsBtn.setOnAction(e -> showAllReviewsScreen());

        Button logoutBtn = createButton("Log Out", "#333345");
        logoutBtn.setOnAction(e -> showMainMenu());

        VBox menuBox = createCard();
        menuBox.getChildren().addAll(title, createSpacer(10),
                manageArtistsBtn, manageAlbumsBtn, manageTracksBtn,
                statsBtn, allReviewsBtn, logoutBtn);
        contentArea.getChildren().add(menuBox);
    }

    // ==================== Catalogue ====================

    private void showCatalogueMenu() {
        clearContent();
        Text title = createTitle("Catalogue");

        TextField searchField = createTextField("Search by track name...");
        Label statusLabel = createStatusLabel();
        VBox resultsBox = new VBox(5);

        Button searchBtn = createButton("Search Track", ACCENT_COLOR);
        searchBtn.setOnAction(e -> {
            String query = searchField.getText().trim();
            if (query.isEmpty()) {
                showStatus(statusLabel, "Please enter a track name.", false);
                return;
            }
            Track track = getTrack(query);
            resultsBox.getChildren().clear();
            if (track != null) {
                resultsBox.getChildren().add(createTrackCard(track));
            } else {
                showStatus(statusLabel, "Track not found.", false);
            }
        });

        Button showAllBtn = createButton("Show All Tracks", INPUT_BG);
        showAllBtn.setOnAction(e -> {
            resultsBox.getChildren().clear();
            if (tracks.isEmpty()) {
                showStatus(statusLabel, "No tracks in the library.", false);
            } else {
                for (Track t : tracks) {
                    resultsBox.getChildren().add(createTrackCard(t));
                }
            }
        });

        Button backBtn = createButton("Back", "#333345");
        backBtn.setOnAction(e -> {
            if (currentVisitor != null) showVisitorMenu();
            else if (currentUser != null) showSubscribedMenu();
            else showMainMenu();
        });

        VBox menuBox = createCard();
        menuBox.getChildren().addAll(title, createSpacer(10), searchField, searchBtn, showAllBtn, statusLabel, resultsBox, backBtn);
        contentArea.getChildren().add(menuBox);
    }

    private HBox createTrackCard(Track track) {
        HBox card = new HBox(10);
        card.setPadding(new Insets(10));
        card.setStyle("-fx-background-color: " + INPUT_BG + "; -fx-background-radius: 8;");

        VBox info = new VBox(3);
        Label name = new Label(track.getName());
        name.setStyle("-fx-text-fill: " + TEXT_COLOR + "; -fx-font-size: 14; -fx-font-weight: bold;");
        Label details = new Label("Artist: " + track.getArtist() + " | Album: " + track.getAlbum() +
                " | Duration: " + track.getDuration() + "s");
        details.setStyle("-fx-text-fill: " + TEXT_MUTED + "; -fx-font-size: 11;");

        // Note moyenne
        double avg = reviews.stream()
                .filter(r -> r.getTrackID() == track.getTrackID())
                .mapToInt(Review::getRating)
                .average().orElse(0);
        Label rating = new Label(avg > 0 ? String.format("%.1f/5 ★", avg) : "No ratings");
        rating.setStyle("-fx-text-fill: " + WARNING_COLOR + "; -fx-font-size: 11;");

        info.getChildren().addAll(name, details, rating);
        card.getChildren().add(info);
        HBox.setHgrow(info, Priority.ALWAYS);
        return card;
    }

    // ==================== Playlists ====================

    private void showCreatePlaylistScreen() {
        clearContent();
        Text title = createTitle("Create a Playlist");

        TextField nameField = createTextField("Playlist Name");
        TextField descField = createTextField("Description");
        CheckBox collabCheck = new CheckBox("Collaborative");
        collabCheck.setStyle("-fx-text-fill: " + TEXT_COLOR + ";");
        Label statusLabel = createStatusLabel();

        Button createBtn = createButton("Create", SUCCESS_COLOR);
        createBtn.setOnAction(e -> {
            String name = nameField.getText().trim();
            String desc = descField.getText().trim();
            if (name.isEmpty()) {
                showStatus(statusLabel, "Name is required.", false);
                return;
            }
            Subscribed sub = (Subscribed) currentUser;
            Playlist playlist = new Playlist(name, desc.isEmpty() ? "No description" : desc,
                    sub.getUserID(), collabCheck.isSelected());
            sub.addPlaylist(playlist);
            playlists.add(playlist);
            showStatus(statusLabel, "Playlist '" + name + "' created!", true);
            nameField.clear();
            descField.clear();
        });

        Button backBtn = createButton("Back", "#333345");
        backBtn.setOnAction(e -> showSubscribedMenu());

        VBox formBox = createCard();
        formBox.getChildren().addAll(title, createSpacer(10), nameField, descField, collabCheck, statusLabel, createBtn, backBtn);
        contentArea.getChildren().add(formBox);
    }

    private void showManagePlaylistScreen() {
        clearContent();
        Subscribed sub = (Subscribed) currentUser;
        Text title = createTitle("Your Playlists");

        VBox listBox = new VBox(10);
        if (sub.getPlaylists().isEmpty()) {
            listBox.getChildren().add(createSubtitle("No playlists yet."));
        } else {
            for (Playlist p : sub.getPlaylists()) {
                VBox card = createPlaylistCard(p);
                listBox.getChildren().add(card);
            }
        }

        Button backBtn = createButton("Back", "#333345");
        backBtn.setOnAction(e -> showSubscribedMenu());

        VBox wrapper = createCard();
        wrapper.getChildren().addAll(title, createSpacer(10), listBox, backBtn);
        contentArea.getChildren().add(wrapper);
    }

    private VBox createPlaylistCard(Playlist playlist) {
        VBox card = new VBox(5);
        card.setPadding(new Insets(12));
        card.setStyle("-fx-background-color: " + INPUT_BG + "; -fx-background-radius: 8;");

        Label name = new Label(playlist.getName() +
                (playlist.isCollaborative() ? " [Collaborative]" : ""));
        name.setStyle("-fx-text-fill: " + TEXT_COLOR + "; -fx-font-size: 14; -fx-font-weight: bold;");

        Label desc = new Label(playlist.getDescription());
        desc.setStyle("-fx-text-fill: " + TEXT_MUTED + "; -fx-font-size: 11;");

        Label info = new Label("Tracks: " + playlist.getTracks().size() +
                " | Contributors: " + playlist.getAuthor().size());
        info.setStyle("-fx-text-fill: " + TEXT_MUTED + "; -fx-font-size: 11;");

        VBox tracksList = new VBox(2);
        for (String t : playlist.getTracks()) {
            Label trackLabel = new Label("  • " + t);
            trackLabel.setStyle("-fx-text-fill: " + TEXT_COLOR + "; -fx-font-size: 11;");
            tracksList.getChildren().add(trackLabel);
        }

        card.getChildren().addAll(name, desc, info, tracksList);
        return card;
    }

    // ==================== Historique ====================

    private void showHistoryScreen() {
        clearContent();
        Subscribed sub = (Subscribed) currentUser;
        Text title = createTitle("Listening History");

        VBox listBox = new VBox(5);
        if (sub.getHistory().isEmpty()) {
            listBox.getChildren().add(createSubtitle("No history yet."));
        } else {
            for (int i = 0; i < sub.getHistory().size(); i++) {
                Label l = new Label((i + 1) + ". " + sub.getHistory().get(i).getName());
                l.setStyle("-fx-text-fill: " + TEXT_COLOR + "; -fx-font-size: 13;");
                listBox.getChildren().add(l);
            }
        }

        Button backBtn = createButton("Back", "#333345");
        backBtn.setOnAction(e -> showSubscribedMenu());

        VBox wrapper = createCard();
        wrapper.getChildren().addAll(title, createSpacer(10), listBox, backBtn);
        contentArea.getChildren().add(wrapper);
    }

    // ==================== Système de Notation ====================

    private void showReviewScreen() {
        clearContent();
        Text title = createTitle("Rate & Review a Track");

        TextField trackField = createTextField("Track Name");
        ComboBox<Integer> ratingBox = new ComboBox<>(FXCollections.observableArrayList(1, 2, 3, 4, 5));
        ratingBox.setPromptText("Rating (1-5)");
        ratingBox.setStyle("-fx-background-color: " + INPUT_BG + "; -fx-text-fill: " + TEXT_COLOR + ";");
        ratingBox.setMaxWidth(Double.MAX_VALUE);

        TextArea commentArea = new TextArea();
        commentArea.setPromptText("Your comment (optional)");
        commentArea.setPrefRowCount(3);
        commentArea.setMaxWidth(Double.MAX_VALUE);
        commentArea.setStyle("-fx-control-inner-background: " + INPUT_BG + "; -fx-text-fill: " + TEXT_COLOR + ";");

        Label statusLabel = createStatusLabel();

        Button submitBtn = createButton("Submit Review", SUCCESS_COLOR);
        submitBtn.setOnAction(e -> {
            String trackName = trackField.getText().trim();
            if (trackName.isEmpty()) {
                showStatus(statusLabel, "Enter a track name.", false);
                return;
            }
            Track track = getTrack(trackName);
            if (track == null) {
                showStatus(statusLabel, "Track not found.", false);
                return;
            }
            if (ratingBox.getValue() == null) {
                showStatus(statusLabel, "Select a rating.", false);
                return;
            }

            Subscribed sub = (Subscribed) currentUser;
            boolean alreadyReviewed = reviews.stream()
                    .anyMatch(r -> r.getTrackID() == track.getTrackID() && r.getAuthorID() == sub.getUserID());
            if (alreadyReviewed) {
                showStatus(statusLabel, "You already reviewed this track.", false);
                return;
            }

            Review review = new Review(track.getTrackID(), sub.getUserID(), sub.getPseudo(),
                    ratingBox.getValue(), commentArea.getText().trim());
            reviews.add(review);
            showStatus(statusLabel, "Review submitted! " + review.getStars(), true);
            trackField.clear();
            commentArea.clear();
            ratingBox.getSelectionModel().clearSelection();
        });

        Button backBtn = createButton("Back", "#333345");
        backBtn.setOnAction(e -> showSubscribedMenu());

        VBox formBox = createCard();
        formBox.getChildren().addAll(title, createSpacer(10), trackField, ratingBox, commentArea, statusLabel, submitBtn, backBtn);
        contentArea.getChildren().add(formBox);
    }

    private void showViewReviewsScreen() {
        clearContent();
        Text title = createTitle("View Reviews");

        TextField trackField = createTextField("Track Name");
        Label statusLabel = createStatusLabel();
        VBox reviewsBox = new VBox(8);

        Button searchBtn = createButton("Search Reviews", ACCENT_COLOR);
        searchBtn.setOnAction(e -> {
            String trackName = trackField.getText().trim();
            reviewsBox.getChildren().clear();
            if (trackName.isEmpty()) {
                showStatus(statusLabel, "Enter a track name.", false);
                return;
            }
            Track track = getTrack(trackName);
            if (track == null) {
                showStatus(statusLabel, "Track not found.", false);
                return;
            }
            ArrayList<Review> trackReviews = reviews.stream()
                    .filter(r -> r.getTrackID() == track.getTrackID())
                    .collect(Collectors.toCollection(ArrayList::new));

            if (trackReviews.isEmpty()) {
                showStatus(statusLabel, "No reviews for this track.", false);
            } else {
                double avg = trackReviews.stream().mapToInt(Review::getRating).average().orElse(0);
                Label avgLabel = new Label(String.format("Average: %.1f/5 (%d reviews)", avg, trackReviews.size()));
                avgLabel.setStyle("-fx-text-fill: " + WARNING_COLOR + "; -fx-font-size: 14; -fx-font-weight: bold;");
                reviewsBox.getChildren().add(avgLabel);

                for (Review r : trackReviews) {
                    reviewsBox.getChildren().add(createReviewCard(r));
                }
                statusLabel.setText("");
            }
        });

        Button backBtn = createButton("Back", "#333345");
        backBtn.setOnAction(e -> showSubscribedMenu());

        VBox wrapper = createCard();
        wrapper.getChildren().addAll(title, createSpacer(10), trackField, searchBtn, statusLabel, reviewsBox, backBtn);
        contentArea.getChildren().add(wrapper);
    }

    private void showAllReviewsScreen() {
        clearContent();
        Text title = createTitle("All Reviews");

        VBox reviewsBox = new VBox(8);
        if (reviews.isEmpty()) {
            reviewsBox.getChildren().add(createSubtitle("No reviews yet."));
        } else {
            for (Review r : reviews) {
                Track track = getTrack(r.getTrackID());
                String trackName = (track != null) ? track.getName() : "Unknown Track (ID: " + r.getTrackID() + ")";

                VBox card = new VBox(3);
                card.setPadding(new Insets(8));
                card.setStyle("-fx-background-color: " + INPUT_BG + "; -fx-background-radius: 6;");

                Label header = new Label("[" + r.getStars() + "] " + trackName + " — by " + r.getAuthorPseudo());
                header.setStyle("-fx-text-fill: " + WARNING_COLOR + "; -fx-font-size: 12; -fx-font-weight: bold;");

                card.getChildren().add(header);
                if (r.getComment() != null && !r.getComment().isBlank()) {
                    Label comment = new Label("\"" + r.getComment() + "\"");
                    comment.setStyle("-fx-text-fill: " + TEXT_MUTED + "; -fx-font-size: 11; -fx-font-style: italic;");
                    card.getChildren().add(comment);
                }
                reviewsBox.getChildren().add(card);
            }
        }

        Button backBtn = createButton("Back", "#333345");
        backBtn.setOnAction(e -> showAdminMenu());

        VBox wrapper = createCard();
        wrapper.getChildren().addAll(title, createSpacer(10), reviewsBox, backBtn);
        contentArea.getChildren().add(wrapper);
    }

    private VBox createReviewCard(Review review) {
        VBox card = new VBox(3);
        card.setPadding(new Insets(8));
        card.setStyle("-fx-background-color: " + INPUT_BG + "; -fx-background-radius: 6;");

        Label header = new Label("[" + review.getStars() + "] by " + review.getAuthorPseudo());
        header.setStyle("-fx-text-fill: " + TEXT_COLOR + "; -fx-font-size: 12; -fx-font-weight: bold;");
        card.getChildren().add(header);

        if (review.getComment() != null && !review.getComment().isBlank()) {
            Label comment = new Label("\"" + review.getComment() + "\"");
            comment.setStyle("-fx-text-fill: " + TEXT_MUTED + "; -fx-font-size: 11; -fx-font-style: italic;");
            card.getChildren().add(comment);
        }
        return card;
    }

    // ==================== Playlist Collaborative (GUI) ====================

    private void showCollaborativePlaylistMenu() {
        clearContent();
        Text title = createTitle("Collaborative Playlists");

        Button createBtn = createButton("Create Collaborative Playlist", ACCENT_COLOR);
        createBtn.setOnAction(e -> showCreateCollaborativePlaylistScreen());

        Button joinBtn = createButton("Join a Collaborative Playlist", INPUT_BG);
        joinBtn.setOnAction(e -> showJoinCollaborativePlaylistScreen());

        Button addTrackBtn = createButton("Add Track to Collab Playlist", INPUT_BG);
        addTrackBtn.setOnAction(e -> showAddTrackToCollabScreen());

        Button viewBtn = createButton("View All Collaborative Playlists", INPUT_BG);
        viewBtn.setOnAction(e -> showViewCollaborativePlaylists());

        Button leaveBtn = createButton("Leave a Collaborative Playlist", "#333345");
        leaveBtn.setOnAction(e -> showLeaveCollabScreen());

        Button backBtn = createButton("Back", "#333345");
        backBtn.setOnAction(e -> showSubscribedMenu());

        VBox menuBox = createCard();
        menuBox.getChildren().addAll(title, createSpacer(10),
                createBtn, joinBtn, addTrackBtn, viewBtn, leaveBtn, backBtn);
        contentArea.getChildren().add(menuBox);
    }

    private void showCreateCollaborativePlaylistScreen() {
        clearContent();
        Text title = createTitle("New Collaborative Playlist");

        TextField nameField = createTextField("Name");
        TextField descField = createTextField("Description");
        Label statusLabel = createStatusLabel();

        Button createBtn = createButton("Create", SUCCESS_COLOR);
        createBtn.setOnAction(e -> {
            String name = nameField.getText().trim();
            if (name.isEmpty()) {
                showStatus(statusLabel, "Name is required.", false);
                return;
            }
            Subscribed sub = (Subscribed) currentUser;
            String desc = descField.getText().trim();
            Playlist playlist = new Playlist(name, desc.isEmpty() ? "Collaborative playlist" : desc,
                    sub.getUserID(), true);
            sub.addPlaylist(playlist);
            playlists.add(playlist);
            showStatus(statusLabel, "Collaborative playlist '" + name + "' created!", true);
            nameField.clear();
            descField.clear();
        });

        Button backBtn = createButton("Back", "#333345");
        backBtn.setOnAction(e -> showCollaborativePlaylistMenu());

        VBox formBox = createCard();
        formBox.getChildren().addAll(title, createSpacer(10), nameField, descField, statusLabel, createBtn, backBtn);
        contentArea.getChildren().add(formBox);
    }

    private void showJoinCollaborativePlaylistScreen() {
        clearContent();
        Subscribed sub = (Subscribed) currentUser;
        Text title = createTitle("Join a Collaborative Playlist");

        ArrayList<Playlist> available = playlists.stream()
                .filter(p -> p.isCollaborative() && !p.isAuthor(sub.getUserID()))
                .collect(Collectors.toCollection(ArrayList::new));

        VBox listBox = new VBox(8);
        Label statusLabel = createStatusLabel();

        if (available.isEmpty()) {
            listBox.getChildren().add(createSubtitle("No collaborative playlists to join."));
        } else {
            for (Playlist p : available) {
                HBox row = new HBox(10);
                row.setAlignment(Pos.CENTER_LEFT);
                row.setPadding(new Insets(8));
                row.setStyle("-fx-background-color: " + INPUT_BG + "; -fx-background-radius: 6;");

                Label label = new Label(p.getName() + " (" + p.getTracks().size() + " tracks)");
                label.setStyle("-fx-text-fill: " + TEXT_COLOR + ";");

                Button joinBtn = new Button("Join");
                joinBtn.setStyle("-fx-background-color: " + SUCCESS_COLOR + "; -fx-text-fill: white; -fx-background-radius: 6; -fx-cursor: hand;");
                joinBtn.setOnAction(e -> {
                    p.addAuthor(sub.getUserID());
                    sub.addPlaylist(p);
                    showStatus(statusLabel, "Joined '" + p.getName() + "'!", true);
                    row.setDisable(true);
                });

                row.getChildren().addAll(label, joinBtn);
                HBox.setHgrow(label, Priority.ALWAYS);
                listBox.getChildren().add(row);
            }
        }

        Button backBtn = createButton("Back", "#333345");
        backBtn.setOnAction(e -> showCollaborativePlaylistMenu());

        VBox wrapper = createCard();
        wrapper.getChildren().addAll(title, createSpacer(10), listBox, statusLabel, backBtn);
        contentArea.getChildren().add(wrapper);
    }

    private void showAddTrackToCollabScreen() {
        clearContent();
        Subscribed sub = (Subscribed) currentUser;
        Text title = createTitle("Add Track to Collab Playlist");

        ArrayList<Playlist> myCollab = sub.getPlaylists().stream()
                .filter(Playlist::isCollaborative)
                .collect(Collectors.toCollection(ArrayList::new));

        Label statusLabel = createStatusLabel();

        if (myCollab.isEmpty()) {
            VBox wrapper = createCard();
            wrapper.getChildren().addAll(title, createSubtitle("You are not part of any collaborative playlist."));
            Button backBtn = createButton("Back", "#333345");
            backBtn.setOnAction(e -> showCollaborativePlaylistMenu());
            wrapper.getChildren().add(backBtn);
            contentArea.getChildren().add(wrapper);
            return;
        }

        ComboBox<String> playlistBox = new ComboBox<>();
        for (Playlist p : myCollab) playlistBox.getItems().add(p.getName());
        playlistBox.setPromptText("Select Playlist");
        playlistBox.setMaxWidth(Double.MAX_VALUE);
        playlistBox.setStyle("-fx-background-color: " + INPUT_BG + ";");

        TextField trackField = createTextField("Track Name");

        Button addBtn = createButton("Add Track", SUCCESS_COLOR);
        addBtn.setOnAction(e -> {
            if (playlistBox.getValue() == null) {
                showStatus(statusLabel, "Select a playlist.", false);
                return;
            }
            String trackName = trackField.getText().trim();
            Track track = getTrack(trackName);
            if (track == null) {
                showStatus(statusLabel, "Track not found.", false);
                return;
            }
            Playlist selected = myCollab.stream()
                    .filter(p -> p.getName().equals(playlistBox.getValue()))
                    .findFirst().orElse(null);
            if (selected != null) {
                selected.addTrack(track.getName(), sub.getUserID());
                showStatus(statusLabel, "Track '" + track.getName() + "' added!", true);
                trackField.clear();
            }
        });

        Button backBtn = createButton("Back", "#333345");
        backBtn.setOnAction(e -> showCollaborativePlaylistMenu());

        VBox formBox = createCard();
        formBox.getChildren().addAll(title, createSpacer(10), playlistBox, trackField, statusLabel, addBtn, backBtn);
        contentArea.getChildren().add(formBox);
    }

    private void showViewCollaborativePlaylists() {
        clearContent();
        Text title = createTitle("All Collaborative Playlists");

        ArrayList<Playlist> collabPlaylists = playlists.stream()
                .filter(Playlist::isCollaborative)
                .collect(Collectors.toCollection(ArrayList::new));

        VBox listBox = new VBox(10);
        if (collabPlaylists.isEmpty()) {
            listBox.getChildren().add(createSubtitle("No collaborative playlists yet."));
        } else {
            for (Playlist p : collabPlaylists) {
                listBox.getChildren().add(createPlaylistCard(p));
            }
        }

        Button backBtn = createButton("Back", "#333345");
        backBtn.setOnAction(e -> showCollaborativePlaylistMenu());

        VBox wrapper = createCard();
        wrapper.getChildren().addAll(title, createSpacer(10), listBox, backBtn);
        contentArea.getChildren().add(wrapper);
    }

    private void showLeaveCollabScreen() {
        clearContent();
        Subscribed sub = (Subscribed) currentUser;
        Text title = createTitle("Leave a Collaborative Playlist");

        ArrayList<Playlist> myCollab = sub.getPlaylists().stream()
                .filter(Playlist::isCollaborative)
                .collect(Collectors.toCollection(ArrayList::new));

        Label statusLabel = createStatusLabel();
        VBox listBox = new VBox(8);

        if (myCollab.isEmpty()) {
            listBox.getChildren().add(createSubtitle("You are not part of any collaborative playlist."));
        } else {
            for (Playlist p : myCollab) {
                HBox row = new HBox(10);
                row.setAlignment(Pos.CENTER_LEFT);
                row.setPadding(new Insets(8));
                row.setStyle("-fx-background-color: " + INPUT_BG + "; -fx-background-radius: 6;");

                Label label = new Label(p.getName());
                label.setStyle("-fx-text-fill: " + TEXT_COLOR + ";");

                Button leaveBtn = new Button("Leave");
                leaveBtn.setStyle("-fx-background-color: " + ACCENT_COLOR + "; -fx-text-fill: white; -fx-background-radius: 6; -fx-cursor: hand;");
                leaveBtn.setOnAction(e -> {
                    p.removeAuthor(sub.getUserID());
                    sub.getPlaylists().remove(p);
                    showStatus(statusLabel, "Left '" + p.getName() + "'.", true);
                    row.setDisable(true);
                });

                row.getChildren().addAll(label, leaveBtn);
                HBox.setHgrow(label, Priority.ALWAYS);
                listBox.getChildren().add(row);
            }
        }

        Button backBtn = createButton("Back", "#333345");
        backBtn.setOnAction(e -> showCollaborativePlaylistMenu());

        VBox wrapper = createCard();
        wrapper.getChildren().addAll(title, createSpacer(10), listBox, statusLabel, backBtn);
        contentArea.getChildren().add(wrapper);
    }

    // ==================== Mêmes méthodes de recherche que Software ====================

    public Track getTrack(int trackNumber) {
        for (Track track : tracks) {
            if (track.getTrackID() == trackNumber) return track;
        }
        return null;
    }

    public Track getTrack(String trackName) {
        for (Track track : tracks) {
            if (track.getName().equalsIgnoreCase(trackName)) return track;
        }
        return null;
    }

    public Albums getAlbum(int albumNumber) {
        for (Albums album : albums) {
            if (album.getAlbumID() == albumNumber) return album;
        }
        return null;
    }

    public Albums getAlbum(String albumName) {
        for (Albums album : albums) {
            if (album.getName().equalsIgnoreCase(albumName)) return album;
        }
        return null;
    }

    public Group getGroup(int groupNumber) {
        for (Group group : groups) {
            if (group.getGroupID() == groupNumber) return group;
        }
        return null;
    }

    public Group getGroup(String groupName) {
        for (Group group : groups) {
            if (group.getName().equalsIgnoreCase(groupName)) return group;
        }
        return null;
    }

    public Solo getSolo(int soloID) {
        for (Solo solo : solos) {
            if (solo.getSoloID() == soloID) return solo;
        }
        return null;
    }

    public Solo getSolo(String soloName) {
        for (Solo solo : solos) {
            if (solo.getName().equalsIgnoreCase(soloName)) return solo;
        }
        return null;
    }

    // ==================== Getters ====================

    public File getDirectory() {
        return this.directory;
    }

    public ArrayList<User> getUsers() {
        return users;
    }

    public ArrayList<Albums> getAlbums() {
        return albums;
    }

    public ArrayList<Track> getTracks() {
        return tracks;
    }

    public ArrayList<Playlist> getPlaylists() {
        return playlists;
    }

    public ArrayList<Group> getGroups() {
        return groups;
    }

    public ArrayList<Solo> getSolos() {
        return solos;
    }

    public ArrayList<Review> getReviews() {
        return reviews;
    }

    public Serializer getSerializer() {
        return serializer;
    }

    public FileManager getFileManager() {
        return fileManager;
    }

    public HashMap<String, String> getFiles() {
        return files;
    }

    // ==================== Init & Save (identique à Software) ====================

    private void initFile() {
        files.put("Subscribed", "user/Subscribed/");
        files.put("Administrator", "user/Administrator/");
        files.put("Tracks", "song/Tracks/");
        files.put("Albums", "song/Albums/");
        files.put("Playlist", "song/Playlist/");
        files.put("Solo", "artist/Solo/");
        files.put("Group", "artist/Group/");
        files.put("Reviews", "song/Reviews/");

        files.forEach((key, value) -> {
            if (!new File(this.getDirectory(), value).exists()) {
                new File(this.getDirectory(), value).mkdirs();
            }
        });
    }

    private void saveFile() {
        users.forEach(user -> {
            if (user instanceof Subscribed) {
                Subscribed subscribed = (Subscribed) user;
                fileManager.getJsonManager().save(
                        new File(this.getDirectory(), files.get("Subscribed") + subscribed.getPseudo() + ".json"),
                        serializer.getSubscribedSerializer().serialize(subscribed));
            } else if (user instanceof Administrator) {
                Administrator administrator = (Administrator) user;
                fileManager.getJsonManager().save(
                        new File(this.getDirectory(), files.get("Administrator") + administrator.getPseudo() + ".json"),
                        serializer.getAdministratorSerializer().serialize(administrator));
            }
        });

        playlists.forEach(playlist -> {
            fileManager.getJsonManager().save(
                    new File(this.getDirectory(), files.get("Playlist") + playlist.getName() + ".json"),
                    serializer.getPlaylistSerializer().serialize(playlist));
        });
        groups.forEach(group -> {
            fileManager.getJsonManager().save(
                    new File(this.getDirectory(), files.get("Group") + group.getName() + ".json"),
                    serializer.getGroupSerializer().serialize(group));
        });
        solos.forEach(solo -> {
            fileManager.getJsonManager().save(
                    new File(this.getDirectory(), files.get("Solo") + solo.getName() + ".json"),
                    serializer.getSoloSerializer().serialize(solo));
        });
        albums.forEach(album -> {
            fileManager.getJsonManager().save(
                    new File(this.getDirectory(), files.get("Albums") + album.getName() + ".json"),
                    serializer.getAlbumsSerializer().serialize(album));
        });
        tracks.forEach(track -> {
            fileManager.getJsonManager().save(
                    new File(this.getDirectory(), files.get("Tracks") + track.getName() + ".json"),
                    serializer.getTrackSerializer().serialize(track));
        });
        reviews.forEach(review -> {
            fileManager.getJsonManager().save(
                    new File(this.getDirectory(), files.get("Reviews") + review.getId() + ".json"),
                    serializer.getReviewSerializer().serialize(review));
        });
    }

    // ==================== Utilitaires UI ====================

    private void clearContent() {
        contentArea.getChildren().clear();
    }

    private void updateHeader(String userName) {
        HBox header = new HBox();
        header.setPadding(new Insets(15, 25, 15, 25));
        header.setAlignment(Pos.CENTER_LEFT);
        header.setStyle("-fx-background-color: " + CARD_COLOR + "; -fx-border-color: " + ACCENT_COLOR + "; -fx-border-width: 0 0 2 0;");

        Label appName = new Label("Raspik");
        appName.setStyle("-fx-text-fill: " + ACCENT_COLOR + "; -fx-font-size: 20; -fx-font-weight: bold;");

        Region spacer = new Region();
        HBox.setHgrow(spacer, Priority.ALWAYS);

        header.getChildren().add(appName);
        header.getChildren().add(spacer);

        if (userName != null) {
            Label userLabel = new Label("Logged in as: " + userName);
            userLabel.setStyle("-fx-text-fill: " + TEXT_MUTED + "; -fx-font-size: 12;");
            header.getChildren().add(userLabel);
        }

        rootPane.setTop(header);
    }

    private Text createTitle(String text) {
        Text t = new Text(text);
        t.setFont(Font.font("System", FontWeight.BOLD, 26));
        t.setFill(Color.web(TEXT_COLOR));
        return t;
    }

    private Text createSubtitle(String text) {
        Text t = new Text(text);
        t.setFont(Font.font("System", FontWeight.NORMAL, 14));
        t.setFill(Color.web(TEXT_MUTED));
        return t;
    }

    private Button createButton(String text, String bgColor) {
        Button btn = new Button(text);
        btn.setMaxWidth(Double.MAX_VALUE);
        btn.setPrefHeight(40);
        btn.setStyle("-fx-background-color: " + bgColor + "; -fx-text-fill: white; " +
                "-fx-font-size: 14; -fx-background-radius: 8; -fx-cursor: hand; -fx-font-weight: bold;");
        btn.setOnMouseEntered(e -> btn.setStyle("-fx-background-color: " + bgColor + "; -fx-text-fill: white; " +
                "-fx-font-size: 14; -fx-background-radius: 8; -fx-cursor: hand; -fx-font-weight: bold; -fx-opacity: 0.85;"));
        btn.setOnMouseExited(e -> btn.setStyle("-fx-background-color: " + bgColor + "; -fx-text-fill: white; " +
                "-fx-font-size: 14; -fx-background-radius: 8; -fx-cursor: hand; -fx-font-weight: bold;"));
        return btn;
    }

    private TextField createTextField(String prompt) {
        TextField field = new TextField();
        field.setPromptText(prompt);
        field.setMaxWidth(Double.MAX_VALUE);
        field.setPrefHeight(38);
        field.setStyle("-fx-background-color: " + INPUT_BG + "; -fx-text-fill: " + TEXT_COLOR + "; " +
                "-fx-prompt-text-fill: " + TEXT_MUTED + "; -fx-background-radius: 6; -fx-font-size: 13;");
        return field;
    }

    private PasswordField createPasswordField(String prompt) {
        PasswordField field = new PasswordField();
        field.setPromptText(prompt);
        field.setMaxWidth(Double.MAX_VALUE);
        field.setPrefHeight(38);
        field.setStyle("-fx-background-color: " + INPUT_BG + "; -fx-text-fill: " + TEXT_COLOR + "; " +
                "-fx-prompt-text-fill: " + TEXT_MUTED + "; -fx-background-radius: 6; -fx-font-size: 13;");
        return field;
    }

    private Label createStatusLabel() {
        Label label = new Label();
        label.setStyle("-fx-font-size: 12;");
        label.setMaxWidth(Double.MAX_VALUE);
        return label;
    }

    private void showStatus(Label label, String message, boolean success) {
        label.setText(message);
        label.setStyle("-fx-text-fill: " + (success ? SUCCESS_COLOR : ACCENT_COLOR) + "; -fx-font-size: 12;");
    }

    private VBox createCard() {
        VBox card = new VBox(10);
        card.setPadding(new Insets(25));
        card.setMaxWidth(500);
        card.setAlignment(Pos.CENTER);
        card.setStyle("-fx-background-color: " + CARD_COLOR + "; -fx-background-radius: 12;");
        return card;
    }

    private Region createSpacer(double height) {
        Region spacer = new Region();
        spacer.setMinHeight(height);
        return spacer;
    }
}
