public class Main {
    public static void main(String[] args) {
        ServerLogger.log("Starting Corporate Task Server initialization...");
        DatabaseManager.initializeDatabase();
        ServerLogger.log("System startup sequence completed.");

        TaskServer server = new TaskServer();
        server.start();
    }
}