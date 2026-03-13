public class Algorithms {
    // Find maximum
    public static int findMax(int a, int b) {
        return (a > b) ? a : b;
    }
    // Find sum of array elements
    public static int arraySum(int[] arr) {
        int sum = 0;
        for (int num : arr) {
            sum += num;
        }
        return sum;
    } 
}
