package com.eldoria.game.dsa;

public class LinkedListQueue<T> {
    private GameNode<T> front;
    private GameNode<T> rear;
    private int size;

    public LinkedListQueue() {
        this.front = null;
        this.rear = null;
        this.size = 0;
    }

    public boolean isEmpty() {
        return size == 0;
    }

    public int size() {
        return size;
    }
}
