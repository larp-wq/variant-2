import java.util.*;

public class Variant2Part3 {

    // Задача 2. Симуляция стека и очереди с использованием массива
    static class ArrayStack {
        private int[] arr;
        private int top;

        public ArrayStack(int capacity) {
            arr = new int[capacity];
            top = -1;
        }

        public void push(int value) {
            if (top == arr.length - 1) {
                throw new IllegalStateException("Стек переполнен");
            }
            arr[++top] = value;
        }

        public int pop() {
            if (top == -1) {
                throw new NoSuchElementException("Стек пуст");
            }
            return arr[top--];
        }
    }

    static class ArrayQueue {
        private int[] arr;
        private int front, rear, size, capacity;

        public ArrayQueue(int capacity) {
            this.capacity = capacity;
            arr = new int[capacity];
            front = 0;
            rear = -1;
            size = 0;
        }

        public void enqueue(int value) {
            if (size == capacity) {
                throw new IllegalStateException("Очередь переполнена");
            }
            rear = (rear + 1) % capacity;
            arr[rear] = value;
            size++;
        }

        public int dequeue() {
            if (size == 0) {
                throw new NoSuchElementException("Очередь пуста");
            }
            int value = arr[front];
            front = (front + 1) % capacity;
            size--;
            return value;
        }
    }

    // Задача 3. Подсчёт числа уникальных путей в матрице m x n (только вниз и вправо)
    public static long countUniquePaths(int m, int n) {
        long[][] dp = new long[m][n];
        for (int i = 0; i < m; i++) {
            dp[i][0] = 1;
        }
        for (int j = 0; j < n; j++) {
            dp[0][j] = 1;
        }
        for (int i = 1; i < m; i++) {
            for (int j = 1; j < n; j++) {
                dp[i][j] = dp[i - 1][j] + dp[i][j - 1];
            }
        }
        return dp[m - 1][n - 1];
    }

    // Задача 4. Генерация всех комбинаций из k элементов из множества {1, 2, ..., n}
    public static List<List<Integer>> generateCombinations(int n, int k) {
        List<List<Integer>> result = new ArrayList<>();
        backtrack(1, n, k, new ArrayList<>(), result);
        return result;
    }

    private static void backtrack(int start, int n, int k, List<Integer> current, List<List<Integer>> result) {
        if (current.size() == k) {
            result.add(new ArrayList<>(current));
            return;
        }
        for (int i = start; i <= n; i++) {
            current.add(i);
            backtrack(i + 1, n, k, current, result);
            current.remove(current.size() - 1);
        }
    }

    // Проверка работы всех трёх задач
    public static void main(String[] args) {
        // Проверка задачи 2
        ArrayStack stack = new ArrayStack(5);
        stack.push(10);
        stack.push(20);
        System.out.println("Задача 2 (Стек pop): " + stack.pop()); // 20

        ArrayQueue queue = new ArrayQueue(5);
        queue.enqueue(100);
        queue.enqueue(200);
        System.out.println("Задача 2 (Очередь dequeue): " + queue.dequeue()); // 100

        // Проверка задачи 3
        System.out.println("Задача 3 (Пути в матрице 3x7): " + countUniquePaths(3, 7)); // 28

        // Проверка задачи 4
        System.out.println("Задача 4 (Комбинации из 4 по 2): " + generateCombinations(4, 2));
    }
}
