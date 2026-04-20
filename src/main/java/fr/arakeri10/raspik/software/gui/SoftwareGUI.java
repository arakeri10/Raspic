package fr.arakeri10.raspik.software.gui;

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

import javafx.animation.KeyFrame;
import javafx.animation.KeyValue;
import javafx.animation.Timeline;
import javafx.application.Application;
import javafx.application.Platform;
import javafx.collections.FXCollections;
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
import javafx.util.Duration;

import java.io.File;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.stream.Collectors;

public class SoftwareGUI extends Application {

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

    private Stage primaryStage;
    private BorderPane rootPane;
    private VBox contentArea;

    private static final String BG = "#1a1a2e";
    private static final String CARD = "#16213e";
    private static final String ACCENT = "#e94560";
    private static final String TXT = "#eaeaea";
    private static final String MUTED = "#a0a0b0";
    private static final String INPUT = "#0f3460";
    private static final String OK = "#2ed573";
    private static final String WARN = "#ffa502";

    public SoftwareGUI() {
        users = new ArrayList<>(); albums = new ArrayList<>(); tracks = new ArrayList<>();
        playlists = new ArrayList<>(); groups = new ArrayList<>(); solos = new ArrayList<>();
        reviews = new ArrayList<>();
        initFile(); loadFile();
        if (users.isEmpty()) {
            users.add(new Administrator("toto@tata.com", "toto"));
            users.add(new Subscribed("titi@tata.com", "toto"));
        }
        if (tracks.isEmpty()) {
            Solo a1 = new Solo("Artist 1", "Desc 1"), a2 = new Solo("Artist 2", "Desc 2"), a3 = new Solo("Artist 3", "Desc 3");
            solos.add(a1); solos.add(a2); solos.add(a3);
            Group g1 = new Group("Group 1", "Desc G1"); g1.addMember(a2); g1.addMember(a3); groups.add(g1);
            Track t1 = new Track("Track 1", 10, "Artist 1"), t2 = new Track("Track 2", 5, "Artist 2"),
                    t3 = new Track("Track 3", 8, "Artist 3"), t4 = new Track("Track 4", 7, "Artist 1");
            tracks.add(t1); tracks.add(t2); tracks.add(t3); tracks.add(t4);
            Albums al1 = new Albums("Album 1", "First album", a1); al1.addTrack(t1.getName()); al1.addTrack(t4.getName()); a1.getAlbums().add(al1);
            Albums al2 = new Albums("Album 2", "Group album", g1); al2.addTrack(t2.getName()); al2.addTrack(t3.getName());
            albums.add(al1); albums.add(al2);
        }
    }

    @Override
    public void start(Stage stage) {
        this.primaryStage = stage;
        stage.setTitle("Raspik");
        stage.setMinWidth(900); stage.setMinHeight(650);
        rootPane = new BorderPane();
        rootPane.setStyle("-fx-background-color:" + BG + ";");
        contentArea = new VBox(15);
        contentArea.setPadding(new Insets(30)); contentArea.setAlignment(Pos.TOP_CENTER);
        ScrollPane sp = new ScrollPane(contentArea);
        sp.setFitToWidth(true); sp.setStyle("-fx-background:" + BG + ";-fx-background-color:" + BG + ";");
        rootPane.setCenter(sp);
        stage.setScene(new Scene(rootPane, 900, 650));
        stage.setOnCloseRequest(e -> { saveFile(); Platform.exit(); });
        stage.show();
        showMainMenu();
    }

    // ==================== Main ====================
    private void showMainMenu() {
        clear(); currentUser = null; currentVisitor = null; header(null);
        VBox box = card();
        box.getChildren().addAll(title("Raspik"), sub("Your Personal Music Manager"), spacer(20));
        Button b1 = btn("Login", ACCENT); b1.setOnAction(e -> showLoginMenu());
        Button b2 = btn("Create Account", INPUT); b2.setOnAction(e -> showCreateAccount());
        Button b3 = btn("Visitor", INPUT); b3.setOnAction(e -> { currentVisitor = new Visitor(); showVisitorMenu(); });
        Button b4 = btn("Exit", "#333345"); b4.setOnAction(e -> { saveFile(); Platform.exit(); });
        box.getChildren().addAll(b1, b2, b3, b4);
        contentArea.getChildren().add(box);
    }

    private void showLoginMenu() {
        clear(); VBox box = card();
        box.getChildren().addAll(title("Login"), spacer(10));
        Button ba = btn("Admin Login", ACCENT); ba.setOnAction(e -> showLoginForm(true));
        Button bs = btn("Subscriber Login", INPUT); bs.setOnAction(e -> showLoginForm(false));
        Button bb = btn("Back", "#333345"); bb.setOnAction(e -> showMainMenu());
        box.getChildren().addAll(ba, bs, bb); contentArea.getChildren().add(box);
    }

    private void showLoginForm(boolean admin) {
        clear(); VBox box = card();
        box.getChildren().addAll(title(admin ? "Admin Login" : "Subscriber Login"), spacer(10));
        TextField ef = tf("Email"); PasswordField pf = pf("Password"); Label st = stLbl();
        Button lb = btn("Login", ACCENT); lb.setOnAction(e -> {
            if (!User.isValidEmail(ef.getText().trim())) { st(st, "Invalid email.", false); return; }
            if (admin) { currentUser = Administrator.login(users, ef.getText().trim(), pf.getText()); if (currentUser != null) showAdminMenu(); else st(st, "Not found.", false); }
            else { currentUser = Subscribed.login(users, ef.getText().trim(), pf.getText()); if (currentUser != null) showSubscribedMenu(); else st(st, "Not found.", false); }
        });
        Button bb = btn("Back", "#333345"); bb.setOnAction(e -> showLoginMenu());
        box.getChildren().addAll(ef, pf, st, lb, bb); contentArea.getChildren().add(box);
    }

    private void showCreateAccount() {
        clear(); VBox box = card();
        box.getChildren().addAll(title("Create Account"), spacer(10));
        TextField fn = tf("First Name"), ln = tf("Last Name"), em = tf("Email"), ps = tf("Pseudo");
        PasswordField pw = pf("Password"); Label st = stLbl();
        Button cb = btn("Create", OK); cb.setOnAction(e -> {
            if (fn.getText().isBlank() || ln.getText().isBlank() || ps.getText().isBlank() || pw.getText().isBlank()) { st(st, "All fields required.", false); return; }
            if (!User.isValidEmail(em.getText().trim())) { st(st, "Invalid email.", false); return; }
            currentUser = new Subscribed(fn.getText().trim(), ln.getText().trim(), em.getText().trim(), ps.getText().trim(), pw.getText());
            users.add(currentUser); showSubscribedMenu();
        });
        Button bb = btn("Back", "#333345"); bb.setOnAction(e -> showMainMenu());
        box.getChildren().addAll(fn, ln, em, ps, pw, st, cb, bb); contentArea.getChildren().add(box);
    }

