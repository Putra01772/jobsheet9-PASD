public class StackTugasMahasiswaNo25 {
    MahasiswaNo25[] stack;
    int top;
    int size;

    // Konstruktor
    public StackTugasMahasiswaNo25(int size) {
        this.size = size;
        stack = new MahasiswaNo25[size];
        top = -1;
    }

    // Mengecek stack penuh
    public boolean isFull() {
        if (top == size - 1) {
            return true;
        } else {
            return false;
        }
    }

    // Mengecek stack kosong
    public boolean isEmpty() {
        if (top == -1) {
            return true;
        } else {
            return false;
        }
    }

    // Menambahkan data ke stack
    public void push(MahasiswaNo25 mhs) {
        if (!isFull()) {
            top++;
            stack[top] = mhs;
            System.out.println("Tugas " + mhs.nama + " berhasil dikumpulkan");
        } else {
            System.out.println("Stack penuh! Tidak bisa menambah tugas lagi.");
        }
    }

    // Mengambil data teratas
    public MahasiswaNo25 pop() {
        if (!isEmpty()) {
            MahasiswaNo25 mhs = stack[top];
            top--;
            return mhs;
        } else {
            System.out.println("Stack kosong! Tidak ada tugas untuk dinilai.");
            return null;
        }
    }

    // Melihat data teratas
    public MahasiswaNo25 peek() {
        if (!isEmpty()) {
            return stack[top];
        } else {
            System.out.println("Stack kosong! Tidak ada tugas yang dikumpulkan.");
            return null;
        }
    }

    // Method nomor 4 : Melihat tugas terbawah
    public MahasiswaNo25 lihatTugasTerbawah() {
        if (!isEmpty()) {
            return stack[0];
        } else {
            System.out.println("Stack kosong! Tidak ada tugas terbawah.");
            return null;
        }
    }

    // Method nomor 5 : Menghitung jumlah tugas
    public int jumlahTugas() {
        return top + 1;
    }

    // Method Percobaan 2 : Konversi desimal ke biner
    public String konversiDesimalKeBiner(int kode) {
        StackKonversiNo25 konversi = new StackKonversiNo25();

        while (kode > 0) {
            int sisa = kode % 2;
            konversi.push(sisa);
            kode = kode / 2;
        }

        String biner = "";

        while (!konversi.isEmpty()) {
            biner = biner + konversi.pull();
        }

        return biner;
    }

    // Menampilkan semua data
    public void print() {
        for (int i = 0; i <= top; i++) {
            System.out.println(stack[i].nama + "\t" + stack[i].nim + "\t" + stack[i].kelas);
        }
    }
}