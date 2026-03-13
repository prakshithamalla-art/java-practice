package Project;

import java.io.File;
import java.util.Scanner;

public class Create1 {
    public static void main(String[] args) throws Exception {
        File fc = new File("myfile3.txt");
        if (fc.createNewFile()) {
            System.out.println("file Created");
        } else {
            System.out.println("File not created");
        }
    }

}
