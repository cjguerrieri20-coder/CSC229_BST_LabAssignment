package com.mycompany.csc229_bst_example;
/**
 *
 * @author MoaathAlrajab
 */
import java.util.LinkedList;
import java.util.Queue;

public class BinarySearchTree {
    private BstNode root;

    public boolean isEmpty() {
        return (this.root == null);
    }

    public void insert(Integer data) {

        System.out.print("[input: " + data + "]");
        if (root == null) {
            this.root = new BstNode(data);
            System.out.println(" -> inserted: " + data);
            return;
        }
        insertNode(this.root, data);
        System.out.print(" -> inserted: " + data);
        System.out.println();
    }

    private BstNode insertNode(BstNode root, Integer data) {

        BstNode tmpNode = null;
        System.out.print(" ->" + root.getData());
        if (root.getData() >= data) {
            System.out.print(" [L]");
            if (root.getLeft() == null) {
                root.setLeft(new BstNode(data));
                return root.getLeft();
            } else {
                tmpNode = root.getLeft();
            }
        } else {
            System.out.print(" [R]");
            if (root.getRight() == null) {
                root.setRight(new BstNode(data));
                return root.getRight();
            } else {
                tmpNode = root.getRight();
            }
        }
        return insertNode(tmpNode, data);
    }

    public void inOrderTraversal() {
        doInOrder(this.root);
    }

    private void doInOrder(BstNode root) {
        // ToDo 1: complete InOrder Traversal
        if (root == null) {
            return;
        }
        doInOrder(root.getLeft());
        System.out.print(" -> " + root.getData());
        doInOrder(root.getRight());
    }

    public void preOrderTraversal() {
        doPreOrder(this.root);
    }

    private void doPreOrder(BstNode root) {
        // ToDo 2: complete the pre-order traversal
        if (root == null) {
            return;
        }
        System.out.print(root.getData() + " ");
        doPreOrder(root.getLeft());
        doPreOrder(root.getRight());
    }

    public Integer findHeight() {
        // ToDo 3: Find the height of a tree
        return findHeightHelper(this.root);
    }

    private Integer findHeightHelper(BstNode root) {
        if (root == null) {
            return -1;
        }
        return 1 + Math.max(findHeightHelper(root.getLeft()), findHeightHelper(root.getRight()));
    }

    public int getDepth(BstNode node) {
        // ToDo 4: complete getDepth of a node
        if (node == null) {
            return -1;
        }
        return getDepthHelper(this.root, node, 0);
    }

    private int getDepthHelper(BstNode current, BstNode target, int depth) {
        if (current == null) {
            return -1;
        }
        if (current == target || current.getData().equals(target.getData())) {
            return depth;
        }
        if (current.getData() >= target.getData()) {
            return getDepthHelper(current.getLeft(), target, depth + 1);
        } else {
            return getDepthHelper(current.getRight(), target, depth + 1);
        }
    }

    public void print() {
        System.out.println("\n==== BST Print ===== \n");
        print("", root, false);
    }

    private void print(String prefix, BstNode node, boolean isLeft) {
        // ToDo 5: complete the print of the BST
        if (node != null) {
            System.out.println(prefix + (isLeft ? "|-- " : "\\-- ") + node.getData());
            print(prefix + (isLeft ? "|   " : "    "), node.getLeft(), true);
            print(prefix + (isLeft ? "|   " : "    "), node.getRight(), false);
        }
    }
}