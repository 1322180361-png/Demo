package org.tree.binarytree;

import org.junit.jupiter.api.BeforeAll;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import java.util.*;

import static org.junit.jupiter.api.Assertions.*;

class BinaryTreeTest {
    BinaryTree binaryTree;

    @BeforeEach
    void before() {
        Tree root = new Tree(1);
        Tree tree2 = new Tree(2);
        Tree tree3 = new Tree(3);
        Tree tree4 = new Tree(4);
        root.setLeft(tree2);
        root.setRight(tree3);
        tree3.setRight(tree4);
        binaryTree = new BinaryTree(root);


    }

    @Test
    void preorder() {
        binaryTree.preorder();
    }

    @Test
    void inorder() {
        binaryTree.inorder();
    }

    @Test
    void postorder() {
        binaryTree.postorder();
    }

    @Test
    void preOrderSearch() {
        Tree tree = binaryTree.preOrderSearch(binaryTree.getRoot(), 1);
        System.out.println(tree);
    }

    @Test
    void inOrderSearch() {
        Tree tree = binaryTree.inOrderSearch(binaryTree.getRoot(), 1);
        System.out.println(tree);
    }

    @Test
    void postOrderSearch() {
        Tree tree = binaryTree.postOrderSearch(binaryTree.getRoot(), 9);
        System.out.println(tree);
    }

    @Test
    void remove() {
        Tree tree = binaryTree.removeTreeNode(binaryTree.getRoot(), 3);
        System.out.println(tree);
    }

    @Test
    void test() {
        int[] arr = new int[]{1, 2, 3, 4, 3, 6, 7};
        System.out.println(this.maxProfit(arr));;
        ;
    }

    public int maxProfit(int[] prices) {
        int  minPx = Integer.MAX_VALUE;
        int maxPx = 0;
        for (int i = 0;i < prices.length;i++){
            if (prices[i] < minPx){
                minPx = prices[i];
            }else if ((prices[i] - minPx) > maxPx){
                maxPx = prices[i] - minPx;
            }
        }
        return maxPx;
    }
}