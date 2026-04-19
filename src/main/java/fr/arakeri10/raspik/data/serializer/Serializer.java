package fr.arakeri10.raspik.data.serializer;

import fr.arakeri10.raspik.data.serializer.artistSerializer.GroupSerializer;
import fr.arakeri10.raspik.data.serializer.artistSerializer.SoloSerializer;
import fr.arakeri10.raspik.data.serializer.songsSerializer.AlbumsSerializer;
import fr.arakeri10.raspik.data.serializer.songsSerializer.PlaylistSerializer;
import fr.arakeri10.raspik.data.serializer.songsSerializer.ReviewSerializer;
import fr.arakeri10.raspik.data.serializer.songsSerializer.TrackSerializer;
import fr.arakeri10.raspik.data.serializer.userSerializer.AdministratorSerializer;
import fr.arakeri10.raspik.data.serializer.userSerializer.SubscribedSerializer;

/**
 * Regroupe tous les serializers du programme.
 * Permet d'accéder facilement aux serializers des artistes, morceaux,
 * albums, playlists, avis et utilisateurs.
 */
public class Serializer {

    /** Sérialisation des morceaux */
    private TrackSerializer trackSerializer;

    /** Sérialisation des albums */
    private AlbumsSerializer albumsSerializer;

    /** Sérialisation des playlists */
    private PlaylistSerializer playlistSerializer;

    /** Sérialisation des avis */
    private ReviewSerializer reviewSerializer;

    /** Sérialisation des groupes */
    private GroupSerializer groupSerializer;

    /** Sérialisation des artistes solo */
    private SoloSerializer soloSerializer;

    /** Sérialisation des administrateurs */
    private AdministratorSerializer administratorSerializer;

    /** Sérialisation des abonnés */
    private SubscribedSerializer subscribedSerializer;

    /**
     * Constructeur.
     * Initialise tous les serializers utilisés dans le programme.
     */
    public Serializer(){

        this.trackSerializer = new TrackSerializer();
        this.albumsSerializer = new AlbumsSerializer();
        this.playlistSerializer = new PlaylistSerializer();
        this.reviewSerializer = new ReviewSerializer();

        this.groupSerializer = new GroupSerializer();
        this.soloSerializer = new SoloSerializer();

        this.administratorSerializer = new AdministratorSerializer();
        this.subscribedSerializer = new SubscribedSerializer();
    }

    /** @return Serializer des morceaux */
    public TrackSerializer getTrackSerializer() {
        return trackSerializer;
    }

    /** @return Serializer des albums */
    public AlbumsSerializer getAlbumsSerializer() {
        return albumsSerializer;
    }

    /** @return Serializer des playlists */
    public PlaylistSerializer getPlaylistSerializer() {
        return playlistSerializer;
    }

    /** @return Serializer des avis */
    public ReviewSerializer getReviewSerializer() {
        return reviewSerializer;
    }

    /** @return Serializer des groupes */
    public GroupSerializer getGroupSerializer() {
        return groupSerializer;
    }

    /** @return Serializer des artistes solo */
    public SoloSerializer getSoloSerializer() {
        return soloSerializer;
    }

    /** @return Serializer des administrateurs */
    public AdministratorSerializer getAdministratorSerializer() {
        return administratorSerializer;
    }

    /** @return Serializer des abonnés */
    public SubscribedSerializer getSubscribedSerializer() {
        return subscribedSerializer;
    }
}