    // ==================== Visitor ====================
    private void showVisitorMenu() {
        clear(); header("Visitor"); VBox box = card();
        box.getChildren().addAll(title("Visitor Mode"), sub("Listens remaining: " + currentVisitor.getListenRemaining()), spacer(10));
        Button bc = btn("Browse & Listen", ACCENT); bc.setOnAction(e -> showCatalogue());
        Button bb = btn("Back", "#333345"); bb.setOnAction(e -> showMainMenu());
        box.getChildren().addAll(bc, bb); contentArea.getChildren().add(box);
    }

    // ==================== Subscribed ====================
    private void showSubscribedMenu() {
        clear(); header(currentUser.getFirstName()); VBox box = card();
        box.getChildren().addAll(title("Welcome, " + currentUser.getFirstName() + "!"), spacer(10));
        Button b1 = btn("Browse & Listen", ACCENT); b1.setOnAction(e -> showCatalogue());
        Button b2 = btn("Create Playlist", INPUT); b2.setOnAction(e -> showCreatePlaylist());
        Button b3 = btn("Manage Playlists", INPUT); b3.setOnAction(e -> showManagePlaylists());
        Button b4 = btn("History", INPUT); b4.setOnAction(e -> showHistory());
        Button b5 = btn("Rate a Track", WARN); b5.setOnAction(e -> showReviewScreen());
        Button b6 = btn("View Reviews", INPUT); b6.setOnAction(e -> showViewReviews());
        Button b7 = btn("Collaborative Playlists", ACCENT); b7.setOnAction(e -> showCollabMenu());
        Button b8 = btn("Log Out", "#333345"); b8.setOnAction(e -> showMainMenu());
        box.getChildren().addAll(b1, b2, b3, b4, b5, b6, b7, b8); contentArea.getChildren().add(box);
    }

    // ==================== Admin ====================
    private void showAdminMenu() {
        clear(); header("Admin"); VBox box = card();
        box.getChildren().addAll(title("Admin Panel"), spacer(10));
        Button b1 = btn("Manage Artists", INPUT); b1.setOnAction(e -> showAdminArtists());
        Button b2 = btn("Manage Groups", INPUT); b2.setOnAction(e -> showAdminGroups());
        Button b3 = btn("Manage Albums", INPUT); b3.setOnAction(e -> showAdminAlbums());
        Button b4 = btn("Manage Tracks", INPUT); b4.setOnAction(e -> showAdminTracks());
        Button b5 = btn("Statistics", INPUT); b5.setOnAction(e -> showStats());
        Button b6 = btn("All Reviews", WARN); b6.setOnAction(e -> showAllReviews());
        Button b7 = btn("Log Out", "#333345"); b7.setOnAction(e -> showMainMenu());
        box.getChildren().addAll(b1, b2, b3, b4, b5, b6, b7); contentArea.getChildren().add(box);
    }

    private void showAdminArtists() {
        clear(); VBox box = card(); box.getChildren().addAll(title("Manage Artists"), spacer(10));
        VBox list = new VBox(5);
        for (Solo s : solos) { Label l = lbl(s.getName() + " — " + s.getDescription()); list.getChildren().add(l); }
        if (solos.isEmpty()) list.getChildren().add(sub("No artists."));
        TextField nf = tf("Name"), df = tf("Description"); Label st = stLbl();
        Button ab = btn("Add Artist", OK); ab.setOnAction(e -> {
            if (nf.getText().isBlank()) { st(st, "Name required.", false); return; }
            solos.add(new Solo(nf.getText().trim(), df.getText().isBlank() ? "No desc" : df.getText().trim()));
            st(st, "Added!", true); nf.clear(); df.clear(); showAdminArtists();
        });
        Button bb = btn("Back", "#333345"); bb.setOnAction(e -> showAdminMenu());
        box.getChildren().addAll(list, spacer(10), nf, df, st, ab, bb); contentArea.getChildren().add(box);
    }

    private void showAdminGroups() {
        clear(); VBox box = card(); box.getChildren().addAll(title("Manage Groups"), spacer(10));
        VBox list = new VBox(5);
        for (Group g : groups) {
            String members = g.getMembers().stream().map(Solo::getName).collect(Collectors.joining(", "));
            list.getChildren().add(lbl(g.getName() + " [" + members + "]"));
        }
        if (groups.isEmpty()) list.getChildren().add(sub("No groups."));
        TextField nf = tf("Group Name"), df = tf("Description"); Label st = stLbl();
        Button ab = btn("Create Group", OK); ab.setOnAction(e -> {
            if (nf.getText().isBlank()) { st(st, "Name required.", false); return; }
            groups.add(new Group(nf.getText().trim(), df.getText().isBlank() ? "No desc" : df.getText().trim()));
            st(st, "Created!", true); showAdminGroups();
        });
        TextField gf = tf("Group to add member to"), af = tf("Artist name to add");
        Button amb = btn("Add Member", INPUT); amb.setOnAction(e -> {
            Group g = getGroup(gf.getText().trim()); Solo s = getSolo(af.getText().trim());
            if (g == null) st(st, "Group not found.", false);
            else if (s == null) st(st, "Artist not found.", false);
            else { g.addMember(s); st(st, "Added!", true); showAdminGroups(); }
        });
        Button bb = btn("Back", "#333345"); bb.setOnAction(e -> showAdminMenu());
        box.getChildren().addAll(list, spacer(10), nf, df, ab, spacer(5), gf, af, amb, st, bb); contentArea.getChildren().add(box);
    }

    private void showAdminAlbums() {
        clear(); VBox box = card(); box.getChildren().addAll(title("Manage Albums"), spacer(10));
        VBox list = new VBox(5);
        for (Albums a : albums) list.getChildren().add(lbl(a.getName() + " — " + (a.getArtist() != null ? a.getArtist().getName() : a.getGroup() != null ? a.getGroup().getName() : "?")));
        if (albums.isEmpty()) list.getChildren().add(sub("No albums."));
        TextField nf = tf("Album Name"), df = tf("Description"), artf = tf("Artist or Group name"); Label st = stLbl();
        Button ab = btn("Create Album", OK); ab.setOnAction(e -> {
            String n = nf.getText().trim(), d = df.getText().trim(), art = artf.getText().trim();
            if (n.isBlank()) { st(st, "Name required.", false); return; }
            Solo solo = getSolo(art); Group group = getGroup(art);
            if (solo != null) { Albums al = new Albums(n, d, solo); albums.add(al); solo.getAlbums().add(al); st(st, "Created (solo)!", true); }
            else if (group != null) { albums.add(new Albums(n, d, group)); st(st, "Created (group)!", true); }
            else { st(st, "Artist/group not found.", false); return; }
            showAdminAlbums();
        });
        TextField alnf = tf("Album to add track to"), trnf = tf("Track name");
        Button atb = btn("Add Track to Album", INPUT); atb.setOnAction(e -> {
            Albums al = getAlbum(alnf.getText().trim()); Track t = getTrack(trnf.getText().trim());
            if (al == null) st(st, "Album not found.", false);
            else if (t == null) st(st, "Track not found.", false);
            else { al.addTrack(t.getName()); st(st, "Added!", true); }
        });
        Button bb = btn("Back", "#333345"); bb.setOnAction(e -> showAdminMenu());
        box.getChildren().addAll(list, spacer(10), nf, df, artf, ab, spacer(5), alnf, trnf, atb, st, bb); contentArea.getChildren().add(box);
    }

