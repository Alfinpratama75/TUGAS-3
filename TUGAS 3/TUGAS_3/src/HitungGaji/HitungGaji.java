package HitungGaji;

import java.util.Scanner;
import java.text.DecimalFormat;

public class HitungGaji {
    public static void main(String[] args) {
        // Objek Scanner untuk input
        Scanner input = new Scanner(System.in);
        
        // Format mata uang agar output rapi (Rp 1.000.000)
        DecimalFormat kursIndo = new DecimalFormat("Rp #,###");

        // --- 1. DEKLARASI ARRAY ---
        // Array Gaji: Index 0=A, 1=B, 2=C
        double[] arrayGaji = {5000000, 6500000, 9500000};
        
        // Array Persen Lembur: Index 0=30%, 1=32%, 2=34%, 3=36%, 4=38%
        double[] arrayPersenLembur = {30, 32, 34, 36, 38};

        System.out.println("=== SISTEM PENGGAJIAN KARYAWAN ===");
        
        // --- 2. INPUT DATA ---
        System.out.print("Masukkan Golongan (A/B/C) : ");
        String golongan = input.next().toUpperCase(); // Konversi ke huruf besar
        
        System.out.print("Masukkan Jam Lembur       : ");
        int jamLembur = input.nextInt();

        // --- 3. LOGIKA IF UNTUK GAJI POKOK (GOLONGAN) ---
        int indexGaji = -1; // Nilai default penanda

        if (golongan.equals("A")) {
            indexGaji = 0;
        } else if (golongan.equals("B")) {
            indexGaji = 1;
        } else if (golongan.equals("C")) {
            indexGaji = 2;
        } else {
            System.out.println("Error: Golongan tidak valid!");
            return; // Menghentikan program
        }

        // Ambil gaji pokok dari array berdasarkan index
        double gajiPokok = arrayGaji[indexGaji];

        // --- 4. LOGIKA IF UNTUK PERSEN LEMBUR ---
        int indexPersen = -1;

        if (jamLembur == 1) {
            indexPersen = 0; // 30%
        } else if (jamLembur == 2) {
            indexPersen = 1; // 32%
        } else if (jamLembur == 3) {
            indexPersen = 2; // 34%
        } else if (jamLembur == 4) {
            indexPersen = 3; // 36%
        } else if (jamLembur >= 5) {
            indexPersen = 4; // 38%
        } else {
            // Jika jam lembur 0 atau negatif
            indexPersen = -1;
        }

        // --- 5. PERHITUNGAN (OPERATOR) ---
        double uangLembur = 0;
        double persenDipakai = 0;

        if (indexPersen != -1) {
            persenDipakai = arrayPersenLembur[indexPersen];
            // Rumus: (Persen / 100) * Gaji Pokok
            uangLembur = (persenDipakai / 100) * gajiPokok;
        }

        double totalGaji = gajiPokok + uangLembur;

        // --- 6. OUTPUT HASIL ---
        System.out.println("\n----------------------------------");
        System.out.println("Rincian Gaji Karyawan");
        System.out.println("----------------------------------");
        System.out.println("Golongan        : " + golongan);
        System.out.println("Gaji Pokok      : " + kursIndo.format(gajiPokok));
        System.out.println("Jam Lembur      : " + jamLembur + " Jam");
        System.out.println("Persen Lembur   : " + persenDipakai + "%");
        System.out.println("Uang Lembur     : " + kursIndo.format(uangLembur));
        System.out.println("----------------------------------");
        System.out.println("TOTAL GAJI      : " + kursIndo.format(totalGaji));
        System.out.println("----------------------------------");
    }
}
