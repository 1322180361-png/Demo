package org.tree.binarytree;

import lombok.Data;


@Data
public class Tree {
    private Tree left;
    private Tree right;
    private Integer value;

    public Tree(int value) {
        this.value = value;
    }

    //按照二叉排序树的要求添加
    public void addNode(Tree node) {
        if (node == null) {
            return;
        }
        if (node.getValue() < this.getValue()) {
            if (this.getLeft() == null) {
                this.setLeft(node);
            } else {
                this.getLeft().addNode(node);
            }
        } else {
            if (this.getRight() == null) {
                this.setRight(node);
            } else {
                this.getRight().addNode(node);
            }
        }
    }

    /**
     * 返回以当前节点为根节点的树高度
     *
     * @param tree
     * @return: 节点的高度
     */
    public int treeHeight(Tree tree) {
        // 递归终止条件：空节点高度0
        if (tree == null) {
            return 0;
        }
        int leftHeight = treeHeight(tree.left);
        int rightHeight = treeHeight(tree.right);
        // 当前节点高度 = 左右子树较大高度 + 1（加上自己）
        return Math.max(leftHeight, rightHeight) + 1;
    }

    /**
     * 返回左子树的高度
     * @param tree
     * @return
     */
    public int leftHeight(Tree tree){
        if (tree.left == null){
            return 0;
        }
        return treeHeight(tree.left);

    }

    /**
     * 返回右子树的高度
     * @param tree
     * @return
     */
    public int rightHeight(Tree tree){
        if (tree.right == null){
            return 0;
        }
        return treeHeight(tree.right);

    }
}
