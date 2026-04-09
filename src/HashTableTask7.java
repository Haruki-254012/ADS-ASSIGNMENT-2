public class HashTableTask7 {

    static class HashTable {
        int[] table;
        int size;

        HashTable(int size) {
            this.size = size;
            table = new int[size];
        }

        int hash(int key) {
            return key % size;
        }

        void insert(int key) {
            table[hash(key)] = key;
        }

        void remove(int key) {
            table[hash(key)] = 0;
        }

        void print() {
            for (int i = 0; i < size; i++)
                System.out.println(i + ": " + table[i]);
        }
    }

    public static void main(String[] args) {
        HashTable h = new HashTable(10);

        h.insert(15);
        h.insert(25);

        h.print();

        h.remove(15);

        System.out.println("After remove:");
        h.print();
    }
}