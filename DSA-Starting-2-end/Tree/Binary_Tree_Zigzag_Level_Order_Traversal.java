
package Tree;

import java.util.*;

public class Binary_Tree_Zigzag_Level_Order_Traversal {

    static class Node {
        int data;
        Node left, right;

        Node(int data) {
            this.data = data;
            left = right = null;
        }
    }

    public static ArrayList<Integer> zigZagTraversal(Node root) {

        ArrayList<Integer> result = new ArrayList<>();

        if (root == null) {
            return result;
        }

        Queue<Node> q = new LinkedList<>();
        q.offer(root);

        boolean leftToRight = true;

        while (!q.isEmpty()) {

            int size = q.size();

            ArrayList<Integer> level = new ArrayList<>();

            for (int i = 0; i < size; i++) {

                Node curr = q.poll();

                if (leftToRight) {
                    level.add(curr.data);
                } else {
                    level.add(0, curr.data);
                }

                if (curr.left != null) {
                    q.offer(curr.left);
                }

                if (curr.right != null) {
                    q.offer(curr.right);
                }
            }

            result.addAll(level);

            leftToRight = !leftToRight;
        }

        return result;
    }

    public static void main(String[] args) {

        /*
                 1
                / \
               2   3
              / \ / \
             4  5 6  7
        */

        Node root = new Node(1);

        root.left = new Node(2);
        root.right = new Node(3);

        root.left.left = new Node(4);
        root.left.right = new Node(5);

        root.right.left = new Node(6);
        root.right.right = new Node(7);

        ArrayList<Integer> ans = zigZagTraversal(root);

        System.out.println("Zigzag Traversal: " + ans);
    }
}
