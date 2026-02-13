import java.io.*;
import java.net.*;

public class server_100 {
    public static void main(String[] args) throws Exception{
    
        ServerSocket s=new ServerSocket(1000);
        System.out.println("server starting,waiting for cient connection");
        Socket s1=s.accept();
        //InputStream io=s1.getInputStream();
        //DataInputStream dio=new DataInputStream(io);
        BufferedReader b1=new BufferedReader(new InputStreamReader(s1.getInputStream()));
        int num=Integer.parseInt(b1.readLine());
        OutputStream o=s1.getOutputStream();
        PrintStream p1=new PrintStream(o);
        System.out.println("checking.....");
        if(num%2==0){
          p1.println("number is even");
        }
        else{
            p1.println("number is odd");
        }
    }
}
