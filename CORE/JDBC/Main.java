import java.sql.*;

public class Main {

    private static final String USER = "admin";
    private static final String PASSWORD = "admin@123"; // replce it with actual password

    // private static final String DB_NAME = "db";

    private static final String SERVER_URL = "jdbc:mysql://127.0.0.1:3306/";
    public static void main(String[] args) throws SQLException{
        
        Connection connection = DriverManager.getConnection(SERVER_URL, USER, PASSWORD); // three arguments

        System.out.println("Connection established");

        Statement statement = connection.createStatement();

        String query1 = "SHOW DATABASES";

        ResultSet resultSet = statement.executeQuery(query1);

        while (resultSet.next()) {
            System.out.println(resultSet.getString(1));
        }
    }
}

