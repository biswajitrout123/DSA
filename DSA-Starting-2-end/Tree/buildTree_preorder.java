package Tree;

import java.util.LinkedList;
import java.util.Queue;

public class buildTree_preorder {
    static class Node {
        int data;
        Node left;
        Node right;

        Node(int data) {
            this.data = data;
            this.left = null;
            this.right = null;
        }
    }

    static class BinaryTree {
        static int idx = -1;

        public static Node buildTree(int nodes[]) {
            idx++;
            if (nodes[idx] == -1) {
                return null;
            }

            Node newNode = new Node(nodes[idx]);
            newNode.left = buildTree(nodes);
            newNode.right = buildTree(nodes);
            return newNode;
        }
    }

    // PREORDER - TRAVERSAL

    public static void preorder(Node root) {
        // STEP - 1 : PRINT ROOT VALUE
        // STEP - 2 : PRINT LEFT PART
        // STEP - 2 : PRINT RIGHT PART

        // BASE CASE
        if (root == null) {
            return;
        }

        System.out.print(root.data + " ");
        preorder(root.left);
        preorder(root.right);
    }

    // INORDER - TRAVERSAL
    public static void inorder(Node root) {
        if (root == null) {
            return;
        }
        // STEP - 1 : PRINT LEFT PART
        inorder(root.left);

        // STEP - 2 : PRINT ROOT
        System.out.print(root.data + " ");

        // STEP - 3 : PRINT RIGHT PART
        inorder(root.right);
    }

    // POST ORDER - TRAVERSAL
    public static void postorder(Node root) {
        if (root == null) {
            return;
        }
        // STEP - 1 : LEFT PART
        postorder(root.left);
        // ṢTEP - 2 : RIGHT PART
        postorder(root.right);

        // STEP - 3 : ROOT
        System.out.print(root.data + " ");
    }

    // LEVEL ORDER TRAVERSAL
    public static void levelorder(Node root) {
        if (root == null) {
            return;
        }
        Queue<Node> q = new LinkedList<>();
        q.add(root);
        q.add(null);

        while (!q.isEmpty()) {
            Node currNode = q.remove();
            if (currNode == null) {
                System.out.println();
                if (q.isEmpty()) {
                    break;
                } else {
                    q.add(null);
                }
            } else {
                System.out.print(currNode.data + " ");
                if (currNode.left != null) {
                    q.add(currNode.left);
                }
                if (currNode.right != null) {
                    q.add(currNode.right);
                }
            }
        }
    }

    public static int countOfNodes(Node root) {

        if (root == null) {
            return 0;
        }

        int leftNodes = countOfNodes(root.left);
        int rightNodes = countOfNodes(root.right);

        return leftNodes + rightNodes + 1;

    }

    public static int sumOfNodes(Node root) {

        if (root == null) {
            return 0;
        }

        int leftSum = sumOfNodes(root.left);
        int rightSum = sumOfNodes(root.right);

        return leftSum + rightSum + root.data;
    }

    public static int heightTree(Node root) {

        if (root == null) {
            return 0;
        }
        int leftHeight = heightTree(root.left);
        int rightHeight = heightTree(root.right);

        int myHeight = Math.max(leftHeight, rightHeight) + 1;

        return myHeight;
    }

    public static int diameter(Node root) {
        if (root == null) {
            return 0;
        }

        int diam1 = diameter(root.left);
        int diam2 = diameter(root.right);
        int diam3 = heightTree(root.left) + heightTree(root.right) + 1;
        return Math.max(diam3, Math.max(diam1, diam2));
    }

    static class TreeInfo {
        int ht;
        int diam;

        TreeInfo(int ht, int diam) {
            this.ht = ht;
            this.diam = diam;
        }
    }

    public static TreeInfo diameter2(Node root) {
        if (root == null) {
            return new TreeInfo(0, 0);
        }
        TreeInfo left = diameter2(root.left);
        TreeInfo right = diameter2(root.right);
        int myHeght = Math.max(left.ht, right.ht) + 1;

        int diam1 = left.diam;
        int diam2 = right.diam;
        int diam3 = left.ht + right.ht + 1;

        int myDiam = Math.max(Math.max(diam1, diam2), diam3);

        TreeInfo myInfo = new TreeInfo(myHeght, myDiam);
        return myInfo;
    }

    public static void main(String[] args) {
        int[] nodes = { 1, 2, 4, -1, -1, 5, -1, -1, 3, -1, 6, -1, -1 };
        BinaryTree tree = new BinaryTree();
        Node root = tree.buildTree(nodes);
        // System.out.println(root.data);

        // PREORDER CALL
        // preorder(root);

        // INORDER CALL
        // inorder(root);

        // POST ORDER CALL
        // postorder(root);

        // LEVEL ORDER TRAVERSAL
        // levelorder(root);

        // COUNT OF NODES
        // System.out.println(countOfNodes(root));

        // SUM OF NODES
        // System.out.println(sumOfNodes(root));

        // HEIGHT OF NODE
        // System.out.println(heightTree(root));

        // DIAMETER OF TREE
        // System.out.println(diameter(root));

        // DIAMTER OF TREE OPTIMAL
        System.out.println(diameter2(root).diam);
    }
}