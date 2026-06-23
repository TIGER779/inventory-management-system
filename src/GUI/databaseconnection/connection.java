
package GUI.databaseconnection;

import java.sql.Connection;
import java.sql.DriverManager;
import static java.lang.Class.forName;


public class connection {
    static Connection con;
    static String driver = "com.mysql.cj.jdbc.Driver";
    static String url = "jdbc:mysql://localhost:3306/inventoryproject";
    static String username = "root";
    static String password = "12345";
    
    
    
    public static Connection getConnection() throws Exception {
        if(con ==null){
            Class.forName(driver);
            con = DriverManager.getConnection(url,username,password);
        }
        return con;
    }
    
}
