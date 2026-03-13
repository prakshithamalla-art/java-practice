import java.util.Scanner;

public class ArrayMax2 {
public static void main(String[] args) {
    Scanner sc =new Scanner(System.in);
    System.out.println("Enter the number of elements:");
    int n=sc.nextInt();
    int[] values=new int[n];
    for(int i = 0 ; i<n; i++){
        System.out.println("Enter values:"+i);
        values[i]=sc.nextInt();
    }
    int small=values[0];
    for(int i=0;i<values.length;i++){
        if(small>values[i]){
            small=values[i];
        }
    }
    System.out.println("Min:"+small);
}
}