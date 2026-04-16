package fr.arakeri10.raspik.data.serializer;

import fr.arakeri10.raspik.data.serializer.artistSerializer.GroupSerializer;
import fr.arakeri10.raspik.data.serializer.artistSerializer.SoloSerializer;
import fr.arakeri10.raspik.data.serializer.songsSerializer.AlbumsSerializer;
import fr.arakeri10.raspik.data.serializer.songsSerializer.PlaylistSerializer;
import fr.arakeri10.raspik.data.serializer.songsSerializer.ReviewSerializer;
import fr.arakeri10.raspik.data.serializer.songsSerializer.TrackSerializer;
import fr.arakeri10.raspik.data.serializer.userSerializer.AdministratorSerializer;
import fr.arakeri10.raspik.data.serializer.userSerializer.SubscribedSerializer;

public class Serializer {

    /* Attributs de notre classe Serializer */
    private TrackSerializer trackSerializer;                 /* Sérialisation des morceaux */
    private AlbumsSerializer albumsSerializer;               /* Sérialisation des albums */
    private PlaylistSerializer playlistSerializer;           /* Sérialisation des playlists */
    private ReviewSerializer reviewSerializer;               /* Sérialisation des avis */

    private GroupSerializer groupSerializer;                 /* Sérialisation des groupes */
    private SoloSerializer soloSerializer;                   /* Sérialisation des artistes solo */

    private AdministratorSerializer administratorSerializer; /* Sérialisation des administrateurs */
    private SubscribedSerializer subscribedSerializer;       /* Sérialisation des abonnés */

    /* Constructeur : Pour créer un Serializer, on initialise tous les serializers */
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

    /* Récupération des serializers */
    public TrackSerializer getTrackSerializer() {
        return trackSerializer;
    }

    public AlbumsSerializer getAlbumsSerializer() {
        return albumsSerializer;
    }

    public PlaylistSerializer getPlaylistSerializer() {
        return playlistSerializer;
    }

    public ReviewSerializer getReviewSerializer() {
        return reviewSerializer;
    }

    public GroupSerializer getGroupSerializer() {
        return groupSerializer;
    }

    public SoloSerializer getSoloSerializer() {
        return soloSerializer;
    }

    public AdministratorSerializer getAdministratorSerializer() {
        return administratorSerializer;
    }

    public SubscribedSerializer getSubscribedSerializer() {
        return subscribedSerializer;
    }
}
