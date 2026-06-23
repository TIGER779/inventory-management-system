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


/**
 *
 * @author LAPTOP
 */
public class Login_implementation {
    public boolean isAccountFounded(login_oop account ) throws Exception{
        
         try {
             Connection con = connection.getConnection();

             
            String user = account.getUsername();
            String password = account.getUser_pass();
            String type=account.getUser_type();


           

            PreparedStatement stmt = con.prepareStatement("select * from login where username=? and user_pass=? and user_type=?");
            stmt.setString(1, user);
            stmt.setString(2, password);
            stmt.setString(3, type);
            ResultSet rs =stmt.executeQuery();
            if(rs.next()) 
             return true;
            else  
                return false;

        } catch (SQLException ex) {
            Logger.getLogger(Login_implementation.class.getName()).log(Level.SEVERE, null, ex);
        }
         catch(Exception e){
            JOptionPane.showMessageDialog(null, "Error");
        }
         return false;
    }
    
    
    
    
}
    

