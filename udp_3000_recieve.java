import java.net.*;
import java.io.*;
public class udp_3000_recieve {
    public static void main(String argd[]) {
        
        byte b[]=new byte[1024];
        try {
            System.out.println("reiceiver is ready \n");
            DatagramSocket d = new DatagramSocket(3000);
            DatagramPacket p=new DatagramPacket(b,b.length);
            d.receive(p);
            String s=new String(p.getData(),0,p.getLength());
            System.out.println("reciever message : "+s);
        } catch (Exception e) {

        }
    }
}