    private void showAdminTracks() {
        clear(); VBox box = card(); box.getChildren().addAll(title("Manage Tracks"), spacer(10));
        VBox list = new VBox(5);
        for (Track t : tracks) list.getChildren().add(lbl("[" + t.getTrackID() + "] " + t.getName() + " — " + t.getArtist() + " (" + fmtDur(t.getDuration()) + ")"));
        if (tracks.isEmpty()) list.getChildren().add(sub("No tracks."));
        TextField nf = tf("Track Name"), durf = tf("Duration (seconds)"), artf = tf("Artist name"); Label st = stLbl();
        Button ab = btn("Add Track", OK); ab.setOnAction(e -> {
            try {
                int dur = Integer.parseInt(durf.getText().trim());
                if (nf.getText().isBlank() || dur <= 0) throw new Exception();
                tracks.add(new Track(nf.getText().trim(), dur, artf.getText().isBlank() ? "Unknown" : artf.getText().trim()));
                st(st, "Added!", true); showAdminTracks();
            } catch (Exception ex) { st(st, "Invalid input.", false); }
        });
        TextField rmf = tf("Track name to remove");
        Button rb = btn("Remove Track", ACCENT); rb.setOnAction(e -> {
            Track t = getTrack(rmf.getText().trim());
            if (t != null) { tracks.remove(t); st(st, "Removed!", true); showAdminTracks(); }
            else st(st, "Not found.", false);
        });
        Button bb = btn("Back", "#333345"); bb.setOnAction(e -> showAdminMenu());
        box.getChildren().addAll(list, spacer(10), nf, durf, artf, ab, spacer(5), rmf, rb, st, bb); contentArea.getChildren().add(box);
    }

    private void showStats() {
        clear(); VBox box = card();
        box.getChildren().addAll(title("Statistics"), spacer(10),
                lbl("Users: " + users.size()), lbl("Tracks: " + tracks.size()), lbl("Albums: " + albums.size()),
                lbl("Artists: " + solos.size()), lbl("Groups: " + groups.size()), lbl("Playlists: " + playlists.size()),
                lbl("Reviews: " + reviews.size()), spacer(10));
        Button bb = btn("Back", "#333345"); bb.setOnAction(e -> showAdminMenu());
        box.getChildren().add(bb); contentArea.getChildren().add(box);
    }

    // ==================== Catalogue unifié ====================
    private void showCatalogue() {
        clear(); VBox box = card();
        box.getChildren().addAll(title("Catalogue"), spacer(10));
        if (currentVisitor != null)
            box.getChildren().add(sub("Visitor — " + currentVisitor.getListenRemaining() + " listens remaining"));

        TextField sf = tf("Search track name..."); Label st = stLbl(); VBox res = new VBox(5);
        Button sb = btn("Search Track", ACCENT); sb.setOnAction(e -> {
            Track t = getTrack(sf.getText().trim()); res.getChildren().clear();
            if (t != null) res.getChildren().add(trackCard(t)); else st(st, "Not found.", false);
        });
        Button allT = btn("All Tracks", INPUT); allT.setOnAction(e -> { res.getChildren().clear(); for (Track t : tracks) res.getChildren().add(trackCard(t)); });
        Button alb = btn("Browse Albums", INPUT); alb.setOnAction(e -> showBrowseAlbums());
        Button art = btn("Browse Artists", INPUT); art.setOnAction(e -> showBrowseArtists());
        Button grp = btn("Browse Groups", INPUT); grp.setOnAction(e -> showBrowseGroups());
        Button bb = btn("Back", "#333345"); bb.setOnAction(e -> goBackFromCatalogue());
        box.getChildren().addAll(sf, sb, allT, alb, art, grp, st, res, bb); contentArea.getChildren().add(box);
    }

    private void goBackFromCatalogue() {
        if (currentVisitor != null) showVisitorMenu();
        else if (currentUser != null) showSubscribedMenu();
        else showMainMenu();
    }

    private VBox trackCard(Track track) {
        VBox c = new VBox(3); c.setPadding(new Insets(10));
        c.setStyle("-fx-background-color:" + INPUT + ";-fx-background-radius:8;");
        Label n = new Label(track.getName()); n.setStyle("-fx-text-fill:" + TXT + ";-fx-font-size:14;-fx-font-weight:bold;");
        Label d = new Label("Artist: " + track.getArtist() + " | " + fmtDur(track.getDuration()));
        d.setStyle("-fx-text-fill:" + MUTED + ";-fx-font-size:11;");
        double avg = reviews.stream().filter(r -> r.getTrackID() == track.getTrackID()).mapToInt(Review::getRating).average().orElse(0);
        Label rat = new Label(avg > 0 ? String.format("%.1f/5 ★", avg) : "No ratings");
        rat.setStyle("-fx-text-fill:" + WARN + ";-fx-font-size:11;");

        HBox btns = new HBox(5);
        Button play = new Button("▶ Play"); play.setStyle("-fx-background-color:" + OK + ";-fx-text-fill:white;-fx-background-radius:6;-fx-cursor:hand;");
        play.setOnAction(e -> playTrackGUI(track));
        Button info = new Button("Artist Info"); info.setStyle("-fx-background-color:" + INPUT + ";-fx-text-fill:" + TXT + ";-fx-background-radius:6;-fx-cursor:hand;-fx-border-color:" + MUTED + ";-fx-border-radius:6;");
        info.setOnAction(e -> {
            Solo solo = getSolo(track.getArtist());
            if (solo != null) showArtistDetail(solo);
            else { Group g = findGroupForTrack(track); if (g != null) showGroupDetail(g); }
        });
        btns.getChildren().addAll(play, info);
        c.getChildren().addAll(n, d, rat, btns); return c;
    }

    // ==================== Écoute avec ProgressBar ====================
    private void playTrackGUI(Track track) {
        if (currentVisitor != null) {
            if (currentVisitor.getListenRemaining() <= 0) {
                Alert a = new Alert(Alert.AlertType.WARNING, "No listens remaining! Create an account."); a.showAndWait(); return;
            }
            currentVisitor.decreaseListenRemaining();
        }
        if (currentUser instanceof Subscribed sub) sub.getHistory().add(track);

        clear(); VBox box = card();
        box.getChildren().addAll(title("♪ Now Playing"), spacer(10),
                lbl(track.getName()), sub("by " + track.getArtist()), sub(fmtDur(track.getDuration())), spacer(10));
        ProgressBar pb = new ProgressBar(0); pb.setMaxWidth(Double.MAX_VALUE); pb.setPrefHeight(20);
        pb.setStyle("-fx-accent:" + ACCENT + ";");
        Label time = new Label("0:00"); time.setStyle("-fx-text-fill:" + TXT + ";");
        box.getChildren().addAll(pb, time);
        Button stop = btn("Stop & Back", "#333345");
        box.getChildren().add(stop); contentArea.getChildren().add(box);

        int simDur = track.getDuration();
        Timeline tl = new Timeline(new KeyFrame(Duration.seconds(simDur), new KeyValue(pb.progressProperty(), 1.0)));
        tl.play();

        // Mise à jour du timer
        Timeline timer = new Timeline();
        for (int i = 0; i <= simDur; i++) {
            final int sec = i;
            timer.getKeyFrames().add(new KeyFrame(Duration.seconds(i), ev ->
                    time.setText(String.format("%d:%02d / %s", sec / 60, sec % 60, fmtDur(track.getDuration())))));
        }
        timer.getKeyFrames().add(new KeyFrame(Duration.seconds(simDur), ev -> {
            time.setText("Done!"); stop.setText("Back");
        }));
        timer.play();

        stop.setOnAction(e -> { tl.stop(); timer.stop(); showCatalogue(); });
    }

