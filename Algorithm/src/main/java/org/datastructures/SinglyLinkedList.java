package org.datastructures;

import java.util.ArrayList;
import java.util.List;

public class SinglyLinkedList {

    // 初始化头节点,不存放具体数据
    private final HeroNode head = new HeroNode(0, "", "");

    /**
     * 将元素添加到链表末尾
     * @param node: 需要添加的节点
     */
    public void add(HeroNode node) {
        // 因为head节点不能更改，所以我们需要一个temp节点来辅助便利
        HeroNode temp = head;
        while (temp.next != null) {
            temp = temp.next;
        }
        temp.next = node;
    }

    /**
     *
     * @return: 返回的节点内容
     */
    public List<HeroNode> getList() {
        List<HeroNode> list = new ArrayList<>();
        HeroNode temp = head.next;
        while (temp != null) {
            list.add(temp);
            temp = temp.next;
        }
        return list;
    }

    /**
     * 按照编号顺序添加
     * @param node: 需要加入的节点
     */
    public void addNodeByOrder(HeroNode node) {
        HeroNode temp = head;
        while (true){
            if (temp.next == null){
                temp.next = node;
                break;
            }
            if (temp.next.id > node.id){
                node.next = temp.next;
                temp.next = node;
                break;
            }else if (temp.next.id == node.id){
                break;
            }
            temp = temp.next;
        }
    }

    /**
     *
     * @param node: 需要修改的节点
     * @return: 成功返回true, 失败返回false
     */
    public boolean modify(HeroNode node) {
        HeroNode temp = head;
        if (temp.next == null){
            return false;
        }
        while (temp.next != null){
            if (temp.next.id == node.id){
                temp.next.name = node.name;
                temp.next.nickName = node.nickName;
                return true;
            }
            temp = temp.next;
        }
        return false;
    }

    /**
     *
     * @param node: 待删除的节点
     * @return: 删除成功返回true，删除失败返回false
     */
    public boolean delete(HeroNode node) {
        HeroNode temp = head;
        if (temp.next == null){
            return false;
        }
        while (temp.next != null){
            if (temp.next.id == node.id){
                temp.next = temp.next.next;
                return true;
            }
            temp = temp.next;
        }
        return false;
    }

    /**
     *
     * @return: 当前链表节点个数
     */
    public int size() {
        int size = 0;
        HeroNode temp = head;
        while (temp.next != null){
            temp = temp.next;
            size++;
        }
        return size;
    }

    /**
     *
     * @return: 反转后的节点
     */
    public void reverse() {
        if (head.next == null || head.next.next == null){
            return;
        }
        HeroNode reversedNode = new HeroNode(0,"","");
        HeroNode cur = head.next;
        HeroNode next;// 指向当前节点的下一个节点
        while (cur != null){
            next = cur.next; // 暂时保存当前节点的下一个节点，因为后面需要使用
            cur.next = reversedNode.next; // 将 cur 的下一个节点指向新链表的最前端
            reversedNode.next = cur;
            cur = next;
        }
        head.next = reversedNode.next;
    }

}

class HeroNode {
    public int id;
    public String name;
    public String nickName;
    public HeroNode next;

    public HeroNode(int id, String name, String nickName) {
        this.id = id;
        this.name = name;
        this.nickName = nickName;
    }

    @Override
    public String toString() {
        return "HeroNode [id=" + id + ", name=" + name + ", nickName=" + nickName + "]";
    }
}