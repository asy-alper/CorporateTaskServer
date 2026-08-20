import java.io.BufferedReader;
import java.io.InputStreamReader;
import java.io.PrintWriter;
import java.net.Socket;
import java.util.Scanner;

public class TaskClient {

    private static final String SERVER_ADDRESS = "127.0.0.1";
    private static final int SERVER_PORT = 8080;

    public static void main(String[] args) {
        try (
                Socket socket = new Socket(SERVER_ADDRESS, SERVER_PORT);
                BufferedReader in = new BufferedReader(new InputStreamReader(socket.getInputStream()));
                PrintWriter out = new PrintWriter(socket.getOutputStream(), true);
                Scanner scanner = new Scanner(System.in)
        ) {
            System.out.println("Connected to the Corporate Task Server.");
            System.out.println("Server response: " + in.readLine());

            while (true) {
                System.out.print("Enter command or message: ");
                String userInput = scanner.nextLine();

                out.println(userInput);

                if ("EXIT".equalsIgnoreCase(userInput)) {
                    System.out.println("Server response: " + in.readLine());
                    break;
                }

                String response = in.readLine();
                System.out.println(response);
            }
        } catch (Exception e) {
            System.out.println("Connection error: " + e.getMessage());
        }
    }
}