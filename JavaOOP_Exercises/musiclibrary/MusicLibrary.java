package musiclibrary;

import java.util.ArrayList;
import java.util.List;
import java.util.Random;

public class MusicLibrary {
    private List<Song> songs;

    public MusicLibrary() {
        songs = new ArrayList<>();
    }

   
    public List<Song> getSongs() {
        return songs;
    }
    public void setSongs(List<Song> songs) {
        this.songs = songs;
    }

 
    public void addSong(Song song) {
        songs.add(song);
    }

    public void removeSong(Song song) {
        songs.remove(song);
    }

    public String playRandomSong() {
        if (songs.isEmpty()) {
            return "No songs in the library.";
        }
        Random rand = new Random();
        Song randomSong = songs.get(rand.nextInt(songs.size()));
        return "Now playing: " + randomSong.toString();
    }
}

    