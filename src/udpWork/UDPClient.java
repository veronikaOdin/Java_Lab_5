package udpWork;
import java.io.*;
import java.net.*;

public class UDPClient {
    private ActiveUsers userList;
    private DatagramSocket socket;
    private DatagramPacket packet;
    private int serverPort;
    private InetAddress serverAddress;

    public UDPClient(String address, int port) {
        userList = new ActiveUsers();
        serverPort = port;
        try {
            serverAddress = InetAddress.getByName(address);
            socket = new DatagramSocket();
            socket.setSoTimeout(2000);
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    public void work(int bufferSize) {
        byte[] buffer = new byte[bufferSize];
        try {
            // Відправляємо пустий запит для реєстрації
            packet = new DatagramPacket(buffer, buffer.length, serverAddress, serverPort);
            socket.send(packet);
            System.out.println("Sent registration request to server");

            // Отримуємо список користувачів
            while (true) {
                packet = new DatagramPacket(buffer, buffer.length);
                socket.receive(packet);
                if (packet.getLength() == 0) break; // Кінець передачі

                ObjectInputStream in = new ObjectInputStream(new ByteArrayInputStream(packet.getData(), 0, packet.getLength()));
                User usr = (User) in.readObject();
                userList.add(usr);
            }
        } catch (SocketTimeoutException e) {
            System.out.println("Server timeout");
        } catch (Exception e) {
            e.printStackTrace();
        } finally {
            if (socket != null) socket.close();
        }
        System.out.println("Total registered users: " + userList.size());
        System.out.println(userList);
    }

    public static void main(String[] args) {
        new UDPClient("127.0.0.1", 1501).work(256);
    }
}