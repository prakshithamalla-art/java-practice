public class StrDemo2 {

    public static void main(String[] args) {
        String clg = "KL University";
        String city = new String("Hyderabad");
        System.out.println(clg.charAt(1));
        System.out.println(clg.concat("FED"));
        System.out.println(clg.contains("KL"));
        System.out.println(clg.endsWith("ity"));
        System.out.println(clg.equals("KL University"));
        System.out.println(clg.equalsIgnoreCase("KL University"));
        System.out.println(clg.toUpperCase());
        System.out.println(clg.toLowerCase());
        System.out.println(clg.trim());
        System.out.println(clg.indexOf('L'));
        System.out.println(clg.isEmpty());
        System.out.println(clg.length());
    }

}