    // ==================== Navigation Artistes/Albums/Groupes ====================
    private void showBrowseAlbums() {
        clear(); VBox box = card(); box.getChildren().addAll(title("Albums"), spacer(10));
        VBox list = new VBox(5);
        for (Albums a : albums) {
            String by = a.getArtist() != null ? a.getArtist().getName() : (a.getGroup() != null ? a.getGroup().getName() : "?");
            Button b = btn(a.getName() + " — " + by, INPUT); b.setOnAction(e -> showAlbumDetail(a));
            list.getChildren().add(b);
        }
        if (albums.isEmpty()) list.getChildren().add(sub("No albums."));
        Button bb = btn("Back", "#333345"); bb.setOnAction(e -> showCatalogue());
        box.getChildren().addAll(list, bb); contentArea.getChildren().add(box);
    }

    private void showAlbumDetail(Albums album) {
        clear(); VBox box = card();
        String by = album.getArtist() != null ? album.getArtist().getName() : (album.getGroup() != null ? album.getGroup().getName() + " (group)" : "?");
        box.getChildren().addAll(title(album.getName()), sub("by " + by), sub(album.getDescription()), spacer(10));
        box.getChildren().add(lbl("Tracks:"));
        for (String tName : album.getTracks()) {
            Track t = getTrack(tName);
            if (t != null) box.getChildren().add(trackCard(t));
            else box.getChildren().add(lbl("  • " + tName + " (not in library)"));
        }
        Button artBtn = btn("View Artist/Group", INPUT);
        artBtn.setOnAction(e -> { if (album.getArtist() != null) showArtistDetail(album.getArtist()); else if (album.getGroup() != null) showGroupDetail(album.getGroup()); });
        Button bb = btn("Back", "#333345"); bb.setOnAction(e -> showBrowseAlbums());
        box.getChildren().addAll(spacer(10), artBtn, bb); contentArea.getChildren().add(box);
    }

    private void showBrowseArtists() {
        clear(); VBox box = card(); box.getChildren().addAll(title("Artists"), spacer(10));
        VBox list = new VBox(5);
        for (Solo s : solos) { Button b = btn(s.getName(), INPUT); b.setOnAction(e -> showArtistDetail(s)); list.getChildren().add(b); }
        if (solos.isEmpty()) list.getChildren().add(sub("No artists."));
        Button bb = btn("Back", "#333345"); bb.setOnAction(e -> showCatalogue());
        box.getChildren().addAll(list, bb); contentArea.getChildren().add(box);
    }

    private void showArtistDetail(Solo solo) {
        clear(); VBox box = card();
        ArrayList<Albums> sAlbums = albums.stream().filter(a -> a.getArtist() != null && a.getArtist().getName().equalsIgnoreCase(solo.getName())).collect(Collectors.toCollection(ArrayList::new));
        ArrayList<Track> sTracks = tracks.stream().filter(t -> t.getArtist().equalsIgnoreCase(solo.getName())).collect(Collectors.toCollection(ArrayList::new));
        box.getChildren().addAll(title(solo.getName()), sub(solo.getDescription()), spacer(10));
        if (!sAlbums.isEmpty()) {
            box.getChildren().add(lbl("Albums:"));
            for (Albums a : sAlbums) { Button b = btn("  " + a.getName(), INPUT); b.setOnAction(e -> showAlbumDetail(a)); box.getChildren().add(b); }
        }
        if (!sTracks.isEmpty()) {
            box.getChildren().add(lbl("Tracks:"));
            for (Track t : sTracks) box.getChildren().add(trackCard(t));
        }
        Button bb = btn("Back", "#333345"); bb.setOnAction(e -> showBrowseArtists());
        box.getChildren().addAll(spacer(10), bb); contentArea.getChildren().add(box);
    }

    private void showBrowseGroups() {
        clear(); VBox box = card(); box.getChildren().addAll(title("Groups"), spacer(10));
        VBox list = new VBox(5);
        for (Group g : groups) {
            String m = g.getMembers().stream().map(Solo::getName).collect(Collectors.joining(", "));
            Button b = btn(g.getName() + " [" + m + "]", INPUT); b.setOnAction(e -> showGroupDetail(g)); list.getChildren().add(b);
        }
        if (groups.isEmpty()) list.getChildren().add(sub("No groups."));
        Button bb = btn("Back", "#333345"); bb.setOnAction(e -> showCatalogue());
        box.getChildren().addAll(list, bb); contentArea.getChildren().add(box);
    }

    private void showGroupDetail(Group group) {
        clear(); VBox box = card();
        ArrayList<Albums> gAlbums = albums.stream().filter(a -> a.getGroup() != null && a.getGroup().getName().equalsIgnoreCase(group.getName())).collect(Collectors.toCollection(ArrayList::new));
        box.getChildren().addAll(title(group.getName()), sub(group.getDescription()), spacer(10));
        box.getChildren().add(lbl("Members:"));
        for (Solo s : group.getMembers()) { Button b = btn("  " + s.getName(), INPUT); b.setOnAction(e -> showArtistDetail(s)); box.getChildren().add(b); }
        if (!gAlbums.isEmpty()) {
            box.getChildren().add(lbl("Albums:"));
            for (Albums a : gAlbums) { Button b = btn("  " + a.getName(), INPUT); b.setOnAction(e -> showAlbumDetail(a)); box.getChildren().add(b); }
        }
        Button bb = btn("Back", "#333345"); bb.setOnAction(e -> showBrowseGroups());
        box.getChildren().addAll(spacer(10), bb); contentArea.getChildren().add(box);
    }

    private Group findGroupForTrack(Track track) {
        for (Albums a : albums) if (a.getTracks().contains(track.getName()) && a.getGroup() != null) return a.getGroup();
        return null;
    }

