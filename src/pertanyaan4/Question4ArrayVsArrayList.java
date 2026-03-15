package pertanyaan4;

import java.util.ArrayList;

public class Question4ArrayVsArrayList {
    public static void main(String[] args) {
        System.out.println("=== Pertanyaan 4: Array vs ArrayList ===");

        // Array: ukuran tetap
        String[] arrayKota = {"Jakarta", "Bandung", "Surabaya"};
        System.out.println("Array (ukuran tetap):");
        for (String kota : arrayKota) {
            System.out.println("- " + kota);
        }

        // ArrayList: ukuran dinamis, mudah tambah/hapus
        ArrayList<String> daftarKota = new ArrayList<>();
        daftarKota.add("Jakarta");
        daftarKota.add("Bandung");
        daftarKota.add("Surabaya");

        System.out.println("\nArrayList awal: " + daftarKota);

        daftarKota.add("Yogyakarta");
        System.out.println("Setelah tambah elemen (Yogyakarta): " + daftarKota);

        daftarKota.remove("Bandung");
        System.out.println("Setelah hapus elemen (Bandung): " + daftarKota);

        System.out.println("\nPerbandingan:");
        System.out.println("Kelebihan Array: cepat, sederhana, hemat memori untuk ukuran tetap.");
        System.out.println("Kekurangan Array: ukuran tidak bisa berubah setelah dibuat.");
        System.out.println("Kelebihan ArrayList: ukuran dinamis, banyak method bawaan (add, remove, get). ");
        System.out.println("Kekurangan ArrayList: sedikit overhead memori dan performa dibanding Array.");
    }
}
