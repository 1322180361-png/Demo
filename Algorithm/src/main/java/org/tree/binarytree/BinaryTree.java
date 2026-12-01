package org.tree.binarytree;

import lombok.Builder;
import lombok.Data;

@Data
@Builder
public class BinaryTree {
    private Tree root;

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

}
