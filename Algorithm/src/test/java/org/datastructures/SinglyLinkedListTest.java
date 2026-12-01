package org.datastructures;

import org.junit.jupiter.api.Test;

import java.util.List;

import static org.junit.jupiter.api.Assertions.*;

class SinglyLinkedListTest {
    @Test
    public void testAdd() {
        SinglyLinkedList list = new SinglyLinkedList();
        list.add(new HeroNode(1,"zhangSan","ZS"));
        list.add(new HeroNode(2,"wangSan","WS"));
        List<HeroNode> nodes = list.getList();
        System.out.println(nodes);
    }

    @Test
    public void testAddByOrder() {
        SinglyLinkedList list = new SinglyLinkedList();
        list.add(new HeroNode(1,"zhangSan","ZS"));
        list.add(new HeroNode(5,"wangSan","WS"));
        list.add(new HeroNode(3,"wangSan","WS"));
        List<HeroNode> nodes = list.getList();
        System.out.println(nodes);
        list.addNodeByOrder(new HeroNode(2,"liSi","LS"));
        List<HeroNode> nodes2 = list.getList();
        System.out.println(nodes2);

        list.addNodeByOrder(new HeroNode(6,"wangEr","WE"));
        List<HeroNode> nodes3 = list.getList();
        System.out.println(nodes3);
        list.modify(new HeroNode(2,"wangWu","WW"));
        System.out.println(list.getList());
        list.modify(new HeroNode(11,"wangWu","WW"));
        System.out.println(list.getList());
        list.delete(new HeroNode(2,"wangWu","WW"));
        System.out.println(list.getList());
        System.out.println(list.size());
        list.reverse();
        System.out.println(list.getList());
    }

}