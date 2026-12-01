package com.eldoria.game.dsa;

public class GameNode<T> {
    public T data;
    public GameNode<T> next;

    public GameNode(T data) {
        this.data = data;
        this.next = null;
    }
}
