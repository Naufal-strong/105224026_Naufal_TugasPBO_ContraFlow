import java.util.Scanner;

public class App {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        System.out.print("Masukkan jumlah mahasiswa: ");
        int jumlah = input.nextInt();

        int[] nilaiMahasiswa = new int[jumlah];

        for (int i = 0; i < jumlah; i++) {
            System.out.print("Masukkan nilai mahasiswa ke-" + (i + 1) + ": ");
            int tempNilai = input.nextInt();

            // 3. Perbandingan (Validation)
            if (tempNilai < 0 || tempNilai > 100) {
                System.out.println("Nilai tidak valid! Masukkan antara 0-100.");
                i--; // Mengulang input untuk indeks yang sama
            } else {
                nilaiMahasiswa[i] = tempNilai;
            }
        }

        // 4. Hitung Rata-rata, Tertinggi, Terendah
        int total    = 0;
        int tertinggi = nilaiMahasiswa[0];
        int terendah  = nilaiMahasiswa[0];

        for (int i = 0; i < jumlah; i++) {
            total += nilaiMahasiswa[i];

            if (nilaiMahasiswa[i] > tertinggi) {
                tertinggi = nilaiMahasiswa[i];
            }
            if (nilaiMahasiswa[i] < terendah) {
                terendah = nilaiMahasiswa[i];
            }
        }

        double rataRata = (double) total / jumlah;

        // 5. Tampilkan Hasil dan Status Kelulusan
        int jumlahLulus       = 0;
        int jumlahAtasRataRata = 0;

        System.out.println("\n --- HASIL ANALISIS ---");

        for (int i = 0; i < jumlah; i++) {
            String status;
            if (nilaiMahasiswa[i] > 75) {
                status = "Lulus";
                jumlahLulus++;
            } else {
                status = "Tidak Lulus";
            }

            if (nilaiMahasiswa[i] > rataRata) {
                jumlahAtasRataRata++;
            }

            System.out.println("Mahasiswa " + (i + 1) + ": " 
                + nilaiMahasiswa[i] + " (" + status + ")");
        }

        System.out.println("----------------------");
        System.out.printf("Nilai Rata-rata : %.2f%n", rataRata);
        System.out.println("Nilai Tertinggi : " + tertinggi);
        System.out.println("Nilai Terendah  : " + terendah);
        System.out.println("Jumlah Mahasiswa Lulus          : " + jumlahLulus);
        System.out.println("Jumlah Mahasiswa di Atas Rata-rata: " + jumlahAtasRataRata);
        System.out.println("=======================================");

        input.close();
    }
}