package pertanyaan5;

import java.util.Arrays;
import java.util.HashMap;
import java.util.Map;
import java.util.Scanner;

public class Question5TwoSum {
    public static int[] twoSum(int[] nums, int target) {
        if (nums == null || nums.length == 0) {
            throw new IllegalArgumentException("Input array nums kosong atau null.");
        }

        Map<Integer, Integer> indexByValue = new HashMap<>();
        for (int i = 0; i < nums.length; i++) {
            int komplemen = target - nums[i];
            if (indexByValue.containsKey(komplemen)) {
                return new int[] {indexByValue.get(komplemen), i};
            }
            indexByValue.put(nums[i], i);
        }

        throw new IllegalArgumentException("Tidak ada dua angka yang jumlahnya sama dengan target.");
    }

    private static int[] parseArrayDariInput(String input) {
        if (input == null || input.trim().isEmpty()) {
            throw new IllegalArgumentException("Input array tidak boleh kosong.");
        }

        String[] parts = input.split(",");
        int[] nums = new int[parts.length];

        for (int i = 0; i < parts.length; i++) {
            nums[i] = Integer.parseInt(parts[i].trim());
        }

        return nums;
    }

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        System.out.println("=== Pertanyaan 5: Two Sum ===");

        try {
            System.out.print("Masukkan nums (pisahkan dengan koma, contoh: 2,7,11,15): ");
            String numsInput = scanner.nextLine();

            System.out.print("Masukkan target (contoh: 9): ");
            String targetInput = scanner.nextLine().trim();

            if (targetInput.isEmpty()) {
                throw new IllegalArgumentException("Target tidak boleh kosong.");
            }

            int[] nums = parseArrayDariInput(numsInput);
            int target = Integer.parseInt(targetInput);

            int[] hasil = twoSum(nums, target);

            System.out.println("Input nums   : " + Arrays.toString(nums));
            System.out.println("Input target : " + target);
            System.out.println("Output indeks: " + Arrays.toString(hasil));
            System.out.println("Penjelasan   : nums[" + hasil[0] + "] + nums[" + hasil[1] + "] = "
                    + nums[hasil[0]] + " + " + nums[hasil[1]] + " = " + target);
        } catch (NumberFormatException e) {
            System.out.println("Terjadi kesalahan format angka: " + e.getMessage());
        } catch (IllegalArgumentException e) {
            System.out.println("Terjadi kesalahan input: " + e.getMessage());
        } finally {
            scanner.close();
        }
    }
}
