import java.util.Scanner;

public class NoTwoZeros {

    public static int countSequences(int a, int b) {
        if (a > b + 1) return 0;
        if (a == 0) return 1;
        if (b == 0) {
            if (a == 1) return 1;
            else return 0;
        }

        return countSequences(a, b - 1) + countSequences(a - 1, b - 1);
    }

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        System.out.print("Введите количество нулей (a): ");
        int a = scanner.nextInt();
        System.out.print("Введите количество единиц (b): ");
        int b = scanner.nextInt();

        int result = countSequences(a, b);
        System.out.println("Количество последовательностей: " + result);
        scanner.close();
    }
}