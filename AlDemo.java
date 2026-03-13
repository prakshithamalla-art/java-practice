package Project;

import java.util.ArrayList;
import java.util.Comparator;
import java.util.HashSet;
import java.util.PriorityQueue;

public class AlDemo {
    public static void main(String[] args) {
        PriorityQueue names = new PriorityQueue();
        String name1 = "Ramu";
        String name2 = "Ravi";
        String name3 = "Raju";
        String name4 = "Raju";
        names.add(name1);
        names.add(name2);
        names.add(name3);
        names.add(name4);
        System.out.println(names);
        names.remove();
        System.out.println(names);
        if (names.contains("Ramu")) {
            System.out.println("Data is available");
        } else {
            System.out.println("Data is not available");
        }
    }
}