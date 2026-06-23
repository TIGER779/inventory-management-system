/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package GUI.oopController;

import GUI.databaseconnection.connection;
import GUI.oopModel.client_oop;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.util.ArrayList;
import java.util.List;
import javax.swing.JOptionPane;

/**
 *
 * @author LAPTOP
 */
public class cart  {

    public String getProduct_name() {
        return product_name;
    }

    public void setProduct_name(String product_name) {
        this.product_name = product_name;
    }

    public int getProduct_id() {
        return product_id;
    }

    public void setProduct_id(int product_id) {
        this.product_id = product_id;
    }

    public int getPrice_after_discount() {
        return price_after_discount;
    }

    public void setPrice_after_discount(int price_after_discount) {
        this.price_after_discount = price_after_discount;
    }
    private String product_name;
     private int product_id;
     private int price_after_discount;
     
     public cart(){
         
     }
     
     
     public cart(String product_name,int product_id,int price_after_discount){
       this.product_name=product_name;
       this.product_id=product_id;
       this.price_after_discount=price_after_discount;
   }
     
       public void  Add(client_oop clients) {
        try{
            Connection con = connection.getConnection();
            String sql = " insert into cart values(?,?,?) ";
            PreparedStatement ps = con.prepareStatement(sql);
           
           
           
     
            ps.setInt(1,clients.getProduct_id());
            ps.setInt(2,clients.getPrice_after_discount());
             ps.setString(3,clients.getProduct_name());
           
            ps.executeUpdate();
            JOptionPane.showMessageDialog(null, "Added Successfully");
            
        }catch(Exception e){
            JOptionPane.showMessageDialog(null, "Error");
        }
    }
       
           public List<cart> list() {
    List<cart> list = new ArrayList<cart>();
        try{
            Connection con = connection.getConnection();
            String sql = "Select * from cart ";
            PreparedStatement ps =con.prepareStatement(sql);
            ResultSet rs = ps.executeQuery();
            while(rs.next()){
           cart cart1 =new cart();
         
           cart1.setProduct_name(rs.getString("Product_name"));
         
           
           cart1.setProduct_id(rs.getInt("product_code"));
           cart1.setPrice_after_discount(rs.getInt("product_price"));
           

            list.add(cart1);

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
            String sql = "select "+string+" from cart";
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
             
             
                public static void  Delete_all_table() {
        
   try{
            Connection con = connection.getConnection();
            String sql = "delete from  cart  ";
            PreparedStatement ps = con.prepareStatement(sql);
          
            ps.executeUpdate();
         
        }catch(Exception e){
            e.printStackTrace();
            JOptionPane.showMessageDialog(null,"Error");
        }
    }
}
