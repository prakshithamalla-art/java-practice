import java.util.Scanner;

public class Fact {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter value:");
        int n = sc.nextInt();
        int fact = 1;
        if (n == 0) {
            fact = 1;
        } else {
            for (int i = 1; i <= n; i++) {
                fact = fact * i;
            }
        }
        System.out.println("Factorial=" + fact);
    }

}
