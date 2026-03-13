import java.util.Scanner;

public class MatrixTrans {
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        System.out.println("Enter No.Rows:");
        int m=sc.nextInt();
        System.out.println("Enter No.Cols:");
        int n=sc.nextInt();
        int[][]values=new int[m][n];
        for(int i = 0 ; i<m; i++){
            for(int j = 0 ; j<n; j++){
            System.out.println("Enter Matrix values:"+i+j);
            values[i][j]=sc.nextInt();
    }

}
int[][] trans=new int[m][n];
for(int i = 0 ; i<m; i++){
    for(int j = 0 ; j<n; j++){
        trans[i][j]=values[j][i];
    }
}
for(int i = 0 ; i<m; i++){
    for(int j = 0 ; j<n; j++){
        System.out.print(trans[i][j]);
    }
    System.out.println();
}}}



