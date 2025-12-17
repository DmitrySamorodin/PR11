import java.util.Scanner;

public class AtoB {

    public static void printRange(int a, int b) {
        if (a == b) {
            System.out.print(a + " ");
            return;
        }

        System.out.print(a + " ");

        if (a < b) {
            printRange(a + 1, b);
        } else {
            printRange(a - 1, b);
        }
    }

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        System.out.print("Введите A: ");
        int a = scanner.nextInt();
        System.out.print("Введите B: ");
        int b = scanner.nextInt();

        printRange(a, b);
        scanner.close();
    }
}