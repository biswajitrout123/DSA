import java.util.*;

public class Top_View_of_Binary_Tree {

    static class Node {
        int data;
        Node left, right;

        Node(int val) {
            data = val;
            left = right = null;
        }
    }

    static class Pair {
        Node node;
        int hd;

        Pair(Node node, int hd) {
            this.node = node;
            this.hd = hd;
        }
    }

    static ArrayList<Integer> topView(Node root) {

        ArrayList<Integer> result = new ArrayList<>();

        if (root == null) {
            return result;
        }

        Queue<Pair> q = new LinkedList<>();
        TreeMap<Integer, Integer> map = new TreeMap<>();

        q.offer(new Pair(root, 0));

        while (!q.isEmpty()) {

            Pair curr = q.poll();

            Node node = curr.node;
            int hd = curr.hd;

            // Store only the first node at each HD
            if (!map.containsKey(hd)) {
                map.put(hd, node.data);
            }

            // Left child: HD - 1
            if (node.left != null) {
                q.offer(new Pair(node.left, hd - 1));
            }

            // Right child: HD + 1
            if (node.right != null) {
                q.offer(new Pair(node.right, hd + 1));
            }
        }

        // Get values from leftmost HD to rightmost HD
        for (int value : map.values()) {
            result.add(value);
        }

        return result;
    }

    public static void main(String[] args) {

        Node root = new Node(10);

        root.left = new Node(20);
        root.right = new Node(30);

        root.left.left = new Node(40);
        root.left.right = new Node(60);

        root.right.left = new Node(90);
        root.right.right = new Node(100);

        System.out.println("Top View: " + topView(root));
    }
}
