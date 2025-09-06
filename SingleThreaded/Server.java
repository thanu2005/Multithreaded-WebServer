package SingleThreaded;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.io.PrintWriter;
import java.net.ServerSocket;
import java.net.Socket;

public class Server {

    public void run() throws IOException {
        int port = 8010;
        try (ServerSocket serverSocket = new ServerSocket(port)) {
            serverSocket.setSoTimeout(20000); // 20 seconds timeout
            System.out.println("Server is listening on port: " + port);
            while (true) {
                try (Socket clientSocket = serverSocket.accept();
                        BufferedReader fromClient = new BufferedReader(
                                new InputStreamReader(clientSocket.getInputStream()));
                        PrintWriter toClient = new PrintWriter(clientSocket.getOutputStream(), true)) {

                    System.out.println("Connected to " + clientSocket.getRemoteSocketAddress());

                    // Reading input from client (optional)
                    String clientMessage = fromClient.readLine();
                    System.out.println("Received from client: " + clientMessage);

                    // Sending response to client
                    toClient.println("Hello World from the server");

                } catch (IOException e) {
                    e.printStackTrace();
                }
            }
        }
    }

    public static void main(String[] args) {
        Server server = new Server();
        try {
            server.run();
        } catch (Exception ex) {
            ex.printStackTrace();
        }
    }
}
