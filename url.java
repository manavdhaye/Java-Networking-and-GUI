import java.io.*;
import java.net.*;

public class url {
    public static void main(String[] args) throws Exception{
        URL u=new URL("file:///E:/javascript/practical/pract3.html");
        System.out.println("port : " + u.getPort());
        System.out.println("host :"+ u.getHost());
        System.out.println("protocol : "+u.getProtocol());
        System.out.println("path : "+u.getPath());
        
    }
}
