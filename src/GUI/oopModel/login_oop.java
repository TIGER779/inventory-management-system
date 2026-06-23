/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package GUI.oopModel;

/**
 *
 * @author LAPTOP
 */
public class login_oop {
    
    private static String username;
    private static String user_pass;
    private  static String user_type;

    public static String getUsername() {
        return username;
    }

    public  void setUsername(String username) {
        this.username = username;
    }

    public static String getUser_pass() {
        return user_pass;
    }

    public void setUser_pass(String user_pass) {
        this.user_pass = user_pass;
    }

    public static  String getUser_type() {
        return user_type;
    }

    public void setUser_type(String user_type) {
        this.user_type = user_type;
    }
    
}
