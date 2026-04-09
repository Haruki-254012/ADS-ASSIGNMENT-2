public class HashTableTask9 {

    static class HashTable {
        int[] table = new int[10];

        void insert(int key) {
            table[key % 10] = key;
        }

        int min() {
            int min = Integer.MAX_VALUE;
            for (int v : table)
                if (v != 0 && v < min) min = v;
            return min;
        }

        int max() {
            int max = Integer.MIN_VALUE;
            for (int v : table)
                if (v > max) max = v;
            return max;
        }
    }

    public static void main(String[] args) {
        HashTable h = new HashTable();

        h.insert(5);
        h.insert(50);

        System.out.println("Min: " + h.min());
        System.out.println("Max: " + h.max());
    }
}