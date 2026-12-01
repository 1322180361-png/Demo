package org.datastructures;

import org.junit.jupiter.api.Test;

import java.util.Arrays;

import static org.junit.jupiter.api.Assertions.*;

class ArrayQueueTest {
    @Test
    void enqueue() {
        ArrayQueue arrayQueue = new ArrayQueue(4);
        arrayQueue.add(1);
        arrayQueue.add(2);
        arrayQueue.add(3);
        System.out.println(Arrays.toString(arrayQueue.getAll()));
        System.out.println(arrayQueue.get());
        System.out.println(Arrays.toString(arrayQueue.getAll()));
        System.out.println(arrayQueue.get());
        arrayQueue.add(12);
        System.out.println(Arrays.toString(arrayQueue.getAll()));
        arrayQueue.add(13);
        System.out.println(Arrays.toString(arrayQueue.getAll()));



    }

}