public class BinaryTreeTask1 {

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

        void print(Node root) {
            if (root != null) {
                print(root.left);
                System.out.print(root.data + " ");
                print(root.right);
            }
        }
    }

    public static void main(String[] args) {
        BinaryTree tree = new BinaryTree();

        tree.root = tree.insert(tree.root, 50);
        tree.root = tree.insert(tree.root, 30);
        tree.root = tree.insert(tree.root, 70);

        tree.print(tree.root);

        tree.root = tree.insert(tree.root, 25);

        System.out.println("\nAfter insert:");
        tree.print(tree.root);
    }
}

//Running time: