public class HashTableTask8 {

    static class HashTable {
        int[] table = new int[10];

        void insert(int key) {
            table[key % 10] = key;
        }

        int sum() {
            int s = 0;
            for (int v : table) s += v;
            return s;
        }
    }

    public static void main(String[] args) {
        HashTable h = new HashTable();

        h.insert(10);
        h.insert(20);

        System.out.println("Sum: " + h.sum());
    }
}