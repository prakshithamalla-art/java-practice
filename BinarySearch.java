package Searching;
import java.util.Scanner;
public class BinarySearch {
public static void main(String[] args) {
    Scanner sc = new Scanner(System.in);
    System.out.println("Enter Number of Elements: ");
    int n = sc.nextInt();
    int data[]= new int[n];
    for(int i =0;i<n;i++){
        System.out.println("Enter data:");
        data[i]=sc.nextInt();
    }
    System.out.println("Enter the key elements:");
    int key=sc.nextInt();
        int low=0,high=n-1,mid;
        boolean found=false;
        while(low<=high){
            mid=(low+high)/2;
            if(key==data[mid]){
                System.out.println("Element found at:"+mid);
                found = true;
                break;
            }else if(key<data[mid]){
                high = mid-1;
            }else{
                low=mid+1;
            }
        }if(found==false){
            System.out.println("Element not found");
        }
}
}
