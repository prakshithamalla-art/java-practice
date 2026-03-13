import java.util.Scanner;

public class Factorial {
    static int fact(int n) {
        if (n == 0) {
            return 1;
        } else {
            return n * Factorial.fact(n - 1);
        }
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter n value:");
        int n = sc.nextInt();
        int result = Factorial.fact(n);
        System.out.println("Factorial=" + result);
    }

}