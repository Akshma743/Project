import java.util.Scanner;

class Song {
    String title;
    Song next, prev;

    Song(String title) {
        this.title = title;
        next = prev = null;
    }
}

public class MusicPlaylist {

    static Song head = null;
    static Song current = null;

    // Add Song
    static void addSong(String title) {
        Song newSong = new Song(title);

        if (head == null) {
            head = newSong;
            head.next = head;
            head.prev = head;
            current = head;
        } else {
            Song last = head.prev;

            last.next = newSong;
            newSong.prev = last;
            newSong.next = head;
            head.prev = newSong;
        }

        System.out.println("Song Added Successfully.");
    }

    // Delete Song
    static void deleteSong(String title) {

        if (head == null) {
            System.out.println("Playlist is Empty.");
            return;
        }

        Song temp = head;

        do {
            if (temp.title.equalsIgnoreCase(title)) {

                if (temp.next == temp) {
                    head = null;
                    current = null;
                } else {
                    temp.prev.next = temp.next;
                    temp.next.prev = temp.prev;

                    if (temp == head)
                        head = temp.next;

                    if (temp == current)
                        current = temp.next;
                }

                System.out.println("Song Deleted.");
                return;
            }

            temp = temp.next;

        } while (temp != head);

        System.out.println("Song Not Found.");
    }

    // Display Forward
    static void displayForward() {

        if (head == null) {
            System.out.println("Playlist is Empty.");
            return;
        }

        Song temp = head;

        System.out.println("\nPlaylist (Forward):");

        do {
            System.out.println(temp.title);
            temp = temp.next;
        } while (temp != head);
    }

    // Display Backward
    static void displayBackward() {

        if (head == null) {
            System.out.println("Playlist is Empty.");
            return;
        }

        Song temp = head.prev;

        System.out.println("\nPlaylist (Backward):");

        do {
            System.out.println(temp.title);
            temp = temp.prev;
        } while (temp != head.prev);
    }

    // Play Next Song
    static void nextSong() {

        if (current == null) {
            System.out.println("Playlist is Empty.");
            return;
        }

        current = current.next;
        System.out.println("Now Playing: " + current.title);
    }

    // Play Previous Song
    static void previousSong() {

        if (current == null) {
            System.out.println("Playlist is Empty.");
            return;
        }

        current = current.prev;
        System.out.println("Now Playing: " + current.title);
    }

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);
        int choice;

        do {

            System.out.println("\n===== Music Playlist =====");
            System.out.println("1. Add Song");
            System.out.println("2. Delete Song");
            System.out.println("3. Display Playlist");
            System.out.println("4. Display Playlist Reverse");
            System.out.println("5. Play Next Song");
            System.out.println("6. Play Previous Song");
            System.out.println("7. Exit");

            System.out.print("Enter Choice: ");
            choice = sc.nextInt();
            sc.nextLine();

            switch (choice) {

                case 1:
                    System.out.print("Enter Song Name: ");
                    String song = sc.nextLine();
                    addSong(song);
                    break;

                case 2:
                    System.out.print("Enter Song to Delete: ");
                    String del = sc.nextLine();
                    deleteSong(del);
                    break;

                case 3:
                    displayForward();
                    break;

                case 4:
                    displayBackward();
                    break;

                case 5:
                    nextSong();
                    break;

                case 6:
                    previousSong();
                    break;

                case 7:
                    System.out.println("Thank You!");
                    break;

                default:
                    System.out.println("Invalid Choice!");
            }

        } while (choice != 7);

        sc.close();
    }
}