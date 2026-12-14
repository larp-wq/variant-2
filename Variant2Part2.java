public class Variant2Part2 {

    // Задача 2. Создание двумерной матрицы n x n в виде спирали (от 1 до n^2)
    public static int[][] generateSpiralMatrix(int n) {
        int[][] matrix = new int[n][n];
        int value = 1;
        int top = 0, bottom = n - 1;
        int left = 0, right = n - 1;

        while (value <= n * n) {
            for (int i = left; i <= right; i++) {
                matrix[top][i] = value++;
            }
            top++;

            for (int i = top; i <= bottom; i++) {
                matrix[i][right] = value++;
            }
            right--;

            for (int i = right; i >= left; i--) {
                matrix[bottom][i] = value++;
            }
            bottom--;

            for (int i = bottom; i >= top; i--) {
                matrix[i][left] = value++;
            }
            left++;
        }
        return matrix;
    }

    // Задача 3. Обратный порядок слов в строке
    public static String reverseWords(String str) {
        String[] words = str.trim().split("\\s+");
        StringBuilder reversed = new StringBuilder();
        for (int i = words.length - 1; i >= 0; i--) {
            reversed.append(words[i]);
            if (i > 0) {
                reversed.append(" ");
            }
        }
        return reversed.toString();
    }

    // Задача 4. Поиск наименьшей (наибольшей) общей подпоследовательности (LCS)
    public static String findLCS(String s1, String s2) {
        int m = s1.length();
        int n = s2.length();
        int[][] dp = new int[m + 1][n + 1];

        for (int i = 1; i <= m; i++) {
            for (int j = 1; j <= n; j++) {
                if (s1.charAt(i - 1) == s2.charAt(j - 1)) {
                    dp[i][j] = dp[i - 1][j - 1] + 1;
                } else {
                    dp[i][j] = Math.max(dp[i - 1][j], dp[i][j - 1]);
                }
            }
        }

        StringBuilder lcs = new StringBuilder();
        int i = m, j = n;
        while (i > 0 && j > 0) {
            if (s1.charAt(i - 1) == s2.charAt(j - 1)) {
                lcs.append(s1.charAt(i - 1));
                i--;
                j--;
            } else if (dp[i - 1][j] > dp[i][j - 1]) {
                i--;
            } else {
                j--;
            }
        }
        return lcs.reverse().toString();
    }

    // Проверка работы всех трёх методов
    public static void main(String[] args) {
        // Проверка задачи 2
        System.out.println("Задача 2 (спиральная матрица 4x4):");
        int[][] spiral = generateSpiralMatrix(4);
        for (int[] row : spiral) {
            for (int num : row) {
                System.out.printf("%3d ", num);
            }
            System.out.println();
        }

        // Проверка задачи 3
        System.out.println("\nЗадача 3 (обратный порядок слов): " + reverseWords("Основы программирования на Java"));

        // Проверка задачи 4
        System.out.println("Задача 4 (общая подпоследовательность): " + findLCS("ABCBDAB", "BDCABA"));
    }
}
