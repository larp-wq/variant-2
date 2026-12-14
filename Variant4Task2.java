// Вариант 4 (зачётка: 267436, три последние цифры: 4 + 3 + 6 = 13 -> 1 + 3 = 4)

import java.util.Scanner;

public class Variant4Task2 {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        // Ввод трёх чисел: начало ряда, шаг, количество шагов
        int start = scanner.nextInt();
        int step = scanner.nextInt();
        int count = scanner.nextInt();

        for (int i = 0; i < count; i++) {
            int current = start + i * step;
            System.out.print(current);
            if (i < count - 1) {
                System.out.print(", ");
            }
        }
        System.out.println();

        scanner.close();
    }
}