    // ==================== Playlists / Reviews / History / Collab ====================
    private void showCreatePlaylist() {
        clear(); VBox box = card(); box.getChildren().addAll(title("Create Playlist"), spacer(10));
        TextField nf = tf("Name"), df = tf("Description"); CheckBox cb = new CheckBox("Collaborative"); cb.setStyle("-fx-text-fill:" + TXT + ";");
        Label st = stLbl();
        Button cr = btn("Create", OK); cr.setOnAction(e -> {
            if (nf.getText().isBlank()) { st(st, "Name required.", false); return; }
            Subscribed s = (Subscribed) currentUser;
            Playlist p = new Playlist(nf.getText().trim(), df.getText().isBlank() ? "No desc" : df.getText().trim(), s.getUserID(), cb.isSelected());
            s.addPlaylist(p); playlists.add(p); st(st, "Created!", true); nf.clear(); df.clear();
        });
        Button bb = btn("Back", "#333345"); bb.setOnAction(e -> showSubscribedMenu());
        box.getChildren().addAll(nf, df, cb, st, cr, bb); contentArea.getChildren().add(box);
    }

    private void showManagePlaylists() {
        clear();
        Subscribed subscribed = (Subscribed) currentUser;
        VBox box = card();
        box.getChildren().addAll(title("Your Playlists"), spacer(10));
        if (subscribed.getPlaylists().isEmpty()) {
            box.getChildren().add(sub("No playlists yet."));
        } else {
            for (Playlist p : subscribed.getPlaylists()) {
                HBox row = new HBox(10);
                row.setAlignment(Pos.CENTER_LEFT);
                row.setPadding(new Insets(8));
                row.setStyle("-fx-background-color:" + INPUT + ";-fx-background-radius:8;");
                Label name = lbl(p.getName() + (p.isCollaborative() ? " [Collab]" : "") + "  (" + p.getTracks().size() + " tracks)");
                Region sp = new Region(); HBox.setHgrow(sp, Priority.ALWAYS);
                Button mb = new Button("Manage");
                mb.setStyle("-fx-background-color:" + ACCENT + ";-fx-text-fill:white;-fx-background-radius:6;-fx-cursor:hand;-fx-font-weight:bold;");
                mb.setOnAction(e -> showPlaylistDetail(p, subscribed));
                row.getChildren().addAll(name, sp, mb);
                box.getChildren().add(row);
            }
        }
        Button bb = btn("Back", "#333345"); bb.setOnAction(e -> showSubscribedMenu());
        box.getChildren().add(bb);
        contentArea.getChildren().add(box);
    }

    private void showPlaylistDetail(Playlist playlist, Subscribed subscribed) {
        clear();
        VBox box = card();
        box.getChildren().addAll(title(playlist.getName()), sub(playlist.getDescription() + (playlist.isCollaborative() ? " [Collab]" : "")), spacer(10));
        box.getChildren().add(lbl("Tracks:"));
        VBox trackList = new VBox(5);
        refreshPlaylistTracks(trackList, playlist, subscribed);
        box.getChildren().add(trackList);
        box.getChildren().add(spacer(10));
        box.getChildren().add(lbl("Add a track:"));
        TextField addTf = tf("Track name");
        Label st = stLbl();
        Button addBtn = btn("Add", OK);
        addBtn.setOnAction(e -> {
            Track t = getTrack(addTf.getText().trim());
            if (t == null) { st(st, "Track not found.", false); return; }
            playlist.addTrack(t.getName(), subscribed.getUserID());
            addTf.clear();
            st(st, "Added!", true);
            refreshPlaylistTracks(trackList, playlist, subscribed);
        });
        Button delBtn = btn("Delete Playlist", ACCENT);
        delBtn.setOnAction(e -> {
            subscribed.getPlaylists().remove(playlist);
            playlists.remove(playlist);
            showManagePlaylists();
        });
        Button bb = btn("Back", "#333345"); bb.setOnAction(e -> showManagePlaylists());
        box.getChildren().addAll(addTf, st, addBtn, spacer(10), delBtn, bb);
        contentArea.getChildren().add(box);
    }

    private void refreshPlaylistTracks(VBox trackList, Playlist playlist, Subscribed subscribed) {
        trackList.getChildren().clear();
        if (playlist.getTracks().isEmpty()) {
            trackList.getChildren().add(sub("No tracks yet."));
        } else {
            for (String trackName : new ArrayList<>(playlist.getTracks())) {
                HBox row = new HBox(10);
                row.setAlignment(Pos.CENTER_LEFT);
                Label tl = new Label("  • " + trackName);
                tl.setStyle("-fx-text-fill:" + TXT + ";-fx-font-size:12;");
                Region sp = new Region(); HBox.setHgrow(sp, Priority.ALWAYS);
                Button rem = new Button("✕");
                rem.setStyle("-fx-background-color:transparent;-fx-text-fill:" + ACCENT + ";-fx-cursor:hand;-fx-font-size:13;-fx-font-weight:bold;");
                rem.setOnAction(e -> {
                    playlist.removeTrack(trackName, subscribed.getUserID());
                    refreshPlaylistTracks(trackList, playlist, subscribed);
                });
                row.getChildren().addAll(tl, sp, rem);
                trackList.getChildren().add(row);
            }
        }
    }

    private void showHistory() {
        clear(); Subscribed s = (Subscribed) currentUser; VBox box = card();
        box.getChildren().addAll(title("Listening History"), spacer(10));
        if (s.getHistory().isEmpty()) box.getChildren().add(sub("No history yet."));
        else for (int i = 0; i < s.getHistory().size(); i++)
            box.getChildren().add(lbl((i + 1) + ". " + s.getHistory().get(i).getName() + " — " + s.getHistory().get(i).getArtist()));
        Button bb = btn("Back", "#333345"); bb.setOnAction(e -> showSubscribedMenu());
        box.getChildren().add(bb); contentArea.getChildren().add(box);
    }

    private void showReviewScreen() {
        clear(); VBox box = card(); box.getChildren().addAll(title("Rate a Track"), spacer(10));
        TextField tf2 = tf("Track Name"); ComboBox<Integer> rb = new ComboBox<>(FXCollections.observableArrayList(1, 2, 3, 4, 5));
        rb.setPromptText("Rating (1-5)"); rb.setMaxWidth(Double.MAX_VALUE); rb.setStyle("-fx-background-color:" + INPUT + ";");
        TextArea ca = new TextArea(); ca.setPromptText("Comment (optional)"); ca.setPrefRowCount(3); ca.setStyle("-fx-control-inner-background:" + INPUT + ";-fx-text-fill:" + TXT + ";");
        Label st = stLbl();
        Button sb = btn("Submit", OK); sb.setOnAction(e -> {
            Track t = getTrack(tf2.getText().trim()); if (t == null) { st(st, "Not found.", false); return; }
            if (rb.getValue() == null) { st(st, "Select rating.", false); return; }
            Subscribed s = (Subscribed) currentUser;
            if (reviews.stream().anyMatch(r -> r.getTrackID() == t.getTrackID() && r.getAuthorID() == s.getUserID())) { st(st, "Already reviewed.", false); return; }
            reviews.add(new Review(t.getTrackID(), s.getUserID(), s.getPseudo(), rb.getValue(), ca.getText().trim()));
            st(st, "Submitted!", true); tf2.clear(); ca.clear(); rb.getSelectionModel().clearSelection();
        });
        Button bb = btn("Back", "#333345"); bb.setOnAction(e -> showSubscribedMenu());
        box.getChildren().addAll(tf2, rb, ca, st, sb, bb); contentArea.getChildren().add(box);
    }

