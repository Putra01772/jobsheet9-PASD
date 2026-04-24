import java.util.Scanner;
public class SuratDemoNo25 {
    public static void main(String[] args) {
        Scanner scan = new Scanner(System.in);
        StackSuratNo25 stack = new StackSuratNo25(5);

        int pilih;

        do {
            System.out.println("\nMenu:");
            System.out.println("1. Terima Surat Izin");
            System.out.println("2. Proses Surat Izin");
            System.out.println("3. Lihat Surat Terakhir");
            System.out.println("4. Cari Surat");
            System.out.print("Pilih: ");
            pilih = scan.nextInt();
            scan.nextLine();

            switch (pilih) {

                case 1:
                    System.out.print("ID Surat          : ");
                    String idSurat = scan.nextLine();

                    System.out.print("Nama Mahasiswa    : ");
                    String namaMahasiswa = scan.nextLine();

                    System.out.print("Kelas             : ");
                    String kelas = scan.nextLine();

                    System.out.print("Jenis Izin (S/I)  : ");
                    char jenisIzin = scan.nextLine().charAt(0);

                    System.out.print("Durasi (hari)     : ");
                    int durasi = scan.nextInt();
                    scan.nextLine();

                    SuratNo25 suratBaru = new SuratNo25(idSurat, namaMahasiswa, kelas, jenisIzin, durasi);
                    stack.push(suratBaru);
                    break;

                case 2:
                    SuratNo25 suratDiproses = stack.pop();

                    if (suratDiproses != null) {
                        System.out.println("Memproses surat dari " + suratDiproses.namaMahasiswa);
                    }
                    break;

                case 3:
                    SuratNo25 suratTerakhir = stack.peek();

                    if (suratTerakhir != null) {
                        System.out.println("Surat terakhir dikumpulkan oleh: " + suratTerakhir.namaMahasiswa);
                    }
                    break;

                case 4:
                    System.out.print("Masukkan nama mahasiswa: ");
                    String namaDicari = scan.nextLine();

                    stack.cariSurat(namaDicari);
                    break;

                default:
                    System.out.println("Pilihan tidak valid");
            }

        } while (pilih >= 1 && pilih <= 4);

        scan.close();
    }
}