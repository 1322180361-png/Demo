package org.tree.binarytree;

/**
 * 二叉排序树：对于二叉排序树的任何一个非叶子节点，要求左子节点比当前节点的值小，右子节点比当前节点的值大
 */
public class BinarySortTree {
    private Tree root;

    public void add(Tree node) {
        if (root == null) {
            root = node;
        } else {
            root.addNode(node);
        }
    }

    public void inorder() {
        if (root == null) {
            return;
        }
        TreeTraversal.inOrderTraversal(root);
    }
}
