package Glick;
import java.util.Scanner;

public class MusicPlayer {
    public static void main(String[] args) {
        Scanner in = new Scanner(System.in);
        MusicQueue queue = new MusicQueue();

        System.out.println("Music Player");
        
        String uinput = "";
        do {
            System.out.print("Options: add song (a), remove song (r), play song (p), pause/unpause song (s), next song (n), previous song (b), list queue (l), quit (q): ");
            uinput = in.nextLine();

            switch (uinput) {
                case "a":
                    System.out.print("Enter a file path: ");
                    String fpath = in.nextLine();
                    System.out.print("Enter a song name: ");
                    String sname = in.nextLine();
                    queue.addSong(new Music(fpath, sname, 0));
                    System.out.println("Song added.");
                    continue;
                case "p":
                    queue.play();
                    continue;
                case "s":
                    queue.pause();
                    continue;
                case "l":
                    queue.print();
                    continue;
                case "n":
                    queue.nextSong();
                    continue;
                case "b":
                    queue.previousSong();
                    continue;
                case "r":
                    System.out.print("Enter the position to remove: ");
                    int pos = Integer.valueOf(in.nextLine());
                    queue.removeSong(pos);
                    continue;
                default:
                    System.out.println("Illegal Input.");
            }
        } while (!uinput.equals("q"));

        in.close();
    }
}
