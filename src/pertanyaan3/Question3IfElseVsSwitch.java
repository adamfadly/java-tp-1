package pertanyaan3;

import java.util.Locale;
import java.util.Scanner;

public class Question3IfElseVsSwitch {
    public static String klasifikasiDenganIfElse(String kendaraan) {
        if (kendaraan.equals("motor")) {
            return "Kendaraan roda dua";
        } else if (kendaraan.equals("mobil")) {
            return "Kendaraan roda empat";
        } else {
            return "Jenis kendaraan lainnya";
        }
    }

    public static String klasifikasiDenganSwitch(String kendaraan) {
        switch (kendaraan) {
            case "motor":
                return "Kendaraan roda dua";
            case "mobil":
                return "Kendaraan roda empat";
            default:
                return "Jenis kendaraan lainnya";
        }
    }

    public static void main(String[] args) {
        try (Scanner scanner = new Scanner(System.in)) {
            System.out.println("=== Pertanyaan 3: If-Else vs Switch-Case ===");
            System.out.print("Masukkan jenis kendaraan (motor/mobil/lainnya): ");

            String input = scanner.nextLine().trim().toLowerCase(Locale.ROOT);
            if (input.isEmpty()) {
                System.out.println("Input kosong. Silakan jalankan ulang dan isi jenis kendaraan.");
                return;
            }

            String hasilIfElse = klasifikasiDenganIfElse(input);
            String hasilSwitch = klasifikasiDenganSwitch(input);

            System.out.println("\nHasil dengan if-else   : " + hasilIfElse);
            System.out.println("Hasil dengan switch-case: " + hasilSwitch);

            System.out.println("\nPerbedaan:");
            System.out.println("1. if-else fleksibel untuk kondisi kompleks (range, gabungan logika, dll). ");
            System.out.println("2. switch-case lebih rapi untuk banyak pilihan nilai diskrit yang pasti.");
        }
    }
}
