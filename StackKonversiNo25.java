public class StackKonversiNo25 {
    int[] stack;
    int size;
    int top;

    // Konstruktor
    public StackKonversiNo25() {
        size = 32;
        stack = new int[size];
        top = -1;
    }

    // Mengecek stack penuh
    boolean isFull() {
        if (top == size - 1) {
            return true;
        } else {
            return false;
        }
    }

    // Mengecek stack kosong
    boolean isEmpty() {
        if (top == -1) {
            return true;
        } else {
            return false;
        }
    }

    // Menambahkan data ke stack
    void push(int nilai) {
        if (!isFull()) {
            top++;
            stack[top] = nilai;
        } else {
            System.out.println("Stack penuh!");
        }
    }

    // Mengambil data teratas
    int pull() {
        if (!isEmpty()) {
            int nilai = stack[top];
            top--;
            return nilai;
        } else {
            System.out.println("Stack kosong!");
            return -1;
        }
    }
}