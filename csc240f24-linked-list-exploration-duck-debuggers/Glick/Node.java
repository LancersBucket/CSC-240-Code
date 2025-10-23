package Glick;

public class Node {
    public Music song;
    public Node next;
    public Node previous;

    public Node(Music song, Node next, Node previous) {
        this.song = song;
        this.next = next;
        this.previous = previous;
    }
    public Node(Music song, Node previous) {
        this.song = song;
        this.next = null;
        this.previous = previous;
        this.previous.next = this;
    }
    public Node(Music song) {
        this.song = song;
        this.next = null;
        this.previous = null;
    }

    public Music getSong() {
        return song;
    }
    public Node getTail() {
        if (this.next == null) {
            return this;
        }
        return this.next.getTail();
    }
    public int length() {
        if (this.next == null) {
            return 1;
        }
        return 1 + next.length();
    }

    public void addTail(Music song) {
        Node tail = getTail();
        Node n = new Node(song, tail);
        tail.next = n;
    }
    public void addHead(Music song) {
        Node k = new Node(this.song,this.next,null);
        this.next = k;
        this.song = song;
    }

    public void deleteNode(Node toDelete) {
        if (this == toDelete) {
            this.song = this.next.song;
            this.next = this.next.next;
            this.next.previous = this;
        }
        else {
            Node temp = this;
            while (temp.next != null && temp.next != toDelete) {
                temp = temp.next;
            }
            if (temp.next == null) {
                System.out.println("Can't delete, invalid position.");
            } else {
                temp.next.previous = temp.previous;
                temp.next = temp.next.next;
            }
        }
    }
    public void deletePos(int position) {
        if (position == 0) {
            this.song = this.next.song;
            this.next = this.next.next;
            this.next.previous = this;
        }
        else {
            Node temp = this;
            while (temp.next != null && position > 0) {
                temp = temp.next;
                position -= 1;
            }
            if (temp.next == null) {
                System.out.println("Cannot delete");
            } else {
                temp.next.previous = temp.previous;
                temp.next = temp.next.next;
            }
        }
    }

    // Position is 0 indexed
    public void insertNode(Music song, int position) {
        if (position == 1) {
            Node k = new Node(song,this.next,this);
            this.next.previous = k;
            this.next = k;
        } else {
            if (this.next == null) {
                System.out.println("Invalid Position");
                return;
            }
            else {
                this.next.insertNode(song, position-1);
            }
        }
    }

    public Node find(Music s) {
        Node temp = this;
        while (temp != null && temp.song != s) {
            temp = temp.next;
        }
        return temp;
    }
    public Node getPos(int position) {
        Node temp = this;
        while (temp != null && position != 0) {
            temp = temp.next;
            position -= 1;
        }
        return temp;
    }

    public void print() {
        Node head = this;
        System.out.print("null <- ");
        Node temp = head;
        while (temp != null) {
            if (temp.next == null) {
                System.out.print("["+temp.song+"]"+" -> ");
                break;
            }
            System.out.print("["+temp.song+"]"+" -> ");
            temp = temp.next;
        }
        System.out.println("null");
    }

    public void printBack() {
        Node tail = getTail();
        System.out.print("null <- ");
        Node temp = tail;
        while (temp != null) {
            if (temp.previous == null) {
                System.out.print("["+temp.song+"]"+" -> ");
                break;
            }
            System.out.print("["+temp.song+"]"+" -> ");
            temp = temp.previous;
        }
        System.out.println("null");
    }

    public String toString() {
        return this.song.toString();
    }
}
