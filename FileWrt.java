import java.io.BufferedWriter;
import java.io.FileWriter;
public class FileWrt {
public static void main(String[]args)throws Exception{
    FileWriter fw=new FileWriter("myfile.txt",true);
    BufferedWriter br=new BufferedWriter(fw);
    br.write("KL University");
    br.newLine();
    br.close();
    fw.close();
    }
}
