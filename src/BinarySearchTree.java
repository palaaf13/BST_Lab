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
        if (root != null) {
            doInOrder(root.getLeft());
            System.out.print(root.getData() + " ");
            doInOrder(root.getRight());
        }
    }
    public void preOrderTraversal() {
        doPreOrder(this.root);
        // ToDo 2: complete the pre-order travesal . 
    }
    private void doPreOrder(BstNode root) {
        if (root != null) {
            System.out.print(root.getData() + " ");
            doPreOrder(root.getLeft());
            doPreOrder(root.getRight());
        }
    }

    public Integer findHeight() {

        // ToDo 3: Find the height of a tree
        return calculateHeight(this.root);
    }
    private Integer calculateHeight(BstNode node) {
        if (node == null) {
            return -1; // Height of an empty tree/subtree is -1
        }
        int leftHeight = calculateHeight(node.getLeft());
        int rightHeight = calculateHeight(node.getRight());
        return Math.max(leftHeight, rightHeight) + 1;
    }



    public int getDepth(BstNode node) {
        //ToDo 4: complete getDepth of a node
        if (root == null || node == null) {
            return -1;
        }
        return calculateDepthRecursive(root, node, 0);
    }
    private int calculateDepthRecursive(BstNode current, BstNode target, int currentDepth) {
        if (current == null) {
            return -1; // Node not found
        }
        if (current == target) {
            return currentDepth; // Target found
        }

        int leftResult = calculateDepthRecursive(current.getLeft(), target, currentDepth + 1);
        if (leftResult != -1) {
            return leftResult;
        }

        return calculateDepthRecursive(current.getRight(), target, currentDepth + 1);
    }


    public void print() {
        System.out.println("\n==== BST Print ===== \n");

        // ToDo 5: complete the print of the BST
        if (root == null) {
            System.out.println("Tree is empty.");
            return;
        }

        Queue<BstNode> queue = new LinkedList<>();
        queue.add(root);

        while (!queue.isEmpty()) {
            int levelSize = queue.size();
            for (int i = 0; i < levelSize; i++) {
                BstNode current = queue.poll();
                System.out.print(current.getData() + " ");

                if (current.getLeft() != null) {
                    queue.add(current.getLeft());
                }
                if (current.getRight() != null) {
                    queue.add(current.getRight());
                }
            }
            System.out.println(); // Move to the next line for the next level
        }
    }


}
