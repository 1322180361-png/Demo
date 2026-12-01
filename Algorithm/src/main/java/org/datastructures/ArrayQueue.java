package org.datastructures;

import java.util.NoSuchElementException;

public class ArrayQueue {
    private int maxSize; // 最大容量
    private int front; // 头指针
    private int rear; // 尾指针
    private int[] arr; // 数组

    public ArrayQueue(int maxSize) {
        this.maxSize = maxSize;
        arr = new int[maxSize];
        front = -1;
        rear = -1;
    }

    public boolean isEmpty() {
        return front == rear;
    }

    public boolean isFull() {
        return rear == maxSize - 1;
    }

    public boolean add(int val) {
        if (isFull()) {
            return false;
        } else {
            rear++;
            arr[rear] = val;
            return true;
        }
    }

    public int get() {
        if (isEmpty()) {
            throw new NoSuchElementException("Queue is empty");
        }
        front++;
        return arr[front];
    }

    public int[] getAll() {
        if (isEmpty()) {
            throw new NoSuchElementException("Queue is empty");
        }
        return arr;
    }

}
