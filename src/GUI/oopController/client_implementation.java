/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package GUI.oopController;

import GUI.oopModel.Admin_oop;
import java.util.List;


import GUI.databaseconnection.connection;
import java.sql.PreparedStatement;
import java.sql.Connection;
import GUI.oopModel.Admin_oop;
import GUI.oopModel.client_oop;
import GUI.oopModel.login_oop;
import java.util.List;
import javax.swing.JOptionPane;
import java.sql.ResultSet;
import java.util.ArrayList;
import javafx.event.ActionEvent;

/**
 *
 * @author LAPTOP
 */
public class client_implementation {

    //copy from databsae to table  
    public void  Add(client_oop clients) {
        try{
            Connection con = connection.getConnection();
            String sql = "select * from product_client  ";
            PreparedStatement ps = con.prepareStatement(sql);
            ps.setString(1,clients.getCategory_name());
            ps.setString(2,clients.getProduct_name());
            ps.setDouble(3, clients.getDiscount());
            ps.setDouble(4,clients.getPrice() );
            ps.setInt(5,clients.getProduct_id());
            ps.setInt(6,clients.getPrice_after_discount());
           
            ps.executeUpdate();
            JOptionPane.showMessageDialog(null, "Added Successfully");
            
        }catch(Exception e){
            JOptionPane.showMessageDialog(null, "Error");
        }
    }

    
    public void Update( String newUserName,String passwordName) {
        try{
            Connection con = connection.getConnection();
            String sql = "update login set username= ?,user_pass=?    where username= ? ";
            PreparedStatement ps = con.prepareStatement(sql);
          ps.setString(1,newUserName);
              ps.setString(2,passwordName);
                ps.setString(3,login_oop.getUsername());
              

           
            ps.executeUpdate();
            JOptionPane.showMessageDialog(null, "Update Successfully");
            
        }catch(Exception e){
            JOptionPane.showMessageDialog(null, "Error");
        }
     
    }

    
    public void Delete_by_id(int id) {
        
   try{
            Connection con = connection.getConnection();
            String sql = "delete from  cart  where product_code=?";
            PreparedStatement ps = con.prepareStatement(sql);
            ps.setInt(1,id);
            ps.executeUpdate();
            JOptionPane.showMessageDialog(null,"Deleted Successfully");
        }catch(Exception e){
            e.printStackTrace();
            JOptionPane.showMessageDialog(null,"Error");
        }
    }

    
    public Admin_oop Search(int id) {
      Admin_oop admin = new Admin_oop();
        try{
            Connection con =connection.getConnection();
            String sql = "Select * from product_admin where product_code = ? ";
            PreparedStatement ps = con.prepareStatement(sql);
            ps.setInt(1,id);
            ResultSet rs = ps.executeQuery();
            while(rs.next()){

            admin.setProduct_name(rs.getString("category_name"));
            admin.setProduct_code(rs.getInt("Product_code"));
            admin.setQuantity(rs.getInt("Quantity"));
            admin.setDiscount(rs.getDouble("discount"));
            admin.setPrice(rs.getDouble("price"));
            admin.setPro_date(rs.getString("Pro_date"));
            admin.setExp_date(rs.getString("exp_date"));
            admin.setCategory_id(rs.getInt("Category_id"));
                
            }
               
        }catch(Exception e){
            e.printStackTrace();
            JOptionPane.showMessageDialog(null, "Error");
        }
     
        return admin;   
    }

    
    public List<client_oop> list() {
    List<client_oop> list = new ArrayList<client_oop>();
        try{
            Connection con = connection.getConnection();
            String sql = "Select * from product_client ";
            PreparedStatement ps =con.prepareStatement(sql);
            ResultSet rs = ps.executeQuery();
            while(rs.next()){
            client_oop client =new client_oop();
            client.setCategory_name(rs.getString("category_name"));
            client.setProduct_name(rs.getString("Product_name"));
         
            client.setDiscount(rs.getDouble("discount"));
            client.setPrice(rs.getDouble("price"));
            client.setProduct_id(rs.getInt("product_id"));
            client.setPrice_after_discount(rs.getInt("price_after_discount"));
           

            list.add(client);

            }
        }catch(Exception e){
            e.printStackTrace();
            JOptionPane.showMessageDialog(null, "Error");
        }
         return list;
    }
    public static<T> ArrayList<T> list_data(String string,Object object) {
        ArrayList<T> list_data1 = new ArrayList<T>();
         try{
            Connection con = connection.getConnection();
            String sql = "select "+string+" from product_category";
            PreparedStatement ps =con.prepareStatement(sql);
            ResultSet rs = ps.executeQuery();
            if(object instanceof Integer){
                 ArrayList<Integer> list_data_integer= new ArrayList<Integer>();
                 
                 while(rs.next()){
                list_data_integer.add(rs.getInt(string));
                 }
                  return (ArrayList<T>)(T)list_data_integer;
            }
            
            else if(object instanceof Double){
                ArrayList<Double> list_data_double= new ArrayList<Double>();
                 while(rs.next()){
                list_data_double.add(rs.getDouble(string));
                 }
                  return (ArrayList<T>)(T)list_data_double;
            }
            else{
                 ArrayList<String> list_data_string= new ArrayList<String>();
                 while(rs.next()){
                list_data_string.add(rs.getString(string));
                 }
                  return (ArrayList<T>)(T)list_data_string;
            }
                 
        }catch(Exception e){
            e.printStackTrace();
            JOptionPane.showMessageDialog(null, "Error");
        }
        return list_data1 ;
    }
    
    
    
   
    
    
    
}
