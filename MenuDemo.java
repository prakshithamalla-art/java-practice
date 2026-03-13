import java.util.*;
public class MenuDemo {
public static void main(String args[]){
    Scanner sc=new Scanner(System.in);
    while (true) {
        System.out.println("1.Adiition");
        System.out.println("2.Substraction");
        System.out.println("3.Multiplication");
        System.out.println("4.Division");
        System.out.println("Exit");
        System.out.println("Enter your option");
        int ch=sc.nextInt();
        if(ch==5){break;}
        System.out.println("Enter val1");
        int val1=sc.nextInt();
        System.out.println("Enter val2");
        int val2=sc.nextInt();
        int result=0;
        switch(ch){
            case 1:
            result=val1+val2;
            break;
            case 2:
            result=val1-val2;
            break;
            case 3:
            result=val1*val2;
            break;
            case 4:
            result=val1/val2;
        }
        System.out.println("Result=" + result);
    }
}
}