    private void showViewReviews() {
        clear(); VBox box = card(); box.getChildren().addAll(title("View Reviews"), spacer(10));
        TextField sf = tf("Track Name"); Label st = stLbl(); VBox rbox = new VBox(5);
        Button sb = btn("Search", ACCENT); sb.setOnAction(e -> {
            rbox.getChildren().clear(); Track t = getTrack(sf.getText().trim());
            if (t == null) { st(st, "Not found.", false); return; }
            ArrayList<Review> rs = reviews.stream().filter(r -> r.getTrackID() == t.getTrackID()).collect(Collectors.toCollection(ArrayList::new));
            if (rs.isEmpty()) { st(st, "No reviews.", false); return; }
            double avg = rs.stream().mapToInt(Review::getRating).average().orElse(0);
            rbox.getChildren().add(lbl(String.format("Average: %.1f/5 (%d reviews)", avg, rs.size())));
            for (Review r : rs) {
                VBox rc = new VBox(2); rc.setPadding(new Insets(5)); rc.setStyle("-fx-background-color:" + INPUT + ";-fx-background-radius:6;");
                rc.getChildren().add(lbl("[" + r.getStars() + "] by " + r.getAuthorPseudo()));
                if (r.getComment() != null && !r.getComment().isBlank()) rc.getChildren().add(new Label("\"" + r.getComment() + "\"") {{ setStyle("-fx-text-fill:" + MUTED + ";-fx-font-size:11;-fx-font-style:italic;"); }});
                rbox.getChildren().add(rc);
            }
            st.setText("");
        });
        Button bb = btn("Back", "#333345"); bb.setOnAction(e -> showSubscribedMenu());
        box.getChildren().addAll(sf, sb, st, rbox, bb); contentArea.getChildren().add(box);
    }

    private void showAllReviews() {
        clear(); VBox box = card(); box.getChildren().addAll(title("All Reviews"), spacer(10));
        if (reviews.isEmpty()) box.getChildren().add(sub("No reviews."));
        else for (Review r : reviews) {
            Track t = getTrack(r.getTrackID());
            box.getChildren().add(lbl("[" + r.getStars() + "] " + (t != null ? t.getName() : "?") + " — " + r.getAuthorPseudo()));
        }
        Button bb = btn("Back", "#333345"); bb.setOnAction(e -> showAdminMenu());
        box.getChildren().add(bb); contentArea.getChildren().add(box);
    }

    private void showCollabMenu() {
        clear();
        VBox box = card();
        box.getChildren().addAll(title("Collaborative Playlists"), spacer(10));

        Button b1 = btn("Create Collaborative Playlist", ACCENT);
        b1.setOnAction(e -> showCreateCollabPlaylist());

        Button b2 = btn("Join a Playlist", INPUT);
        b2.setOnAction(e -> showJoinCollabPlaylist());

        Button b3 = btn("View All Collaborative Playlists", INPUT);
        b3.setOnAction(e -> showAllCollabPlaylists());

        Button b4 = btn("My Collaborative Playlists", INPUT);
        b4.setOnAction(e -> showMyCollabPlaylists());

        Button bb = btn("Back", "#333345");
        bb.setOnAction(e -> showSubscribedMenu());

        box.getChildren().addAll(b1, b2, b3, b4, bb);
        contentArea.getChildren().add(box);
    }

    private void showCreateCollabPlaylist() {
        clear();
        VBox box = card();
        box.getChildren().addAll(title("Create Collaborative Playlist"), spacer(10));

        TextField nf = tf("Playlist Name");
        TextField df = tf("Description");
        Label st = stLbl();

        Button cr = btn("Create", OK);
        cr.setOnAction(e -> {
            if (nf.getText().isBlank()) {
                st(st, "Name required.", false);
                return;
            }
            Subscribed s = (Subscribed) currentUser;
            Playlist p = new Playlist(
                    nf.getText().trim(),
                    df.getText().isBlank() ? "Collaborative playlist" : df.getText().trim(),
                    s.getUserID(),
                    true  // IMPORTANT: collaborative = true
            );
            s.addPlaylist(p);
            playlists.add(p);
            st(st, "Collaborative playlist created!", true);
            nf.clear();
            df.clear();
        });

        Button bb = btn("Back", "#333345");
        bb.setOnAction(e -> showCollabMenu());

        box.getChildren().addAll(nf, df, st, cr, bb);
        contentArea.getChildren().add(box);
    }

    private void showJoinCollabPlaylist() {
        clear();
        Subscribed sub = (Subscribed) currentUser;
        VBox box = card();
        box.getChildren().addAll(title("Join Collaborative Playlist"), spacer(10));

        // Filtrer les playlists collaboratives que l'utilisateur n'a pas encore rejointes
        ArrayList<Playlist> available = playlists.stream()
                .filter(p -> p.isCollaborative() && !p.isAuthor(sub.getUserID()))
                .collect(Collectors.toCollection(ArrayList::new));

        if (available.isEmpty()) {
            box.getChildren().add(sub("No collaborative playlists available to join."));
        } else {
            box.getChildren().add(sub("Available playlists:"));
            for (Playlist p : available) {
                HBox row = new HBox(10);
                row.setAlignment(Pos.CENTER_LEFT);
                row.setPadding(new Insets(8));
                row.setStyle("-fx-background-color:" + INPUT + ";-fx-background-radius:8;");

                Label info = lbl(p.getName() + " (" + p.getTracks().size() + " tracks, " +
                        p.getAuthor().size() + " contributors)");
                Region sp = new Region();
                HBox.setHgrow(sp, Priority.ALWAYS);

                Button joinBtn = new Button("Join");
                joinBtn.setStyle("-fx-background-color:" + OK + ";-fx-text-fill:white;-fx-background-radius:6;-fx-cursor:hand;");
                joinBtn.setOnAction(e -> {
                    p.addAuthor(sub.getUserID());
                    sub.addPlaylist(p);
                    showJoinCollabPlaylist(); // Rafraîchir l'affichage
                });

                row.getChildren().addAll(info, sp, joinBtn);
                box.getChildren().add(row);
            }
        }

        Button bb = btn("Back", "#333345");
        bb.setOnAction(e -> showCollabMenu());
        box.getChildren().add(bb);
        contentArea.getChildren().add(box);
    }

    private void showAllCollabPlaylists() {
        clear();
        VBox box = card();
        box.getChildren().addAll(title("All Collaborative Playlists"), spacer(10));

        ArrayList<Playlist> cp = playlists.stream()
                .filter(Playlist::isCollaborative)
                .collect(Collectors.toCollection(ArrayList::new));

        if (cp.isEmpty()) {
            box.getChildren().add(sub("No collaborative playlists yet."));
        } else {
            for (Playlist p : cp) {
                VBox pc = new VBox(5);
                pc.setPadding(new Insets(10));
                pc.setStyle("-fx-background-color:" + INPUT + ";-fx-background-radius:8;");

                Label name = lbl(p.getName());
                Label desc = new Label(p.getDescription());
                desc.setStyle("-fx-text-fill:" + MUTED + ";-fx-font-size:11;");
                Label stats = new Label(p.getTracks().size() + " tracks • " +
                        p.getAuthor().size() + " contributors");
                stats.setStyle("-fx-text-fill:" + MUTED + ";-fx-font-size:11;");

                pc.getChildren().addAll(name, desc, stats);
                box.getChildren().add(pc);
            }
        }

        Button bb = btn("Back", "#333345");
        bb.setOnAction(e -> showCollabMenu());
        box.getChildren().add(bb);
        contentArea.getChildren().add(box);
    }

