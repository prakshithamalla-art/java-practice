
package Project;

import java.io.File;
import java.util.Scanner;

public class Create {
    public static void main(String[] args) {
        try {
            File fc = new File("myfile1.txt");
            if (fc.createNewFile()) {
                System.out.println("file Created");
            } else {
                System.out.println("File not created");
            }
        } catch (Exception e) {
            System.out.println("Exception raised");
        }
    }
}