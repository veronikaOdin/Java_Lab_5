package tcpWork.client;
import tcpWork.interfaces.Result;
import java.io.*;
import java.net.Socket;

public class Client {
    public static void main(String[] args) {
        try (Socket socket = new Socket("localhost", 7891);
             ObjectOutputStream out = new ObjectOutputStream(socket.getOutputStream());
             ObjectInputStream in = new ObjectInputStream(socket.getInputStream())) {

            System.out.println("Sending task to server...");
            JobOne job = new JobOne(1000); // Рахуємо факторіал числа 1000
            out.writeObject(job);
            out.flush();

            Result r = (Result) in.readObject();
            System.out.println("Result length (digits): " + r.output().toString().length());
            System.out.println("Time taken = " + r.scoreTime() + " ns");

        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}