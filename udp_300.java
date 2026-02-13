import java.net.*;
import java.util.Scanner;
import java.io.*;

public class udp_300 {
    public static void main(String args[]) {
        String msg;
        byte b[];
        System.out.println("\nenter amessage : ");
        try {
            DatagramSocket d = new DatagramSocket();
            Scanner sc = new Scanner(System.in);
            msg = sc.next();
            b = msg.getBytes();
            InetAddress add=InetAddress.getLocalHost();
            DatagramPacket p = new DatagramPacket(b,b.length,add,3000);
            d.send(p);
        } catch (Exception e) {
            System.out.println(e);
        }
    }
}
