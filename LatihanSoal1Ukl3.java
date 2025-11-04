import java.util.Scanner;

public class LatihanSoal1Ukl3 {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        System.out.print("Masukkan jumlah siswa: ");
        int jumlahSiswa = input.nextInt();

        double totalNilai = 0; // untuk menampung total nilai

        // Input nilai setiap siswa
        for (int i = 1; i <= jumlahSiswa; i++) {
            System.out.print("Masukkan nilai siswa ke-" + i + ": ");
            double nilai = input.nextDouble();
            totalNilai += nilai;
        }

        // Hitung rata-rata
        double rataRata = totalNilai / jumlahSiswa;

        // Tampilkan hasil
        System.out.println("\n=== HASIL REKAP NILAI PRODUKTIF RPL ===");
        System.out.println("Jumlah siswa  : " + jumlahSiswa);
        System.out.println("Total nilai   : " + totalNilai);
        System.out.println("Nilai rata-rata: " + rataRata);
    }
}


