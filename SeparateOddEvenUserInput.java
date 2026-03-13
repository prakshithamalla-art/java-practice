// File: SeparateOddEvenUserInput.java
import java.util.Scanner;
import java.util.Arrays;
public class SeparateOddEvenUserInput {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        System.out.print("Enter number of elements in array: ");
        int n = scanner.nextInt();
        int[] arr = new int[n];
        System.out.println("Enter " + n + " elements:");
        for (int i = 0; i < n; i++) {
            arr[i] = scanner.nextInt();
        }
        scanner.close();
        System.out.println("\nOriginal array: " + Arrays.toString(arr));
        int oddCount = 0, evenCount = 0;
        for (int num : arr) {
            if (num % 2 == 0) {
                evenCount++;
            } else {
                oddCount++;
            }}
        int[] oddArray = new int[oddCount];
        int[] evenArray = new int[evenCount];
        int oddIndex = 0, evenIndex = 0;
        for (int num : arr) {
            if (num % 2 == 0) {
                evenArray[evenIndex++] = num;
            } else {
                oddArray[oddIndex++] = num;
            }}
        System.out.println("Odd numbers: " + Arrays.toString(oddArray));
        System.out.println("Even numbers: " + Arrays.toString(evenArray));
    }}