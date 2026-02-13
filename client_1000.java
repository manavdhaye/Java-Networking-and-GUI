import java.io.*;
import java.net.*;
public class client_1000 {
    public static void main(String[] args) throws Exception {
        Socket s=new Socket("localhost",1000);
        BufferedReader b=new BufferedReader(new InputStreamReader(System.in));
        System.out.println("chating ");
        System.out.print("enter a number : ");
        int num=Integer.parseInt(b.readLine());
        OutputStream o=s.getOutputStream();
        PrintStream p=new PrintStream(o);
        p.println(num);
        BufferedReader b1=new BufferedReader(new InputStreamReader(s.getInputStream()));
        int c=b1.read();
        while(c!=-1){
            System.out.print((char)c);
            c=b1.read();
        }
        
    }
}
