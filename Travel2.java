package Searching;
import java.util.Scanner;

public class Travel2 {
public static void main(String[] args) {
    Scanner sc = new Scanner(System.in);
    System.out.println("Enter the no of elements: ");
    int n = sc.nextInt();
    int data[]= new int[n];
    for(int i=0;i<n;i++){
        System.out.println("Enter the data: ");
        data[i]=sc.nextInt();
    }
    for(int i=0;i<n;i++){
        System.out.println(data[i]);


    }
}
}
