public class BinaryTreeTask6 {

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

        int height(Node root) {
            if (root == null) return 0;

            return 1 + Math.max(height(root.left), height(root.right));
        }
    }

    public static void main(String[] args) {
        BinaryTree t = new BinaryTree();

        t.root = t.insert(t.root, 10);
        t.root = t.insert(t.root, 5);
        t.root = t.insert(t.root, 15);

        System.out.println("Height: " + t.height(t.root));
    }
}