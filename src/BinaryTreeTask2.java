public class BinaryTreeTask2 {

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

        Node delete(Node root, int key) {
            if (root == null) return null;

            if (key < root.data)
                root.left = delete(root.left, key);
            else if (key > root.data)
                root.right = delete(root.right, key);
            else {
                if (root.left == null) return root.right;
                if (root.right == null) return root.left;

                root.data = min(root.right);
                root.right = delete(root.right, root.data);
            }
            return root;
        }

        int min(Node root) {
            while (root.left != null)
                root = root.left;
            return root.data;
        }

        void print(Node root) {
            if (root != null) {
                print(root.left);
                System.out.print(root.data + " ");
                print(root.right);
            }
        }
    }

    public static void main(String[] args) {
        BinaryTree t = new BinaryTree();

        t.root = t.insert(t.root, 50);
        t.root = t.insert(t.root, 30);
        t.root = t.insert(t.root, 70);

        t.print(t.root);

        t.root = t.delete(t.root, 30);

        System.out.println("\nAfter delete:");
        t.print(t.root);
    }
}