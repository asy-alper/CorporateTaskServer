import java.net.ServerSocket;
import java.net.Socket;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;

public class TaskServer {

    private static final int PORT = 8080;
    private static final int MAX_CLIENTS = 50;

    public void start() {
        ExecutorService threadPool = Executors.newFixedThreadPool(MAX_CLIENTS);

        try (ServerSocket serverSocket = new ServerSocket(PORT)) {
            ServerLogger.log("Task Server started on port: " + PORT);
            ServerLogger.log("Waiting for client connections...");

            while (true) {
                Socket clientSocket = serverSocket.accept();
                threadPool.submit(new ClientHandler(clientSocket));
            }
        } catch (Exception e) {
            ServerLogger.log("Server exception: " + e.getMessage());
        } finally {
            threadPool.shutdown();
        }
    }
}