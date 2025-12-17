import java.util.Scanner;

public class SumOfDigits {

    public static int countNumbers(int k, int s) {
        return countHelper(k, s, true);
    }

    private static int countHelper(int k, int s, boolean isFirstDigit) {
        if (k == 0) {
            return (s == 0) ? 1 : 0;
        }

        if (s < 0) return 0;

        int count = 0;
        int startDigit = isFirstDigit ? 1 : 0;

        for (int digit = startDigit; digit <= 9; digit++) {
            if (digit <= s) {
                count += countHelper(k - 1, s - digit, false);
            }
        }

        return count;
    }

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        System.out.print("Введите k (количество цифр): ");
        int k = scanner.nextInt();
        System.out.print("Введите s (сумма цифр): ");
        int s = scanner.nextInt();

        int result = countNumbers(k, s);
        System.out.println("Количество чисел: " + result);
        scanner.close();
    }
}