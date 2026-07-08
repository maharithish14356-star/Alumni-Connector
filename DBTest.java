
	package alumniconnect;

import java.sql.Connection;
import java.sql.DriverManager;

public class DBTest {

    public static Connection getConnection() {
        try {
            return DriverManager.getConnection(
                    "jdbc:mysql://localhost:3306/alumniconnect",
                    "root",
                    "root");
        } catch (Exception e) {
            e.printStackTrace();
            return null;
        }
    }

    public static void main(String[] args) {

        Connection con = getConnection();

        if (con != null) {
            System.out.println("Connected Successfully");
        }
    }
}
