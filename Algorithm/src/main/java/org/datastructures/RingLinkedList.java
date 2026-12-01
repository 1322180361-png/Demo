package org.datastructures;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.util.ArrayList;
import java.util.List;

public class RingLinkedList {
    private RingNode head;

    /**
     * 根据输入数据，构建环形链表
     *
     * @param numbers: 需要构建环形链表的节点个数
     */
    public void buildRingLinkedList(int numbers) {
        if (numbers <= 0) {
            return;
        }
        RingNode current = null; // 辅助指针，帮助构建环形链表
        for (int i = 1; i <= numbers; i++) {
            RingNode newNode = RingNode.builder().data(i).build();
            if (head == null) {
                head = newNode;
                head.setNext(head);
                current = head;
            } else {
                current.setNext(newNode);
                newNode.setNext(head);
                current = newNode;
            }
        }
    }

    public List<RingNode> findAll() {
        List<RingNode> list = new ArrayList<>();
        if (head == null) {
            return list;
        }
        RingNode current = head;
        do {
            list.add(current);
            current = current.getNext();
        } while (current != head);
        return list;
    }

    /**
     *
     * @param start:从哪个节点开始
     * @param countNum:每次数多少下
     * @param numbers:        一共有多少节点
     */
    public List<RingNode> josepfu(int start, int countNum, int numbers) {
        List<RingNode> list = new ArrayList<>();
        if (start > numbers || head == null || start < 1) {
            return list;
        }
        RingNode first = head;
        // 报数前，先让first指针移动到开始的位置
        for (int i = 1; i < start; i++) {
            first = first.getNext();
        }
        RingNode helper = first;// 让辅助指针指向开始位置的后一个位置
        while (helper.getNext() != head) {
            helper = helper.getNext();
        }
        while (helper != first) {
            for (int i = 1; i < countNum; i++) {
                helper = helper.getNext();
                first = first.getNext();
            }
            list.add(first);
            helper.setNext(first.getNext());
            first = first.getNext();
        }
        list.add(helper);
        return list;
    }

}

@AllArgsConstructor
@NoArgsConstructor
@Data
@Builder
class RingNode {
    private int data;
    private RingNode next;

    @Override
    public String toString() {
        return "RingNode{" +
                "data=" + data +
                '}';
    }
}
