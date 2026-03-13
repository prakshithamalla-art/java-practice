
import java.io.*;

public class FileWrt2 {
    public static void main(String[] args) throws Exception {
        FileReader fr = new FileReader("myfile.txt");
        BufferedReader br = new BufferedReader(fr);
        String line;
        while ((line = br.readLine()) != null) {
            System.out.println(line);
        }
        br.close();
        fr.close();

    }

}
