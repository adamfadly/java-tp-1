package pertanyaan1;

public class Question1PrimitiveVsNonPrimitive {
    public static void main(String[] args) {
        // Tipe data primitif menyimpan nilai langsung di memori.
        int umur = 20;
        double ipk = 3.75;
        boolean aktif = true;

        // Tipe data non-primitif (reference type) menyimpan referensi ke objek.
        String nama = "Budi";
        int[] nilai = {80, 90, 85};

        System.out.println("=== Pertanyaan 1: Primitif vs Non-Primitif ===");
        System.out.println("Primitif:");
        System.out.println("- int umur = " + umur);
        System.out.println("- double ipk = " + ipk);
        System.out.println("- boolean aktif = " + aktif);

        System.out.println("\nNon-primitif:");
        System.out.println("- String nama = " + nama);
        System.out.println("- int[] nilai = [" + nilai[0] + ", " + nilai[1] + ", " + nilai[2] + "]");

        System.out.println("\nPerbedaan utama:");
        System.out.println("1. Primitif menyimpan nilai langsung, non-primitif menyimpan referensi objek.");
        System.out.println("2. Primitif punya ukuran tetap, non-primitif bisa lebih kompleks (objek/array).");
        System.out.println("3. Primitif tidak punya method, non-primitif umumnya punya method (contoh: String.length()).");
        System.out.println("Contoh method non-primitif: panjang nama = " + nama.length());
    }
}
