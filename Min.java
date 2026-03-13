package Searching;
import java.util.Scanner;
public class Min {
public static void main(String[] args) {
    Scanner sc = new Scanner(System.in);
    System.out.println("Enter no.of elements");
    int n = sc.nextInt();
    int data[]=new int[n];
    for(int i=0;i<n;i++){
        System.out.println("Enter data:");
        data[i]=sc.nextInt();
    }
    int min_index=0;
    for(int j=min_index+1;j<n;j++){
        if(data[min_index]>data[j])
        {
            min_index=j;
        }
    }
    System.out.println("The min value is:"+data[min_index]);
}
}
