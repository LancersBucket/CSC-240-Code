package Glick;

public class MusicQueue {
    private Node queue;
    private int position;
    private boolean paused;

    public MusicQueue() {
        this.queue = null;
        this.position = 0;
    }

    public void setPosition(int position) {
        this.position = position;
    }

    public void addSong(Music song) {
        if (queue == null) {
            queue = new Node(song);
        }
        else {
            queue.addTail(song);
        }
    }
    public void addSong(Music song, int position) {
        if (queue == null) {
            queue = new Node(song);
        }
        else {
            queue.insertNode(song, position);
        }
    }
    public void addNext(Music song) {
        if (queue == null) {
            queue = new Node(song);
        }
        else {
            queue.insertNode(song, position+1);
        }
    }
    public void removeSong(int position) {
        queue.deletePos(position);
    }

    public void nextSong() {
        position += 1;
        if (position >= queue.length()) {
            System.out.println("End of queue reached.");
            position = 0;
        }
    }
    public void previousSong() {
        position -= 1;
        if (position < 0) {
            position = queue.length()-1;
        }
        play();
    }
    public void rewind() {
        System.out.println("Song restarted.");
        play();
    }

    public void play() {
        System.out.println("Now playing: " + (int)(position+1) + ". " + queue.getPos(position).toString());
    }
    public void pause() {
        paused = !paused;

        if (paused) {
            System.out.println("Paused.");
        } else {
            System.out.println("Resuming.");
        }
    }

    public void print() {
        queue.print();
    }
}
