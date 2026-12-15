package Binary_SearchTree;

import java.util.*;

public class Root_To_Leaf {

    static class Node {
        int data;
        Node left, right;

        Node(int data) {
            this.data = data;
        }
    }

    public static Node insert(Node root, int val) {
        if (root == null)
            return new Node(val);
        if (val < root.data)
            root.left = insert(root.left, val);
        else
            root.right = insert(root.right, val);
        return root;
    }

    public static void printPath(ArrayList<Integer> path) {
        for (int i = 0; i < path.size(); i++) {
            System.out.print(path.get(i) + "->");
        }
        System.out.println("Null");
    }

    public static void rootToLeaf(Node root, ArrayList<Integer> path) {
        if (root == null)
            return;

        path.add(root.data);

        // Leaf node mil gaya
        if (root.left == null && root.right == null) {
            printPath(path);
        }

        rootToLeaf(root.left, path);
        rootToLeaf(root.right, path);

        path.remove(path.size() - 1); // Backtrack
    }

    public static void main(String[] args) {
        /*
         * 8
         * / \
         * 5 10
         * / \ \
         * 3 6 11
         * / \ \
         * 1 4 14
         * 
         */
        int[] values = { 8, 5, 3, 1, 4, 6, 10, 11, 14 };
        Node root = null;

        for (int i = 0; i < values.length; i++) {
            root = insert(root, values[i]);
        }

        rootToLeaf(root, new ArrayList<>());
    }
}
