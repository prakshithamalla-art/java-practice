public class Concat {
    public static void main(String[] args) {
        int[] arr = {1, 2, 3, 4, 5, 6};
        int k = 3; 

        int[] result = new int[arr.length * (k + 1)];

       for(int i=0;i<arr.length*(k+1);i++){
    result[i]=arr[i%arr.length];
}
        System.out.print("Concat of an Array: ");
        for (int num : result) {
            System.out.print(num + " ");
        }
    }
}
/* int idx=0;
for(int i=0;i<=k;i++){
    for(int j=0;j<n;j++){
        brr[idx]=arr[j];
        idx++;
    }
} */
