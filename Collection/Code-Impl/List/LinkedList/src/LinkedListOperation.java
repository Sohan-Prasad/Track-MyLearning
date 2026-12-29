import java.util.LinkedList;

public class LinkedListOperation {

    public static void main(String[] args) {

        LinkedList<String> playlist = new LinkedList<>();

        // 1. Add songs
        playlist.add("Naatu Naatu");
        playlist.add("Samajavaragamana");
        playlist.add("Butta Bomma");

        System.out.println("Playlist: " + playlist);

        // 2. Add song at beginning
        playlist.addFirst("Inkem Inkem");

        // 3. Add song at end
        playlist.addLast("Srivalli");

        System.out.println("Updated Playlist: " + playlist);

        // 4. Play first song
        System.out.println("Playing First: " + playlist.getFirst());

        // 5. Play last song
        System.out.println("Playing Last: " + playlist.getLast());

        // 6. Remove first song
        playlist.removeFirst();

        // 7. Remove last song
        playlist.removeLast();

        System.out.println("After Removal: " + playlist);

        // 8. Check song availability
        System.out.println("Song Available: "
                + playlist.contains("Butta Bomma"));

        // 9. Display all songs
        System.out.println("Final Playlist:");

        for (String song : playlist) {
            System.out.println(song);
        }
    }
}