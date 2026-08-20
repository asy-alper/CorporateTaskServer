import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.SQLException;
import java.sql.Statement;

public class DatabaseManager {

    private static final String URL = "jdbc:h2:~/corporate_task_db";
    private static final String USER = "sa";
    private static final String PASSWORD = "";

    public static Connection getConnection() throws SQLException {
        return DriverManager.getConnection(URL, USER, PASSWORD);
    }

    public static void initializeDatabase() {
        String createTableSQL = "CREATE TABLE IF NOT EXISTS tasks ("
                + "id INT AUTO_INCREMENT PRIMARY KEY, "
                + "description VARCHAR(255) NOT NULL, "
                + "status VARCHAR(50) NOT NULL"
                + ");";

        try (Connection conn = getConnection();
             Statement stmt = conn.createStatement()) {

            stmt.execute(createTableSQL);

        } catch (SQLException e) {
            ServerLogger.log("Database initialization failed: " + e.getMessage());
        }
    }

    public static boolean addTask(String description) {
        String insertSQL = "INSERT INTO tasks (description, status) VALUES (?, ?)";

        try (Connection conn = getConnection();
             PreparedStatement pstmt = conn.prepareStatement(insertSQL)) {

            pstmt.setString(1, description);
            pstmt.setString(2, "PENDING");
            pstmt.executeUpdate();
            return true;

        } catch (SQLException e) {
            ServerLogger.log("Failed to insert task: " + e.getMessage());
            return false;
        }
    }
}