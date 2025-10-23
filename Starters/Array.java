package Starters;

interface Stack<T> {
    T peek();
    T pop();
    boolean push(T x);
}
public class Array<T> {
    private int size;
    private T item;
    private int index;
    private Stack<T> left;
    private Stack<T> right;

    public boolean at(int index, T item) {
        if (index > size) {
            return false;
        }
        if (this.index == index) {
            this.item = item;
        } else if (index == size) {

        }
    }
    public T at(int index) {
        return null;
    }
    public int length() {
        return size;
    }
}
