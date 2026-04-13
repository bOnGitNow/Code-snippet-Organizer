import java.sql.*;

public class DBConnection {
    static final String URL = "jdbc:mysql://localhost:3306/taskdb";
    static final String USER = "root";
    static final String PASS = "bonSQL18*";

    public static Connection getConnection() throws SQLException {
        return DriverManager.getConnection(URL, USER, PASS);
    }
}