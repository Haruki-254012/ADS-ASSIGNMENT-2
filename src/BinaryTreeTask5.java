public class BinaryTreeTask5 {

    static class BinaryTree {
        Node root;

        static class Node {
            int data;
            Node left, right;

            Node(int data) {
                this.data = data;
            }
        }

        boolean isEmpty() {
            return root == null;
        }

        void deleteTree() {
            root = null;
        }
    }

    public static void main(String[] args) {
        BinaryTree t = new BinaryTree();

        System.out.println("Empty? " + t.isEmpty());

        t.root = new BinaryTree.Node(10);

        System.out.println("Empty? " + t.isEmpty());

        t.deleteTree();

        System.out.println("After delete: " + t.isEmpty());
    }
}