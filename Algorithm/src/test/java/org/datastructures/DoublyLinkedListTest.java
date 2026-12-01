package org.datastructures;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class DoublyLinkedListTest {

    @Test
    void testAdd() {
        DoublyLinkedList list = new DoublyLinkedList();
        list.add(Node.builder().data(1).name("S").build());
        list.add(Node.builder().data(3).name("H").build());
        list.add(Node.builder().data(5).name("L").build());
        System.out.println(list.getList());
        list.delete(Node.builder().data(1).name("S").build());
        list.delete(Node.builder().data(5).name("L").build());
        System.out.println(list.getList());
    }
}