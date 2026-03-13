package Project;

import java.util.Scanner;

public class DemoExp {
    public static void main(String[] args) {
        System.out.println("Hello");
        int[] data = new int[3];
        try {
            data[0] = 2;
            data[1] = 2;
            data[2] = 2;
            data[3] = 2;
        } catch (Exception e) {
            System.out.println("Please use only 3 elements");
        }
    }

}