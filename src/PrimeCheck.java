import java.util.Scanner;

public class PrimeCheck {

    public static boolean isPrime(int n, int divisor) {
        if (divisor * divisor > n) {
            return true;
        }
        if (n % divisor == 0) {
            return false;
        }
        return isPrime(n, divisor + 1);
    }

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        System.out.print("Введите число n (>1): ");
        int n = scanner.nextInt();

        if (n <= 1) {
            System.out.println("NO");
        } else {
            boolean result = isPrime(n, 2);
            System.out.println(result ? "YES" : "NO");
        }
        scanner.close();
    }
}