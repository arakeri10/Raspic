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

    private TrackSerializer trackSerializer;
    private AlbumsSerializer albumsSerializer;
    private PlaylistSerializer playlistSerializer;
    private ReviewSerializer reviewSerializer;

    private GroupSerializer groupSerializer;
    private SoloSerializer soloSerializer;

    private AdministratorSerializer administratorSerializer;
    private SubscribedSerializer subscribedSerializer;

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
