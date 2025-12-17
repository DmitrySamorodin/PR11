import java.util.Scanner;

public class ReverseNumber {

    public static int countDigits(int n) {
        if (n < 10) return 1;
        return 1 + countDigits(n / 10);
    }

    public static int power10(int exp) {
        if (exp == 0) return 1;
        return 10 * power10(exp - 1);
    }

    public static int reverse(int n) {
        if (n < 10) return n;

        int lastDigit = n % 10;
        int rest = n / 10;

        int digitCount = countDigits(rest);
        return lastDigit * power10(digitCount) + reverse(rest);
    }

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        System.out.print("Введите число (без нулей): ");
        int n = scanner.nextInt();

        int reversed = reverse(n);
        System.out.println("Число в обратном порядке: " + reversed);
        scanner.close();
    }
}