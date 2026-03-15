package pertanyaan6;

import java.util.Scanner;

public class Question6Palindrome {
    public static boolean isPalindrome(int x) {
        if (x < 0) {
            return false;
        }

        int angkaAsli = x;
        int balik = 0;

        while (x > 0) {
            int digit = x % 10;
            balik = (balik * 10) + digit;
            x = x / 10;
        }

        return angkaAsli == balik;
    }

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        System.out.println("=== Pertanyaan 6: Cek Bilangan Palindrom ===");

        try {
            System.out.print("Masukkan bilangan bulat x: ");
            String input = scanner.nextLine().trim();

            if (input.isEmpty()) {
                throw new IllegalArgumentException("Input x tidak boleh kosong.");
            }

            int x = Integer.parseInt(input);
            boolean hasil = isPalindrome(x);
            System.out.println("Input  : x = " + x);
            System.out.println("Output : " + hasil);

            // Menunjukkan bahwa metode bisa dipakai ulang beberapa kali.
            int[] contohLain = {121, -121, 10, 1331};
            System.out.println("\nContoh pemakaian ulang metode isPalindrome:");
            for (int angka : contohLain) {
                System.out.println("x = " + angka + " -> " + isPalindrome(angka));
            }
        } catch (NumberFormatException e) {
            System.out.println("Input harus berupa bilangan bulat: " + e.getMessage());
        } catch (IllegalArgumentException e) {
            System.out.println("Terjadi kesalahan input: " + e.getMessage());
        } finally {
            scanner.close();
        }
    }
}
