import java.io.*;
import java.net.*;
public class server_8002 {
    public static void main(String[] args) throws Exception{
        String m=null;
        ServerSocket s=new ServerSocket(8002);
        System.out.println("server starting,waiting for cient connection");
        Socket s1=s.accept();
        DataInputStream din=new DataInputStream(s1.getInputStream());
        DataOutputStream dout=new DataOutputStream(s1.getOutputStream());
        m=din.readUTF();
        System.out.println("client message : "+m);
        System.out.print("enter a message : ");
        BufferedReader b=new BufferedReader(new InputStreamReader(System.in));
        m=b.readLine();
        dout.writeUTF(m);
        System.out.println("reply to client : " + m);
        din.close();
        dout.close();
        s.close();
   
    }
}
