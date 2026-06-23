/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package GUI.oopController;

import GUI.databaseconnection.connection;
import GUI.oopModel.Admin_oop;
import GUI.oopModel.client_oop;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.util.ArrayList;
import javax.swing.JOptionPane;

/**
 *
 * @author LAPTOP
 */
public class supplier {
     private int  supplier_code;
    private String supplier_name;
      public supplier(){
        
    }
      
      public supplier(int  supplier_code,String supplier_name){
          this.supplier_name=supplier_name;
          this.supplier_code=supplier_code;
      }

    public int getSupplier_code() {
        return supplier_code;
    }

    public void setSupplier_code(int supplier_code) {
        this.supplier_code = supplier_code;
    }

    public String getSupplier_name() {
        return supplier_name;
    }

    public void setSupplier_name(String supplier_name) {
        this.supplier_name = supplier_name;
    }
   public static<T> ArrayList<T> list_data(String string,Object object) {
        ArrayList<T> list_data1 = new ArrayList<T>();
         try{
            Connection con = connection.getConnection();
            String sql = "select "+string+" from suppliers";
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
    public static void   Add(supplier supplier1) {
        try{
            Connection con = connection.getConnection();
            String sql = "insert into suppliers  values(?,?) ";
            PreparedStatement ps = con.prepareStatement(sql);
            ps.setInt(1,supplier1.getSupplier_code());
            ps.setString(2,supplier1.getSupplier_name());
        
           
            ps.executeUpdate();
            JOptionPane.showMessageDialog(null, "Added Successfully");
            
        }catch(Exception e){
            JOptionPane.showMessageDialog(null, "Error");
        }
    }
       public static void Delete_by_name(String name) {
        
   try{
            Connection con = connection.getConnection();
            String sql = "delete from  suppliers  where supplier_name=?";
            PreparedStatement ps = con.prepareStatement(sql);
            ps.setString(1,name);
            ps.executeUpdate();
            JOptionPane.showMessageDialog(null,"Deleted Successfully");
        }catch(Exception e){
            e.printStackTrace();
            JOptionPane.showMessageDialog(null,"Error");
        }
    }
        public static void Update( supplier supplier1,String newsupplier ) {
        try{
            Connection con = connection.getConnection();
            String sql = "update suppliers set supplier_code=? , supplier_name=?  where supplier_name=? ";
            PreparedStatement ps = con.prepareStatement(sql);
            ps.setInt(1,supplier1.getSupplier_code());
            ps.setString(2, newsupplier);
            ps.setString(3, supplier1.getSupplier_name());
           
            ps.executeUpdate();
            JOptionPane.showMessageDialog(null, "Update Successfully");
            
        }catch(Exception e){
            JOptionPane.showMessageDialog(null, "Error");
        }
     
    }
       
       
       
       
       
       
   
   
   
   
   
   
   
    
    
    
    
  
    
    
    
    
}
