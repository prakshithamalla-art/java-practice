import java.util.Scanner;

public class Search {
public static void main(String[] args) {
    int[]values={1,4,5,2};
    Scanner sc = new Scanner(System.in);
    System.out.println("Enter Search element");
    int key=sc.nextInt();
    int index=-1;
    for(int i=0;i<values.length;i++)
    {
        if(key==values[i])
        {index=i;
            break;}
    }
    if(index!=-1){
        System.out.println("The Key element found in index:"+index);
    }
    else{
        System.out.println("Element not found");
    }

  }

}


