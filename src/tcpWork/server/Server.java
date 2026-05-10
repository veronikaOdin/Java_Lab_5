package tcpWork.server;
import tcpWork.interfaces.Executable;
import java.io.*;
import java.net.ServerSocket;
import java.net.Socket;

public class Server {
    public static void main(String[] args) {
        try (ServerSocket serverSocket = new ServerSocket(7891)) {
            System.out.println("Server started. Waiting for tasks...");
            while (true) {
                try (Socket clientSocket = serverSocket.accept();
                     ObjectInputStream in = new ObjectInputStream(clientSocket.getInputStream());
                     ObjectOutputStream out = new ObjectOutputStream(clientSocket.getOutputStream())) {

                    System.out.println("Client connected!");

                    // Отримуємо завдання
                    Executable ex = (Executable) in.readObject();

                    // Виконуємо і засікаємо час
                    double startTime = System.nanoTime();
                    Object output = ex.execute();
                    double endTime = System.nanoTime();
                    double completionTime = endTime - startTime;

                    // Відправляємо результат
                    ResultImpl r = new ResultImpl(output, completionTime);
                    out.writeObject(r);
                    out.flush();
                    System.out.println("Task completed and sent back.");
                } catch (Exception e) {
                    System.out.println("Client handling error: " + e.getMessage());
                }
            }
        } catch (IOException e) {
            e.printStackTrace();
        }
    }
}