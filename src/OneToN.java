import java.util.Scanner;

public class OneToN {

    public static void printNumbers(int n) {
        if (n <= 0) return;

        printNumbers(n - 1);
        System.out.print(n + " ");
    }

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        System.out.print("Введите n: ");
        int n = scanner.nextInt();

        printNumbers(n);
        scanner.close();
    }
}