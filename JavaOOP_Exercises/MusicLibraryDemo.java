import java.util.ArrayList;
import java.util.Random;

class Song {
    private String title;
    private String artist;

    // Constructor
    public Song(String title, String artist) {
        this.title = title;
        this.artist = artist;
    }

    // Getters
    public String getTitle() { return title; }
    public String getArtist() { return artist; }

    @Override
    public String toString() {
        return "\"" + title + "\" by " + artist;
    }
}

class MusicLibrary {
    private ArrayList<Song> songs = new ArrayList<>();
    private Random random = new Random();

    // Add a song
    public void addSong(Song song) {
        songs.add(song);
        System.out.println("Added: " + song);
    }

    // Remove a song by title
    public void removeSong(String title) {
        for (int i = 0; i < songs.size(); i++) {
            if (songs.get(i).getTitle().equalsIgnoreCase(title)) {
                System.out.println("Removed: " + songs.get(i));
                songs.remove(i);
                return;
            }
        }
        System.out.println("Song with title \"" + title + "\" not found.");
    }

    // Play a random song
    public void playRandomSong() {
        if (songs.isEmpty()) {
            System.out.println("No songs in the library to play.");
            return;
        }
        int idx = random.nextInt(songs.size());
        Song song = songs.get(idx);
        System.out.println("Now playing: " + song);
    }

    // Display all songs
    public void displaySongs() {
        System.out.println("Music Library:");
        for (Song song : songs) {
            System.out.println("  - " + song);
        }
        if (songs.isEmpty()) {
            System.out.println("  (No songs in library)");
        }
    }
}

public class MusicLibraryDemo {
    public static void main(String[] args) {
        MusicLibrary library = new MusicLibrary();

        Song song1 = new Song("Let It Be", "The Beatles");
        Song song2 = new Song("Bohemian Rhapsody", "Queen");
        Song song3 = new Song("Imagine", "John Lennon");

        // Add songs
        library.addSong(song1);
        library.addSong(song2);
        library.addSong(song3);

        // Display all songs
        library.displaySongs();

        // Play a random song
        library.playRandomSong();

        // Remove a song
        library.removeSong("Bohemian Rhapsody");

        // Display all songs again
        library.displaySongs();
    }
}