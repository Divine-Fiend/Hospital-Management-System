
package Project;
import java.sql.Connection;
import java.sql.DriverManager;

public class ConnectionProvider {
    
    public static Connection getCon() {
        try{
            Class.forName("com.mysql.cj.jdbc.Driver");
            Connection con = DriverManager.getConnection("jdbc:mysql://127.0.0.1:3306/hospitalmanagementsystem?useSSL=false","admin","pass");
            return con;
        }
        catch(Exception e){
            System.out.println(e);
            return null;
        }
    }
}
