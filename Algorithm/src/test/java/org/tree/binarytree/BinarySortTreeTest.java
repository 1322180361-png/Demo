package org.tree.binarytree;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class BinarySortTreeTest {

    @Test
    void add() {
        int[] arr = new int[]{7,3,10,12,5,1,9};
        BinarySortTree binarySortTree = new BinarySortTree();
        for (int j : arr) {
            binarySortTree.add(new Tree(j));
        }
        binarySortTree.inorder();
    }
}