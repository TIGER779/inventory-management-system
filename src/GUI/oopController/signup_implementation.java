/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package GUI.oopController;
import GUI.databaseconnection.connection;
import GUI.oopModel.login_oop;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.util.logging.Level;
import java.util.logging.Logger;
import java.sql.Connection;
import java.sql.SQLException;
import javax.swing.JOptionPane;
import GUI.oopModel.login_oop;

/**
 *
 * @author LAPTOP
 */
public class signup_implementation  {
    
    public void singnp_new_account(login_oop new_account) throws Exception{
        String user = new_account.getUsername();
            String password = new_account.getUser_pass();
            String type= new_account.getUser_type();




        PreparedStatement stmt;
        try {
            Connection con = connection.getConnection();
            stmt = con.prepareStatement("insert into login values(?,?,?)");
                stmt.setString(1, user);
                stmt.setString(2, password);
                stmt.setString(3, type);



                stmt.executeUpdate();
                
        } catch (SQLException ex) {
            Logger.getLogger(signup_implementation.class.getName()).log(Level.SEVERE, null, ex);
        }
    }
    
}
