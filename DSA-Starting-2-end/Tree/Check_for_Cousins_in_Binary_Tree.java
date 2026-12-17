import java.util.*;

public class Check_for_Cousins_in_Binary_Tree {

    static class Node {
        int data;
        Node left, right;

        Node(int data) {
            this.data = data;
            left = right = null;
        }
    }

    public static boolean isCousins(Node root, int a, int b) {

        if (root == null) {
            return false;
        }

        Queue<Node> q = new LinkedList<>();
        q.add(root);

        while (!q.isEmpty()) {

            int size = q.size();

            Node parentA = null;
            Node parentB = null;

            for (int i = 0; i < size; i++) {

                Node curr = q.remove();

                if (curr.left != null) {

                    if (curr.left.data == a) {
                        parentA = curr;
                    }

                    if (curr.left.data == b) {
                        parentB = curr;
                    }

                    q.add(curr.left);
                }

                if (curr.right != null) {

                    if (curr.right.data == a) {
                        parentA = curr;
                    }

                    if (curr.right.data == b) {
                        parentB = curr;
                    }

                    q.add(curr.right);
                }
            }

            // Both nodes found at the same level
            if (parentA != null && parentB != null) {
                return parentA != parentB;
            }

            // Only one node found at this level
            if (parentA != null || parentB != null) {
                return false;
            }
        }

        return false;
    }

    public static void main(String[] args) {

        Node root = new Node(1);
        root.left = new Node(2);
        root.right = new Node(3);

        root.left.left = new Node(4);
        root.right.right = new Node(5);

        int a = 4;
        int b = 5;

        System.out.println(isCousins(root, a, b));
    }
}
