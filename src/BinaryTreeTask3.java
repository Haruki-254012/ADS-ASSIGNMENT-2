public class BinaryTreeTask3 {

    static class Node {
        int data;
        Node left, right;

        Node(int data) {
            this.data = data;
        }
    }

    static class BinaryTree {
        Node root;
        int even = 0, odd = 0;

        Node insert(Node root, int data) {
            if (root == null) return new Node(data);
            if (data < root.data)
                root.left = insert(root.left, data);
            else
                root.right = insert(root.right, data);
            return root;
        }

        void count(Node root) {
            if (root == null) return;

            if (root.data % 2 == 0) even++;
            else odd++;

            count(root.left);
            count(root.right);
        }
    }

    public static void main(String[] args) {
        BinaryTree t = new BinaryTree();

        t.root = t.insert(t.root, 10);
        t.root = t.insert(t.root, 5);
        t.root = t.insert(t.root, 8);

        t.count(t.root);

        System.out.println("Even: " + t.even);
        System.out.println("Odd: " + t.odd);
    }
}