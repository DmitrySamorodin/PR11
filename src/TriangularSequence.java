import java.util.Scanner;

public class TriangularSequence {

    public static void printSequence(int n) {
        printHelper(1, 1, n);
    }

    private static void printHelper(int currentNumber, int count, int n) {
        if (n <= 0) return;

        System.out.print(currentNumber + " ");

        if (count == currentNumber) {
            printHelper(currentNumber + 1, 1, n - 1);
        } else {
            printHelper(currentNumber, count + 1, n - 1);
        }
    }

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        System.out.print("Введите n: ");
        int n = scanner.nextInt();

        printSequence(n);
        scanner.close();
    }
}