import java.io.*;
import java.net.*;
public class lesson4_server {
    public static void main(String[] args) {
        /* 
        for(int port=1;port<=65535;port++){
            try{
            ServerSocket s=new ServerSocket(port);}
            catch(IOException e){
                System.out.println("servervport " + port );
            }
        }*/
        try{
        ServerSocket s=new ServerSocket(1254);
        System.out.println("server starting,waiting for cient connection");
        Socket s1=s.accept();
        OutputStream os=s1.getOutputStream();
        DataOutputStream out=new DataOutputStream(os);
        out.writeUTF("hi manav");
        out.close();
        s1.close();
        s.close();
    }
        catch(Exception e){
            System.out.println(e);
        }
    }

}
