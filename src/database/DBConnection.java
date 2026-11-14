package database;

/**
 *
 * @author Lawrenze
 */
import java.sql.Connection;
import java.sql.DriverManager;

public class DBConnection {
    
    public static Connection connect() {
        try {
            Connection con = DriverManager.getConnection(
                "jdbc:mysql://localhost:3306/efindsinta_V2",
                "root",
                "December292005."
            );

            System.out.println("Connected Successfully!");
            return con;

        } catch (Exception e) {
            System.out.println("Connection Failed!");
            e.printStackTrace();
            return null;
        }
    }
    
}
