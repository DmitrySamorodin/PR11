import java.util.Scanner;

public class PrimeFactors {

    public static void factorize(int n, int divisor) {
        if (n == 1) return;

        if (n % divisor == 0) {
            System.out.print(divisor + " ");
            factorize(n / divisor, divisor);
        } else {
            factorize(n, divisor + 1);
        }
    }

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        System.out.print("Введите число n (>1): ");
        int n = scanner.nextInt();

        if (n > 1) {
            factorize(n, 2);
        }
        scanner.close();
    }
}