    private void showMyCollabPlaylists() {
        clear();
        Subscribed sub = (Subscribed) currentUser;
        VBox box = card();
        box.getChildren().addAll(title("My Collaborative Playlists"), spacer(10));

        // Filtrer les playlists collaboratives de l'utilisateur
        ArrayList<Playlist> myCollab = sub.getPlaylists().stream()
                .filter(Playlist::isCollaborative)
                .collect(Collectors.toCollection(ArrayList::new));

        if (myCollab.isEmpty()) {
            box.getChildren().add(sub("You haven't joined any collaborative playlists yet."));
        } else {
            for (Playlist p : myCollab) {
                HBox row = new HBox(10);
                row.setAlignment(Pos.CENTER_LEFT);
                row.setPadding(new Insets(8));
                row.setStyle("-fx-background-color:" + INPUT + ";-fx-background-radius:8;");

                Label name = lbl(p.getName() + " (" + p.getTracks().size() + " tracks)");
                Region sp = new Region();
                HBox.setHgrow(sp, Priority.ALWAYS);

                Button manageBtn = new Button("Manage");
                manageBtn.setStyle("-fx-background-color:" + ACCENT + ";-fx-text-fill:white;-fx-background-radius:6;-fx-cursor:hand;");
                manageBtn.setOnAction(e -> showPlaylistDetail(p, sub));

                Button leaveBtn = new Button("Leave");
                leaveBtn.setStyle("-fx-background-color:" + WARN + ";-fx-text-fill:white;-fx-background-radius:6;-fx-cursor:hand;");
                leaveBtn.setOnAction(e -> {
                    p.removeAuthor(sub.getUserID());
                    sub.getPlaylists().remove(p);
                    showMyCollabPlaylists(); // Rafraîchir
                });

                row.getChildren().addAll(name, sp, manageBtn, leaveBtn);
                box.getChildren().add(row);
            }
        }

        Button bb = btn("Back", "#333345");
        bb.setOnAction(e -> showCollabMenu());
        box.getChildren().add(bb);
        contentArea.getChildren().add(box);
    }

    // ==================== Recherche ====================
    public Track getTrack(int id) { for (Track t : tracks) if (t.getTrackID() == id) return t; return null; }
    public Track getTrack(String n) { for (Track t : tracks) if (t.getName().equalsIgnoreCase(n)) return t; return null; }
    public Albums getAlbum(int id) { for (Albums a : albums) if (a.getAlbumID() == id) return a; return null; }
    public Albums getAlbum(String n) { for (Albums a : albums) if (a.getName().equalsIgnoreCase(n)) return a; return null; }
    public Group getGroup(int id) { for (Group g : groups) if (g.getGroupID() == id) return g; return null; }
    public Group getGroup(String n) { for (Group g : groups) if (g.getName().equalsIgnoreCase(n)) return g; return null; }
    public Solo getSolo(int id) { for (Solo s : solos) if (s.getSoloID() == id) return s; return null; }
    public Solo getSolo(String n) { for (Solo s : solos) if (s.getName().equalsIgnoreCase(n)) return s; return null; }

    // ==================== Init, Load, Save ====================
    private void initFile() {
        files.put("Subscribed", "user/Subscribed/"); files.put("Administrator", "user/Administrator/");
        files.put("Tracks", "song/Tracks/"); files.put("Albums", "song/Albums/");
        files.put("Playlist", "song/Playlist/"); files.put("Solo", "artist/Solo/");
        files.put("Group", "artist/Group/"); files.put("Reviews", "song/Reviews/");
        files.forEach((k, v) -> { File d = new File(directory, v); if (!d.exists()) d.mkdirs(); });
    }

    /**
     * Charge toutes les données depuis les fichiers JSON.
     * Recharge les artistes, groupes, tracks, albums, playlists, reviews et utilisateurs.
     * Synchronise ensuite les compteurs d'ID.
     */
    private void loadFile() {
        // Chargement des artistes solo
        File soloDir = new File(directory, files.get("Solo"));
        File[] soloFiles = soloDir.listFiles((d, name) -> name.endsWith(".json"));
        if (soloFiles != null) {
            for (File f : soloFiles) {
                String json = fileManager.getJsonManager().loadContent(f);
                if (!json.isBlank()) {
                    Solo solo = serializer.getSoloSerializer().deserialize(json);
                    if (solo != null) solos.add(solo);
                }
            }
        }

        // Chargement des groupes
        File groupDir = new File(directory, files.get("Group"));
        File[] groupFiles = groupDir.listFiles((d, name) -> name.endsWith(".json"));
        if (groupFiles != null) {
            for (File f : groupFiles) {
                String json = fileManager.getJsonManager().loadContent(f);
                if (!json.isBlank()) {
                    Group group = serializer.getGroupSerializer().deserialize(json);
                    if (group != null) groups.add(group);
                }
            }
        }

        // Chargement des tracks
        File tracksDir = new File(directory, files.get("Tracks"));
        File[] trackFiles = tracksDir.listFiles((d, name) -> name.endsWith(".json"));
        if (trackFiles != null) {
            for (File f : trackFiles) {
                String json = fileManager.getJsonManager().loadContent(f);
                if (!json.isBlank()) {
                    Track track = serializer.getTrackSerializer().deserialize(json);
                    if (track != null) tracks.add(track);
                }
            }
        }

        // Chargement des albums
        File albumsDir = new File(directory, files.get("Albums"));
        File[] albumFiles = albumsDir.listFiles((d, name) -> name.endsWith(".json"));
        if (albumFiles != null) {
            for (File f : albumFiles) {
                String json = fileManager.getJsonManager().loadContent(f);
                if (!json.isBlank()) {
                    Albums album = serializer.getAlbumsSerializer().deserialize(json);
                    if (album != null) albums.add(album);
                }
            }
        }

        // Chargement des playlists
        File playlistDir = new File(directory, files.get("Playlist"));
        File[] playlistFiles = playlistDir.listFiles((d, name) -> name.endsWith(".json"));
        if (playlistFiles != null) {
            for (File f : playlistFiles) {
                String json = fileManager.getJsonManager().loadContent(f);
                if (!json.isBlank()) {
                    Playlist playlist = serializer.getPlaylistSerializer().deserialize(json);
                    if (playlist != null) playlists.add(playlist);
                }
            }
        }

        // Chargement des reviews
        File reviewDir = new File(directory, files.get("Reviews"));
        File[] reviewFiles = reviewDir.listFiles((d, name) -> name.endsWith(".json"));
        if (reviewFiles != null) {
            for (File f : reviewFiles) {
                String json = fileManager.getJsonManager().loadContent(f);
                if (!json.isBlank()) {
                    Review review = serializer.getReviewSerializer().deserialize(json);
                    if (review != null) reviews.add(review);
                }
            }
        }

        // Chargement des administrateurs
        File adminDir = new File(directory, files.get("Administrator"));
        File[] adminFiles = adminDir.listFiles((d, name) -> name.endsWith(".json"));
        if (adminFiles != null) {
            for (File f : adminFiles) {
                String json = fileManager.getJsonManager().loadContent(f);
                if (!json.isBlank()) {
                    Administrator admin = serializer.getAdministratorSerializer().deserialize(json);
                    if (admin != null) users.add(admin);
                }
            }
        }

        // Chargement des abonnés
        File subDir = new File(directory, files.get("Subscribed"));
        File[] subFiles = subDir.listFiles((d, name) -> name.endsWith(".json"));
        if (subFiles != null) {
            for (File f : subFiles) {
                String json = fileManager.getJsonManager().loadContent(f);
                if (!json.isBlank()) {
                    Subscribed sub = serializer.getSubscribedSerializer().deserialize(json);
                    if (sub != null) users.add(sub);
                }
            }
        }

        // Synchronisation des compteurs d'ID
        Track.syncCounter(tracks);
        Albums.syncCounter(albums);
        Playlist.syncCounter(playlists);
        Review.syncCounter(reviews);
        Solo.syncCounter(solos);
        Group.syncCounter(groups);
        User.syncCounter(users);

        if (!users.isEmpty() || !tracks.isEmpty())
            System.out.println("[LOAD] Data loaded from disk (" + users.size() + " users, " + tracks.size() + " tracks, " + albums.size() + " albums).");
    }

