
public class ArrayMax {
public static void main(String[] args) {
    int[] values={2,8,0,1,9};
    int big=values[0];
    for(int i=0;i<values.length;i++){
        if(big<values[i])
        {
            big=values[i];
        }
    }
    System.out.println("Max: "+big);
}
}
