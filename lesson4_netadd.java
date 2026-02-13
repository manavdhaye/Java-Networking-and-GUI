import java.io.IOException;
import java.net.*;

public class lesson4_netadd {
    public static void main(String[] args) {
        try {
            /*
             * InetAddress ip=InetAddress.getByName("www.google.com");
             * System.out.println("host nam :"+ip.getHostName());
             * System.out.println("ip addresses : "+ip.getHostAddress());
             */
            /*
             * InetAddress ip=InetAddress.getLocalHost();
             * System.out.println(ip);
             * InetAddress ip1[]=InetAddress.getAllByName("www.yahoo.com");
             * for(int i=0;i<ip1.length;i++){
             * System.out.println(ip1[i]);
             * }
             * System.out.println("hostname : "+ip.getHostName());
             * System.out.println("host adddresses : "+ip.getHostAddress());
             * System.out.println("host addrese in byte : "+ip.getAddress());
             * System.out.println("host addrese in hashcode : "+ip.hashCode());
             */
            Socket s=new Socket("www.goole.com",100);
            System.out.println("connected : " + s.getInetAddress());
            System.out.println("port : " + s.getPort());
            System.out.println("local port : " + s.getLocalPort());
            System.out.println("connected : " + s.getLocalAddress());
        }catch(Exception e){
            System.out.println(e);
        }
    }
}