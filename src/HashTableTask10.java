public class HashTableTask10 {

    static class HashTable {
        int[] table = new int[10];

        void insert(int key) {
            table[key % 10] = key;
        }

        void evenOdd() {
            for (int v : table) {
                if (v == 0) continue;

                if (v % 2 == 0)
                    System.out.println("Even: " + v);
                else
                    System.out.println("Odd: " + v);
            }
        }
    }

    public static void main(String[] args) {
        HashTable h = new HashTable();

        h.insert(11);
        h.insert(20);

        h.evenOdd();
    }
}