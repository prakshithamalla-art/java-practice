import java.util.Scanner;

public class DiagonalMinMaxInput {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        
        System.out.print("Enter size of square matrix: ");
        int n = sc.nextInt();
        
        int[][] matrix = new int[n][n];
        
        System.out.println("Enter " + (n*n) + " elements:");
        for (int i = 0; i < n; i++) {
            for (int j = 0; j < n; j++) {
                System.out.print("Element [" + i + "][" + j + "]: ");
                matrix[i][j] = sc.nextInt();
            }
        }

        System.out.println("\nYour Matrix:");
        for (int i = 0; i < n; i++) {
            for (int j = 0; j < n; j++) {
                System.out.print(matrix[i][j] + "\t");
            }
            System.out.println();
        }
        int mainMax = matrix[0][0], mainMin = matrix[0][0];
        int secondaryMax = matrix[0][n-1], secondaryMin = matrix[0][n-1];
        
        System.out.print("\nMain Diagonal elements: ");
        for (int i = 0; i < n; i++) {
            System.out.print(matrix[i][i] + " ");
            if (matrix[i][i] > mainMax) mainMax = matrix[i][i];
            if (matrix[i][i] < mainMin) mainMin = matrix[i][i];
        }
        
        System.out.print("\nSecondary Diagonal elements: ");
        for (int i = 0; i < n; i++) {
            int j = n - 1 - i;
            System.out.print(matrix[i][j] + " ");
            if (matrix[i][j] > secondaryMax) secondaryMax = matrix[i][j];
            if (matrix[i][j] < secondaryMin) secondaryMin = matrix[i][j];
        }
        
        System.out.println("\n\n=== RESULTS ===");
        System.out.println("Main Diagonal:     Max = " + mainMax + ", Min = " + mainMin);
        System.out.println("Secondary Diagonal: Max = " + secondaryMax + ", Min = " + secondaryMin);
    }
}