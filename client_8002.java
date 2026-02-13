import java.io.*;
import java.net.*;
import java.util.Scanner;

public class client_8002 {
    public static void main(String[] args) throws Exception {
        String m;
        Socket s=new Socket("localhost",8002);
        System.out.print("enter a message to server : ");
        Scanner sc=new Scanner(System.in);
         m=sc.nextLine();
         DataInputStream din=new DataInputStream(s.getInputStream());
         DataOutputStream dout=new DataOutputStream(s.getOutputStream());
         dout.writeUTF(m);
         dout.flush();
         m=din.readUTF();
         System.out.println("server say : "+ m);
         din.close();
         dout.close();
         s.close();
    }
}
