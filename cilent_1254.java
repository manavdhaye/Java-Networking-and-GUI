import java.io.*;
import java.net.*;

public class cilent_1254 {
    public static void main(String[] args) throws Exception {
        Socket s1 = new Socket("localhost", 1254);
        InputStream in = s1.getInputStream();
        DataInputStream dis = new DataInputStream(in);
        String st = dis.readUTF();
        System.out.println(st);
        dis.close();
        in.close();
        s1.close();
    }
}
