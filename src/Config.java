import java.sql.Connection;
import java.sql.DriverManager;

public class Config {
    
    // url, username, password ke database
    private static final String URL = "jdbc:mysql://localhost:3306/universitas";
    private static final String USER = "root";
    private static final String PASSWORD = "";

    // method untuk dapat koneksi database
    public static Connection getConnection() {
        try {
            Class.forName("com.mysql.cj.jdbc.Driver");
            return DriverManager.getConnection(URL, USER, PASSWORD);
        } catch (Exception e) {
            System.out.println("Koneksi gagal: " + e.getMessage());
            return null;
        }
    }

}
