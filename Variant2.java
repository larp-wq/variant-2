import java.util.*;

public class Variant2 {

    // Задача 2. Проверка на палиндром
    public static boolean isPalindrome(String str) {
        String cleaned = str.replaceAll("\\s+", "").toLowerCase();
        int left = 0;
        int right = cleaned.length() - 1;
        while (left < right) {
            if (cleaned.charAt(left) != cleaned.charAt(right)) {
                return false;
            }
            left++;
            right--;
        }
        return true;
    }

    // Задача 3. Удаление дубликатов из массива
    public static int[] removeDuplicates(int[] arr) {
        Set<Integer> uniqueSet = new LinkedHashSet<>();
        for (int num : arr) {
            uniqueSet.add(num);
        }
        int[] result = new int[uniqueSet.size()];
        int i = 0;
        for (int num : uniqueSet) {
            result[i++] = num;
        }
        return result;
    }

    // Задача 4. Поиск уникальных пар с заданной суммой
    public static void findPairsWithSum(int[] arr, int targetSum) {
        Set<Integer> seen = new HashSet<>();
        Set<String> printedPairs = new HashSet<>();

        for (int num : arr) {
            int complement = targetSum - num;
            if (seen.contains(complement)) {
                int min = Math.min(num, complement);
                int max = Math.max(num, complement);
                String pairKey = min + ":" + max;
                if (!printedPairs.contains(pairKey)) {
                    System.out.println("(" + min + ", " + max + ")");
                    printedPairs.add(pairKey);
                }
            }
            seen.add(num);
        }
    }

    // Пример проверки всех трёх методов
    public static void main(String[] args) {
        // Проверка задачи 2
        System.out.println("Задача 2 (палиндром): " + isPalindrome("А роза упала на лапу Азора"));

        // Проверка задачи 3
        int[] arrWithDuplicates = {1, 2, 2, 3, 4, 4, 5, 1};
        System.out.println("Задача 3 (без дубликатов): " + Arrays.toString(removeDuplicates(arrWithDuplicates)));

        // Проверка задачи 4
        int[] arrForPairs = {2, 4, 3, 5, 7, 8, 1, 2};
        System.out.println("Задача 4 (пары с суммой 9):");
        findPairsWithSum(arrForPairs, 9);
    }
}
