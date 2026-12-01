package org.tree.binarytree;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

/**
 * 平衡二叉树（AVL‑Tree） 是一棵二叉搜索树 (BST)，并且满足平衡条件：
 * 1、任意一个节点，它左右两棵子树的高度差（平衡因子）的绝对值 ≤ 1。
 * 2、平衡因子 = 左子树高度 − 右子树高度，取值只能是 -1、0、1
 */
@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class BalanceBinaryTree {
    private Tree root;

    public void add(Tree node) {
        if (root == null) {
            root = node;
        } else {
            root.addNode(node);
        }
        //当添加完节点后，如果 右子树高度-左子树高度 > 1  -->左旋转
    }

    public void preorder() {
        if (this.root != null) {
            TreeTraversal.preOrderTraversal(this.root);
        }
    }

    public void inorder() {
        if (this.root != null) {
            TreeTraversal.inOrderTraversal(this.root);
        }
    }

    public void postorder() {
        if (this.root != null) {
            TreeTraversal.postOrderTraversal(this.root);
        }
    }


    public Tree preOrderSearch(Tree root, int value) {
        //递归终止：空节点
        if (root == null) {
            return null;
        }
        //根节点匹配
        if (root.getValue() == value) {
            return root;
        }
        //先向左递归查找
        Tree result = preOrderSearch(root.getLeft(), value);
        //左子树没找到，才向右查找
        if (result == null) {
            result = preOrderSearch(root.getRight(), value);
        }
        return result;
    }

    public Tree inOrderSearch(Tree root, int value) {
        if (root == null) {
            return null;
        }
        Tree result;
        result = preOrderSearch(root.getLeft(), value);

        if (root.getValue() == value) {
            return root;
        }
        if (result == null) {
            result = preOrderSearch(root.getRight(), value);

        }
        return result;
    }

    public Tree postOrderSearch(Tree root, int value) {
        if (root == null) {
            return null;
        }
        Tree result;

        result = preOrderSearch(root.getLeft(), value);

        if (result == null) {
            result = preOrderSearch(root.getRight(), value);

        }
        if (root.getValue() == value) {
            return root;
        }
        return result;

    }

    /**
     * 删除值为value的节点，连带该节点下所有子树一起删除
     * @param root 树的根节点
     * @param value 待删除节点的值
     * @return 返回新树根（如果删掉的是原来的根，就返回null）
     */
    public Tree removeTreeNode(Tree root, int value) {
        // 空节点
        if (root == null) {
            return null;
        }
        // 当前节点就是要删的节点，直接返回null，切断整个子树
        if (root.getValue() == value) {
            return null;
        }
        // 递归左右，接收新的子节点引用
        root.setLeft(removeTreeNode(root.getLeft(), value));
        root.setRight(removeTreeNode(root.getRight(), value));
        return root;
    }

    /**
     * 左旋转至平衡二叉树
     * @param tree:原树结构
     */
    public void leftRotate(Tree tree){
        //创建新的节点，以当前节点的值
        Tree newTree = new Tree(tree.getValue());
        //把新的节点的左子节点设置成当前节点的左子节点
        newTree.setLeft(tree.getLeft());
        //把新的节点的右子节点设置成当前节点的右子节点的左子节点
        newTree.setRight(tree.getRight().getLeft());
        //把当前节点的值设置为右子节点的值
        tree.setValue(tree.getRight().getValue());
        //把当前节点的右子节点设置成右子节点的右子节点
        tree.setRight(tree.getRight().getRight());
        //把当前节点的左子节点设置成新的节点
        tree.setLeft(newTree);


    }
}
