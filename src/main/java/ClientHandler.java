import java.io.BufferedReader;
import java.io.InputStreamReader;
import java.io.PrintWriter;
import java.net.Socket;

public class ClientHandler implements Runnable {

    private final Socket clientSocket;

    public ClientHandler(Socket clientSocket) {
        this.clientSocket = clientSocket;
    }

    @Override
    public void run() {
        try (
                BufferedReader in = new BufferedReader(new InputStreamReader(clientSocket.getInputStream()));
                PrintWriter out = new PrintWriter(clientSocket.getOutputStream(), true)
        ) {
            String clientAddress = clientSocket.getInetAddress().getHostAddress();

            out.println("Welcome! Type 'ADD_TASK: <your task>' to save to DB, or 'EXIT' to quit.");

            String inputLine;
            while ((inputLine = in.readLine()) != null) {
                if ("EXIT".equalsIgnoreCase(inputLine.trim())) {
                    out.println("Goodbye!");
                    break;
                }

                if (inputLine.startsWith("ADD_TASK:")) {
                    String taskDescription = inputLine.substring(9).trim();
                    boolean isAdded = DatabaseManager.addTask(taskDescription);

                    if (isAdded) {
                        out.println("SUCCESS: Task saved to database.");
                        ServerLogger.log(clientAddress + " added a new task: " + taskDescription);
                    } else {
                        out.println("ERROR: Could not save task.");
                    }
                } else {
                    out.println("UNKNOWN COMMAND. Use 'ADD_TASK: <desc>' or 'EXIT'.");
                }
            }

            ServerLogger.log("Client disconnected: " + clientAddress);

        } catch (Exception e) {
            ServerLogger.log("Client handler error: " + e.getMessage());
        }
    }
}