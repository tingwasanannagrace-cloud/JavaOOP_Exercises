package musiclibrary;

public class MusicLibraryMain {
    public static void main(String[] args) {
        MusicLibrary library = new MusicLibrary();

        Song song1 = new Song("Cruel Summer", "Taylor Swift");
        Song song2 = new Song("Driver License", "olivia Rodrigo");
        Song song3 = new Song("Nonsense", "Sabrina Carpenter");

        library.addSong(song1);
        library.addSong(song2);
        library.addSong(song3);

        System.out.println("All songs in library:");
        for (Song song : library.getSongs()) {
            System.out.println(song);
        }

        System.out.println("\n" + library.playRandomSong());

        library.removeSong(song2);
        System.out.println("\nAfter removing 'Cruel Summer':");
        for (Song song : library.getSongs()) {
            System.out.println(song);
        }
    }
}



