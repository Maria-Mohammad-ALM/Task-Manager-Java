import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

public class DatabaseConnection {

    // بيانات الاتصال
    private static final String URL = "jdbc:mysql://localhost:3306/task_manager";
    private static final String USER = "root";
    private static final String PASSWORD = "";

    public static Connection getConnection() {
        Connection conn = null;
        try {
            // إنشاء الاتصال
            conn = DriverManager.getConnection(URL, USER, PASSWORD);
            System.out.println("Connected successfully");
        } catch (SQLException e) {
            System.out.println("Error Connection" + e.getMessage());
        }
        return conn;
    } }
/*
    public static void main(String[] args) {
        // تجربة الاتصال
        Connection connection = DatabaseConnection.getConnection();
        if (connection != null) {
            try {
                connection.close(); // اغلاق الاتصال بعد التجربة
            } catch (SQLException e) {
                e.printStackTrace();
            }
        }
    }
}

*/
