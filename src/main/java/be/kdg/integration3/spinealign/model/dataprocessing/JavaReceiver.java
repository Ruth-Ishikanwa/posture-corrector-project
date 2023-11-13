package be.kdg.integration3.spinealign.model.dataprocessing;
import java.io.*;
import java.net.*;

public class JavaReceiver {
    public static void main(String[] args) {
        try {
            int port = 12345; // Port number to listen on
            ServerSocket serverSocket = new ServerSocket(port);
            System.out.println("Waiting for a connection...");

            Socket clientSocket = serverSocket.accept();
            System.out.println("Connected to C++ program");

            DataInputStream in = new DataInputStream(clientSocket.getInputStream());

            while (true) {
                int receivedData = in.readInt();
                System.out.println("Received data: " + receivedData);

                // Process the received data here

                // You can send a response back to the C++ program if needed
                // DataOutputStream out = new DataOutputStream(clientSocket.getOutputStream());
                // out.writeInt(responseData);
                // out.flush();
            }
        } catch (IOException e) {
            e.printStackTrace();
        }
    }
}