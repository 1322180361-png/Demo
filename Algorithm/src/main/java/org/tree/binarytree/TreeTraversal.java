package org.tree.binarytree;


public class TreeTraversal {
    public static void preOrderTraversal(Tree root) {
        if (root == null) {
            return;
        }
        System.out.println(root.getValue());
        if (root.getLeft() != null) {
            preOrderTraversal(root.getLeft());
        }
        if (root.getRight() != null) {
            preOrderTraversal(root.getRight());
        }

    }

    public static void inOrderTraversal(Tree root) {
        if (root == null) {
            return;
        }
        if (root.getLeft() != null) {
            inOrderTraversal(root.getLeft());
        }
        System.out.println(root.getValue());
        if (root.getRight() != null) {
            inOrderTraversal(root.getRight());
        }

    }

    public static void postOrderTraversal(Tree root) {
        if (root == null) {
            return;
        }
        if (root.getLeft() != null) {
            preOrderTraversal(root.getLeft());
        }
        if (root.getRight() != null) {
            preOrderTraversal(root.getRight());
        }
        System.out.println(root.getValue());


    }
}
