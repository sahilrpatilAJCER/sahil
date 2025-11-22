import java.net.DatagramPacket;
import java.net.DatagramSocket;
import java.net.InetAddress;

public class UDPClient {
      public static void main(String[] args) {
        DatagramSocket skt = null;
        try {
            skt = new DatagramSocket();

            String msg = "Hello, World!";
            byte[] b = msg.getBytes();

            InetAddress host = InetAddress.getByName("127.0.0.1");
            int serverPort = 6788;

           
            DatagramPacket request = new DatagramPacket(b, b.length, host, serverPort);
            skt.send(request);

            byte[] buffer = new byte[20000];
            DatagramPacket reply = new DatagramPacket(buffer, buffer.length);

            
            skt.receive(reply);

          
            String receivedMsg = new String(reply.getData(), 0, reply.getLength());
            System.out.println("Client Received: " + receivedMsg);
        } catch (Exception ex) {
            System.out.println("Error: " + ex.getMessage());
        } finally {
            if (skt != null && !skt.isClosed()) {
                skt.close();
            }
        }
    
}
}