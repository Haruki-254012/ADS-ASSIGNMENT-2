public class BinaryTreeTask4 {

    static class Node {
        int data;
        Node left, right;

        Node(int data) {
            this.data = data;
        }
    }

    static class BinaryTree {
        Node root;

        Node insert(Node root, int data) {
            if (root == null) return new Node(data);
            if (data < root.data)
                root.left = insert(root.left, data);
            else
                root.right = insert(root.right, data);
            return root;
        }

        int min(Node root) {
            while (root.left != null)
                root = root.left;
            return root.data;
        }

        int max(Node root) {
            while (root.right != null)
                root = root.right;
            return root.data;
        }
    }

    public static void main(String[] args) {
        BinaryTree t = new BinaryTree();

        t.root = t.insert(t.root, 50);
        t.root = t.insert(t.root, 10);
        t.root = t.insert(t.root, 90);

        System.out.println("Min: " + t.min(t.root));
        System.out.println("Max: " + t.max(t.root));
    }
}