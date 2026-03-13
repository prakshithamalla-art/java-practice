package Searching;
public class SumArray {
    
    public static void main(String[] args) {
        int[] numbers = {1, 2, 3, 4, 5};
        int sum = 0;
        for (int i = 0; i < numbers.length; i++) {
            sum += numbers[i];
        }
        System.out.println("Sum of array elements (method 1): " + sum);
        int[] numbers2 = {10, 20, 30, 40, 50};
        int sum2 = 0;
        
        for (int num : numbers2) {
            sum2 += num;
        }
        
        System.out.println("Sum of array elements (method 2): " + sum2);
        double[] decimals = {1.5, 2.5, 3.5, 4.5};
        double decimalSum = sumArray(decimals);
        System.out.println("Sum of decimal array: " + decimalSum);
    }

    public static int sumArray(int[] arr) {
        int total = 0;
        for (int num : arr) {
            total += num;
        }
        return total;
    }
    public static double sumArray(double[] arr) {
        double total = 0;
        for (double num : arr) {
            total += num;
        }
        return total;
    }
}
