package org.datastructures;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.util.ArrayList;
import java.util.List;

public class DoublyLinkedList {
    private  Node head = new Node();
    /**
     *
     * @return: 返回的节点内容
     */
    public List<Node> getList() {
        List<Node> list = new ArrayList<>();
        Node temp = head.next;
        while (temp != null) {
            list.add(temp);
            temp = temp.next;
        }
        return list;
    }

    /**
     * 将元素添加到链表末尾
     * @param node: 需要添加的节点
     */
    public void add(Node node) {
        // 因为head节点不能更改，所以我们需要一个temp节点来辅助便利
        Node temp = head;
        while (temp.next != null) {
            temp = temp.next;
        }
        temp.next = node;
        node.prev = temp;
    }


    /**
     *
     * @param node: 待删除的节点
     * @return: 删除成功返回true，删除失败返回false
     */
    public boolean delete(Node node) {

        if (head.next == null){
            return false;
        }
        Node temp = head.next;
        while (temp != null){
            if (temp.data == node.data){
                temp.prev.next = temp.next;
                if (temp.next != null){
                    temp.next.prev = temp.prev;
                }
                return true;
            }
            temp = temp.next;
        }
        return false;
    }
}
@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
class Node{
    int data;
    Node next;
    Node prev;
    String name;

    @Override
    public String toString() {
        return "Node{" +
                "data=" + data +
                ", name='" + name + '\'' +
                '}';
    }
}
