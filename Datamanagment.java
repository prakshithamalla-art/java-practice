package Bank;

import java.io.BufferedReader;
import java.io.BufferedWriter;
import java.io.FileReader;
import java.io.FileWriter;
import java.util.Scanner;

public class Datamanagment {
    public void signupUser() throws Exception {
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter fname");
        String fname = sc.next();
        System.out.println("Enter sname");
        String sname = sc.next();
        System.out.println("Enter accno:");
        String accno = sc.next();
        System.out.println("Enter balance");
        double bal = sc.nextDouble();
        System.out.println("Enter ID");
        String id = sc.next();
        System.out.println("Enter pwd");
        String pwd = sc.next();
        User person1 = new User(fname, sname, accno, bal, id, pwd);
        FileWriter fw = new FileWriter("manager.txt", true);
        BufferedWriter bw = new BufferedWriter(fw);
        bw.write(person1.toString());
        bw.newLine();
        bw.close();
        fw.close();
        System.out.println("Signup Sucesssful");

    }

    public void loginmanager() throws Exception {
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter ID");
        String id = sc.next();
        System.out.println("Enter PWD");
        String pwd = sc.next();
        FileReader fr = new FileReader("manager.txt");
        BufferedReader br = new BufferedReader(fr);
        boolean status = false;
        String line;
        while ((line = br.readLine()) != null) {
            String[] vardata = line.split("\\|");
            if ((id.equals(vardata[4]) && pwd.equals(vardata[5]))) {
                System.out.println("Login Successful");
                status = true;
                System.out.println("Fname:" + vardata[0]);
                System.out.println("Sname:" + vardata[1]);
                System.out.println("Accno:" + vardata[2]);
                System.out.println("Bal:" + vardata[3]);
                break;

            }
        }
        if (status == false) {
            System.out.println("Login Failure");
        }
    }
    public void signupmanager() throws Exception {
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter fname");
        String fname = sc.next();
        System.out.println("Enter sname");
        String sname = sc.next();
        System.out.println("Enter ID");
        String id = sc.next();
        System.out.println("Enter pwd");
        String pwd = sc.next();
        manager obj1 = new manager(fname, sname, id, pwd);
        FileWriter fw = new FileWriter("user.txt", true);
        BufferedWriter bw = new BufferedWriter(fw);
        bw.write(obj1.toString());
        bw.newLine();
        bw.close();
        fw.close();
        System.out.println("Signup Sucesssful");

    }
    }