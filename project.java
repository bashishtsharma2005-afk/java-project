
import java.util.Random;
import java.util.Scanner;

// Song Class
class Song {

    private String title;
    private String artist;

    // Constructor
    public Song(String title, String artist) {
        this.title = title;
        this.artist = artist;
    }

    // Getter Methods
    public String getTitle() {
        return title;
    }

    public String getArtist() {
        return artist;
    }

    // toString Method
    @Override
    public String toString() {
        return title + " - " + artist;
    }
}

// Playlist Class
class Playlist {

    private Song[] songs;
    private int count;
    private final int MAX_SIZE = 100;

    // Constructor
    public Playlist() {
        songs = new Song[MAX_SIZE];
        count = 0;
    }

    // Add Song
    public void addSong(Song s) {

        if (count < MAX_SIZE) {
            songs[count] = s;
            count++;

            System.out.println("Song added successfully.");
        } else {
            System.out.println("Playlist is full.");
        }
    }

    // Display Playlist
    public void displayQueue() {

        if (count == 0) {
            System.out.println("Playlist is empty.");
            return;
        }

        System.out.println("\nPlaylist Queue:");

        for (int i = 0; i < count; i++) {
            System.out.println((i + 1) + ". " + songs[i]);
        }
    }

    // Shuffle Playlist
    public void shufflePlaylist() {

        Random rand = new Random();

        for (int i = count - 1; i > 0; i--) {

            int j = rand.nextInt(i + 1);

            // Swap
            Song temp = songs[i];
            songs[i] = songs[j];
            songs[j] = temp;
        }

        System.out.println("\nPlaylist shuffled successfully.");
    }
}

// Main Class
public class project {

    public static void main(String[] args) {

        Playlist playlist = new Playlist();

        Scanner sc = new Scanner(System.in);

        int choice;

        do {

            System.out.println("\n===== MUSIC PLAYLIST MANAGEMENT SYSTEM =====");
            System.out.println("1. Add Song");
            System.out.println("2. Display Playlist");
            System.out.println("3. Shuffle Playlist");
            System.out.println("4. Exit");

            System.out.print("Enter your choice: ");
            choice = sc.nextInt();
            sc.nextLine();

            switch (choice) {

                case 1:

                    System.out.print("Enter Song Title: ");
                    String title = sc.nextLine();

                    System.out.print("Enter Artist Name: ");
                    String artist = sc.nextLine();

                    Song song = new Song(title, artist);

                    playlist.addSong(song);

                    break;

                case 2:

                    playlist.displayQueue();

                    break;

                case 3:

                    playlist.shufflePlaylist();
                    playlist.displayQueue();

                    break;

                case 4:

                    System.out.println("Exiting Program...");
                    break;

                default:

                    System.out.println("Invalid Choice.");
            }

        } while (choice != 4);

        sc.close();
    }
}

