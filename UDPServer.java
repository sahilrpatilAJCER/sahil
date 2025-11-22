import java.net.DatagramPacket;
import java.net.DatagramSocket;

public class UDPServer {
      public static void main(String[] args) {
        DatagramSocket skt = null;
        try {
            System.out.println("Server is started...");
            skt = new DatagramSocket(6788); // Bind to port 6788
            byte[] buffer = new byte[20000];

            while (true) {
                DatagramPacket request = new DatagramPacket(buffer, buffer.length);
                skt.receive(request);

               
                String message = new String(request.getData(), 0, request.getLength());
                System.out.println("Received from client: " + message);

             
                String response = message.toUpperCase() + " from server to client";
                byte[] sendMsg = response.getBytes();

               
                DatagramPacket reply = new DatagramPacket(
                        sendMsg,
                        sendMsg.length,
                        request.getAddress(),
                        request.getPort()
                );
                skt.send(reply);
            }
        } catch (Exception ex) {
            System.out.println("Error: " + ex.getMessage());
        } finally {
            if (skt != null && !skt.isClosed()) {
                skt.close();
            }
        }
    
}
}