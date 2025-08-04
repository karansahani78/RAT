import java.io.*;
import java.net.*;

public class RATServer {
    public static void main(String[] args) {
        int port = 12345; // Port to listen on
        try {
            // Create a ServerSocket to listen for incoming connections
            ServerSocket serverSocket = new ServerSocket(port);
            System.out.println("Server listening on port " + port);

            // Wait for a client to connect
            Socket clientSocket = serverSocket.accept();
            System.out.println("Client connected: " + clientSocket.getInetAddress().getHostAddress());

            // Setup input/output streams to communicate with the client
            BufferedReader in = new BufferedReader(new InputStreamReader(clientSocket.getInputStream()));
            PrintWriter out = new PrintWriter(clientSocket.getOutputStream(), true);

            // Send a welcome message to the client
            out.println("Welcome to the server! Type 'exit' to disconnect.");

            // Send commands to the client and receive responses
            BufferedReader consoleReader = new BufferedReader(new InputStreamReader(System.in));
            String command;
            while (true) {
                // Get command from server's console (admin input)
                System.out.print("Enter command for client: ");
                command = consoleReader.readLine();

                // Send command to client
                out.println(command);

                // If the command is "exit", break the loop and close the connection
                if (command.equalsIgnoreCase("exit")) {
                    break;
                }

                // Read and display the client's response
                String response = in.readLine();
                System.out.println("Client response: " + response);
            }

            // Close the socket connection
            clientSocket.close();
            serverSocket.close();
        } catch (IOException e) {
            e.printStackTrace();
        }
    }
}
