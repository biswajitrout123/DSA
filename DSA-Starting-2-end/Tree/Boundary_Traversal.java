import java.util.*;

public class Boundary_Traversal {

    static class Node {
        int data;
        Node left, right;

        Node(int val) {
            data = val;
            left = right = null;
        }
    }

    public static void main(String[] args) {
        
        Node root = new Node(1);

        root.left = new Node(2);
        root.right = new Node(3);

        root.left.left = new Node(4);

        root.right.left = new Node(6);
        root.right.right = new Node(7);

        root.left.left.left = new Node(8);
        root.left.left.right = new Node(9);

        ArrayList<Integer> ans = boundaryTraversal(root);

        System.out.println(ans);
    }

    static boolean isLeaf(Node root) {
        return root.left == null && root.right == null;
    }

    static void addLeftBoundary(Node root, ArrayList<Integer> ans) {

        Node curr = root.left;

        while (curr != null) {

            if (!isLeaf(curr)) {
                ans.add(curr.data);
            }

            if (curr.left != null) {
                curr = curr.left;
            } else {
                curr = curr.right;
            }
        }
    }

    static void addLeaves(Node root, ArrayList<Integer> ans) {

        if (root == null)
            return;

        if (isLeaf(root)) {
            ans.add(root.data);
            return;
        }

        addLeaves(root.left, ans);
        addLeaves(root.right, ans);
    }

    static void addRightBoundary(Node root, ArrayList<Integer> ans) {

        Node curr = root.right;

        ArrayList<Integer> temp = new ArrayList<>();

        while (curr != null) {

            if (!isLeaf(curr)) {
                temp.add(curr.data);
            }

            if (curr.right != null) {
                curr = curr.right;
            } else {
                curr = curr.left;
            }
        }

        for (int i = temp.size() - 1; i >= 0; i--) {
            ans.add(temp.get(i));
        }
    }

    static ArrayList<Integer> boundaryTraversal(Node root) {

        ArrayList<Integer> ans = new ArrayList<>();

        if (root == null)
            return ans;

        if (!isLeaf(root)) {
            ans.add(root.data);
        }

        addLeftBoundary(root, ans);
        addLeaves(root, ans);
        addRightBoundary(root, ans);

        return ans;
    }
}
