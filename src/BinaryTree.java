/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */

/**
 *
 * @author vrund
 */
public class BinaryTree {

    // Node structure
    static class Node {
        int value;
        Node left, right;

        public Node(int item) {
            value = item;
            left = right = null;
        }
    }

    Node root;

    // Implement this method – Use recursion
    public int findMax(Node root) {
        // 1) Base case: if subtree is empty
        if (root == null) {
            return Integer.MIN_VALUE;
        }

        // 2) Recursive case: find max in left and right subtrees
        int leftMax = findMax(root.left);
        int rightMax = findMax(root.right);

        // 3) Combine results: max of (root, leftMax, rightMax)
        return Math.max(root.value, Math.max(leftMax, rightMax));
    }

    public static void main(String[] args) {
        BinaryTree tree = new BinaryTree();
        tree.root = new Node(10);
        tree.root.left = new Node(20);
        tree.root.right = new Node(5);
        tree.root.left.left = new Node(30);
        tree.root.left.right = new Node(25);
        tree.root.right.right = new Node(50);

        System.out.println("Maximum value in the tree: " + tree.findMax(tree.root));
    }
}
