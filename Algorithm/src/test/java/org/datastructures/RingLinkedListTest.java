package org.datastructures;

import org.junit.jupiter.api.Test;

import java.util.List;

import static org.junit.jupiter.api.Assertions.*;

class RingLinkedListTest {

    @Test
    void findAll() {
        RingLinkedList list = new RingLinkedList();
        list.buildRingLinkedList(5);
        List<RingNode> nodeList = list.findAll();
        System.out.println(nodeList);
    }

    @Test
    void testJosepfu(){
        RingLinkedList list = new RingLinkedList();
        list.buildRingLinkedList(5);
        List<RingNode> josepfu = list.josepfu(1, 2, 5);
        System.out.println(josepfu);
    }
}