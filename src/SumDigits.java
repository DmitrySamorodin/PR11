import java.util.Scanner;

public class SumDigits {

    public static int sumOfDigits(int n) {
        if (n < 10) {
            return n;
        }
        return (n % 10) + sumOfDigits(n / 10);
    }

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        System.out.print("Введите число N: ");
        int n = scanner.nextInt();

        int sum = sumOfDigits(n);
        System.out.println("Сумма цифр: " + sum);
        scanner.close();
    }
}