    /**
     * Sauvegarde toutes les données dans leurs fichiers JSON respectifs.
     */
    private void saveFile() {
        users.forEach(user -> {
            if (user instanceof Subscribed sub) {
                fileManager.getJsonManager().save(
                        new File(directory, files.get("Subscribed") + sub.getPseudo() + ".json"),
                        serializer.getSubscribedSerializer().serialize(sub));
            } else if (user instanceof Administrator admin) {
                fileManager.getJsonManager().save(
                        new File(directory, files.get("Administrator") + admin.getPseudo() + ".json"),
                        serializer.getAdministratorSerializer().serialize(admin));
            }
        });
        playlists.forEach(p -> fileManager.getJsonManager().save(
                new File(directory, files.get("Playlist") + p.getName() + ".json"),
                serializer.getPlaylistSerializer().serialize(p)));
        groups.forEach(g -> fileManager.getJsonManager().save(
                new File(directory, files.get("Group") + g.getName() + ".json"),
                serializer.getGroupSerializer().serialize(g)));
        solos.forEach(s -> fileManager.getJsonManager().save(
                new File(directory, files.get("Solo") + s.getName() + ".json"),
                serializer.getSoloSerializer().serialize(s)));
        albums.forEach(a -> fileManager.getJsonManager().save(
                new File(directory, files.get("Albums") + a.getName() + ".json"),
                serializer.getAlbumsSerializer().serialize(a)));
        tracks.forEach(t -> fileManager.getJsonManager().save(
                new File(directory, files.get("Tracks") + t.getName() + ".json"),
                serializer.getTrackSerializer().serialize(t)));
        reviews.forEach(r -> fileManager.getJsonManager().save(
                new File(directory, files.get("Reviews") + r.getId() + ".json"),
                serializer.getReviewSerializer().serialize(r)));
    }

    private void clear() { contentArea.getChildren().clear(); }
    private void header(String user) {
        HBox h = new HBox(); h.setPadding(new Insets(15, 25, 15, 25)); h.setAlignment(Pos.CENTER_LEFT);
        h.setStyle("-fx-background-color:" + CARD + ";-fx-border-color:" + ACCENT + ";-fx-border-width:0 0 2 0;");
        Label a = new Label("Raspik"); a.setStyle("-fx-text-fill:" + ACCENT + ";-fx-font-size:20;-fx-font-weight:bold;");
        Region sp = new Region(); HBox.setHgrow(sp, Priority.ALWAYS); h.getChildren().addAll(a, sp);
        if (user != null) { Label u = new Label(user); u.setStyle("-fx-text-fill:" + MUTED + ";-fx-font-size:12;"); h.getChildren().add(u); }
        rootPane.setTop(h);
    }
    private Text title(String t) { Text x = new Text(t); x.setFont(Font.font("System", FontWeight.BOLD, 26)); x.setFill(Color.web(TXT)); return x; }
    private Text sub(String t) { Text x = new Text(t); x.setFont(Font.font("System", FontWeight.NORMAL, 14)); x.setFill(Color.web(MUTED)); return x; }
    private Button btn(String t, String bg) {
        Button b = new Button(t); b.setMaxWidth(Double.MAX_VALUE); b.setPrefHeight(40);
        b.setStyle("-fx-background-color:" + bg + ";-fx-text-fill:white;-fx-font-size:14;-fx-background-radius:8;-fx-cursor:hand;-fx-font-weight:bold;");
        b.setOnMouseEntered(e -> b.setOpacity(0.85)); b.setOnMouseExited(e -> b.setOpacity(1)); return b;
    }
    private TextField tf(String p) { TextField f = new TextField(); f.setPromptText(p); f.setMaxWidth(Double.MAX_VALUE); f.setPrefHeight(38);
        f.setStyle("-fx-background-color:" + INPUT + ";-fx-text-fill:" + TXT + ";-fx-prompt-text-fill:" + MUTED + ";-fx-background-radius:6;-fx-font-size:13;"); return f; }
    private PasswordField pf(String p) { PasswordField f = new PasswordField(); f.setPromptText(p); f.setMaxWidth(Double.MAX_VALUE); f.setPrefHeight(38);
        f.setStyle("-fx-background-color:" + INPUT + ";-fx-text-fill:" + TXT + ";-fx-prompt-text-fill:" + MUTED + ";-fx-background-radius:6;-fx-font-size:13;"); return f; }
    private Label stLbl() { Label l = new Label(); l.setStyle("-fx-font-size:12;"); l.setMaxWidth(Double.MAX_VALUE); return l; }
    private void st(Label l, String m, boolean ok) { l.setText(m); l.setStyle("-fx-text-fill:" + (ok ? OK : ACCENT) + ";-fx-font-size:12;"); }
    private Label lbl(String t) { Label l = new Label(t); l.setStyle("-fx-text-fill:" + TXT + ";-fx-font-size:13;-fx-font-weight:bold;"); return l; }
    private VBox card() { VBox c = new VBox(10); c.setPadding(new Insets(25)); c.setMaxWidth(550); c.setAlignment(Pos.CENTER);
        c.setStyle("-fx-background-color:" + CARD + ";-fx-background-radius:12;"); return c; }
    private Region spacer(double h) { Region r = new Region(); r.setMinHeight(h); return r; }
    private String fmtDur(int s) { return String.format("%d:%02d", s / 60, s % 60); }
}
