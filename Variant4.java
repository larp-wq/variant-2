// Вариант 4 (зачётка: 267436, три последние цифры: 4 + 3 + 6 = 13 -> 1 + 3 = 4)

public class Variant4 {

    public static int str_count(String str, char target) {
        if (str == null || str.isEmpty()) {
            return 0;
        }
        int count = 0;
        for (int i = 0; i < str.length(); i++) {
            if (str.charAt(i) == target) {
                count++;
            }
        }
        return count;
    }

    public static void main(String[] args) {
        System.out.println(str_count("Hello", 'o')); // 1
        System.out.println(str_count("Hello", 'l')); // 2
        System.out.println(str_count("", 'z'));      // 0
    }
}
