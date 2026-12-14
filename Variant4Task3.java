// Вариант 4 (зачётка: 267436, три последние цифры: 4 + 3 + 6 = 13 -> 1 + 3 = 4)

import java.util.Scanner;

public class Variant4Task3 {

    // Подсчёт максимального количества палочек, которое может собрать первый игрок (Саша)
    // при оптимальной стратегии обоих игроков (1 <= n <= 10^18)
    public static long solveGame(long n) {
        long sashaSticks = 0;
        boolean sashaTurn = true;

        while (n > 0) {
            long taken;
            if (n % 2 == 1) {
                // Если нечётное — можно взять только 1 палочку
                taken = 1;
            } else {
                // Если чётное — оптимально брать половину, кроме случая n == 4
                // (если взять 1 при n = 4, сопернику останется 3, он возьмёт 1, и нам достанутся ещё 2)
                if (n == 4 || (n / 2) % 2 == 1) {
                    taken = n / 2;
                } else {
                    taken = 1;
                }
            }

            if (sashaTurn) {
                sashaSticks += taken;
            }
            n -= taken;
            sashaTurn = !sashaTurn;
        }

        return sashaSticks;
    }

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        if (scanner.hasNextLong()) {
            long n = scanner.nextLong();
            long sasha = solveGame(n);
            long tanya = n - sasha;

            System.out.println("Палочек у Саши: " + sasha);
            System.out.println("Палочек у Тани: " + tanya);
            if (sasha > tanya) {
                System.out.println("Победитель: Саша");
            } else if (tanya > sasha) {
                System.out.println("Победитель: Таня");
            } else {
                System.out.println("Ничья");
            }
        }
        scanner.close();
    }
}
