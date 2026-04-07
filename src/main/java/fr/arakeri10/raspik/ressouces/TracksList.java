package fr.arakeri10.raspik.ressouces;

import fr.arakeri10.raspik.songs.Track;

import java.util.ArrayList;

public class TracksList {

    private ArrayList<Track> tracks;

    public TracksList() {
        this.tracks = new ArrayList<>();
    }

    public ArrayList<Track> getTracks() {
        return tracks;
    }

    public void addTrack(Track track) {
        this.tracks.add(track);
    }

    public void removeTrack(Track track) {
        this.tracks.remove(track);
    }

    public void clearTracks() {
        this.tracks.clear();
    }

    public Track getTrack(String name) {
        for (Track track : tracks) {
            if (track.getName().equalsIgnoreCase(name)) {
                return track;
            }
        }
        return null;
    }

    public Track getTrack(int id) {
        for (Track track : tracks) {
            if (track.getTrackID() == id) {
                return track;
            }
        }
        return null;
    }




}
