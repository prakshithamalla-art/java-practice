package Project;
import java.util.HashMap;


public class HMDemo {
    public static void main(String[] args) {
        HashMap names = new HashMap();
        String name1 = "Ramu";
        String name2 = "Ravi";
        String name3 = "Raju";
        String name4 = "Raju";
        names.put(123,name1);
        names.put(234,name2);
        names.put(124,name3);
        names.put(125,name4);
        System.out.println(names);
        System.out.println(names.get(124));
        names.remove(124);
        System.out.println(names);
        if (names.containsKey(124)) {
            System.out.println("Data is available");
        } else {
            System.out.println("Data is not available");
        }
    }
}
