package pertanyaan2;

class DemoMetode {
    public static void metodeStatis() {
        System.out.println("Ini metode statis: dapat dipanggil tanpa membuat objek.");
    }

    public void metodeNonStatis() {
        System.out.println("Ini metode non-statis: harus dipanggil melalui objek.");
    }

    public static void cobaAksesNonStatis() {
        System.out.println("Metode statis tidak bisa langsung akses metode non-statis tanpa objek.");

        // Solusi: buat objek terlebih dahulu.
        DemoMetode obj = new DemoMetode();
        obj.metodeNonStatis();
    }
}

public class Question2StaticVsNonStatic {
    public static void main(String[] args) {
        System.out.println("=== Pertanyaan 2: Statis vs Non-Statis ===");

        // Panggil metode statis tanpa objek.
        DemoMetode.metodeStatis();

        // Panggil metode non-statis dengan objek.
        DemoMetode demo = new DemoMetode();
        demo.metodeNonStatis();

        // Contoh keterbatasan metode statis.
        DemoMetode.cobaAksesNonStatis();

        System.out.println("\nPenjelasan singkat:");
        System.out.println("1. Metode statis milik class, metode non-statis milik objek.");
        System.out.println("2. main harus statis agar JVM bisa memanggilnya tanpa membuat objek terlebih dahulu.");
        System.out.println("3. main non-statis tidak bisa menjadi entry point standar JVM.");
        System.out.println("4. Metode non-statis bisa mengakses statis maupun non-statis (karena punya konteks objek).");
        System.out.println("5. Metode statis tidak punya konteks objek, jadi tidak bisa langsung akses anggota non-statis.");
    }
}
