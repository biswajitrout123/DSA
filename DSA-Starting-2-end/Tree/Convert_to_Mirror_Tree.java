public class Convert_to_Mirror_Tree {

    static class Node {
        int data;
        Node left, right;

        Node(int data) {
            this.data = data;
            left = right = null;
        }
    }

    public static Node mirror(Node root) {

        if (root == null) {
            return null;
        }

        // Swap left and right subtrees
        Node temp = root.left;
        root.left = root.right;
        root.right = temp;

        // Recursively mirror left and right subtrees
        mirror(root.left);
        mirror(root.right);

        return root;
    }

    // Inorder traversal
    public static void inorder(Node root) {
        if (root == null) {
            return;
        }

        inorder(root.left);
        System.out.print(root.data + " ");
        inorder(root.right);
    }

    public static void main(String[] args) {

        Node root = new Node(1);
        root.left = new Node(2);
        root.right = new Node(3);
        root.left.left = new Node(4);
        root.left.right = new Node(5);

        System.out.println("Original Tree (Inorder):");
        inorder(root);

        mirror(root);

        System.out.println("\nMirror Tree (Inorder):");
        inorder(root);
    }
}
