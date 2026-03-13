import java.util.Scanner;

public class Fibonacci {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter n value:");
        int n = sc.nextInt();
        int n1 = 0;
        int n2 = 1;
        if (n >= 1) {
            System.out.println("\t" + n1);
        }
        if (n >= 2) {
            System.out.println("\t" + n2);
        }
        for (int i = 3; i <= n; i++) {
            int n3 = n1 + n2;
            System.out.println("\t" + n3);
            n1 = n2;
            n2 = n3;
        }
    }

}
