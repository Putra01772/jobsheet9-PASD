public class MahasiswaNo25 {
    String nim;
    String nama;
    String kelas;
    int nilai;

    // Konstruktor berparameter
    public MahasiswaNo25(String nim, String nama, String kelas) {
        this.nim = nim;
        this.nama = nama;
        this.kelas = kelas;
        this.nilai = -1; // nilai awal jika belum dinilai
    }

    // Method untuk memberi nilai tugas
    void tugasDinilai(int nilai) {
        this.nilai = nilai;
    }
}