public class StackSuratNo25 {
    SuratNo25[] dataSurat; // lebih jelas dari "stack"
    int top;

    StackSuratNo25(int kapasitas) {
        dataSurat = new SuratNo25[kapasitas];
        top = -1;
    }

    boolean isFull() {
        return top == dataSurat.length - 1;
    }

    boolean isEmpty() {
        return top == -1;
    }

    void push(SuratNo25 surat) {
        if (!isFull()) {
            dataSurat[++top] = surat;
        } else {
            System.out.println("Stack penuh!");
        }
    }

    SuratNo25 pop() {
        if (!isEmpty()) {
            return dataSurat[top--];
        } else {
            System.out.println("Stack kosong!");
            return null;
        }
    }

    SuratNo25 peek() {
        if (!isEmpty()) {
            return dataSurat[top];
        } else {
            return null;
        }
    }

    void cariSurat(String namaMahasiswa) {
        boolean ditemukan = false;
        for (int i = 0; i <= top; i++) {
            if (dataSurat[i].namaMahasiswa.equalsIgnoreCase(namaMahasiswa)) {
                dataSurat[i].tampil();
                ditemukan = true;
            }
        }
        if (!ditemukan) {
            System.out.println("Surat tidak ditemukan");
        }
    }
}