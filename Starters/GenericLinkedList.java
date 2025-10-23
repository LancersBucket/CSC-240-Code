package Starters;

public class GenericLinkedList {
    public static void main(String[] args) {
        Node<Integer> list = new Node<Integer>();
        list.value = 1;
        list.next = new Node<Integer>();
        list.next.value = 2;
        list.next.next = new Node<Integer>();
        list.next.next.value = 3;
        
        DoubleNode<Integer> one = new DoubleNode<>();
        DoubleNode<Integer> two = new DoubleNode<>();
        DoubleNode<Integer> three = new DoubleNode<>();
        one.value = 1;
        two.value = 2;
        three.value = 3;

        one.next = two;
        two.next = three;
        three.prev = two;
        two.prev = one;
    }
}

class Node<T> {
    public Node<T> next;
    public T value;
}

class DoubleNode<T> extends Node<T> {
    public Node<T> prev;
}
