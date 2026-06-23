/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package GUI.oopController;

import GUI.databaseconnection.connection;
import GUI.oopModel.Admin_oop;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.util.ArrayList;
import javax.swing.JOptionPane;

/**
 *
 * @author LAPTOP
 */
public class reportforadmin {
     private String category_name;
      private String product_name;

    public String getProduct_name() {
        return product_name;
    }

    public void setProduct_name(String product_name) {
        this.product_name = product_name;
    }
   
    public reportforadmin(){
        
    }
     public reportforadmin( String category_name ){
      this.category_name=category_name;
         
         
    }


    public String getCategory_name() {
        return category_name;
    }

    public void setCategory_name(String category_name) {
        this.category_name = category_name;
    }
    
   
    
    
    
     public static<T> ArrayList<T> list_data2(String column_name,Object object, String table_name ) {
        ArrayList<T> list_data1 = new ArrayList<T>();
         try{
            Connection con = connection.getConnection();
            String sql = "select "+column_name+" from "+ table_name;
            PreparedStatement ps =con.prepareStatement(sql);
            ResultSet rs = ps.executeQuery();
            if(object instanceof Integer){
                 ArrayList<Integer> list_data_integer= new ArrayList<Integer>();
                 
                 while(rs.next()){
                list_data_integer.add(rs.getInt(column_name));
                 }
                  return (ArrayList<T>)(T)list_data_integer;
            }
            
            else if(object instanceof Double){
                ArrayList<Double> list_data_double= new ArrayList<Double>();
                 while(rs.next()){
                list_data_double.add(rs.getDouble(column_name));
                 }
                  return (ArrayList<T>)(T)list_data_double;
            }
            else{
                 ArrayList<String> list_data_string= new ArrayList<String>();
                 while(rs.next()){
                list_data_string.add(rs.getString(column_name));
                 }
                  return (ArrayList<T>)(T)list_data_string;
            }
                 
        }catch(Exception e){
            e.printStackTrace();
            JOptionPane.showMessageDialog(null, "Error");
        }
        return list_data1 ;
    }
     
     
      public static String SearchtoGetcategoryname( int number) {
     reportforadmin report  = new reportforadmin();
        try{
            Connection con =connection.getConnection();
            String sql = "Select category_name from product_category where category_code = ? ";
            PreparedStatement ps = con.prepareStatement(sql);
            ps.setInt(1,number);
            ResultSet rs = ps.executeQuery();
            while(rs.next()){

            report.setCategory_name(rs.getString("category_name"));
            
                
            }
               
        }catch(Exception e){
            e.printStackTrace();
            JOptionPane.showMessageDialog(null, "Error");
        }
     
        return report.getCategory_name();   
    }
      
          public static String SearchtoGetProductname( int number, String condition) {
     reportforadmin report  = new reportforadmin();
        try{
            Connection con =connection.getConnection();
            String sql = "Select product_name from product_admin where "+condition +" = ? ";
            PreparedStatement ps = con.prepareStatement(sql);
            ps.setInt(1,number);
            ResultSet rs = ps.executeQuery();
            while(rs.next()){

            report.setProduct_name(rs.getString("product_name"));
            
                
            }
               
        }catch(Exception e){
            e.printStackTrace();
            JOptionPane.showMessageDialog(null, "Error");
        }
     
        return report.getProduct_name();   
    }
              public static String SearchtoGetProductname2( double number, String condition) {
     reportforadmin report  = new reportforadmin();
        try{
            Connection con =connection.getConnection();
            String sql = "Select product_name from product_admin where "+condition +" = ? ";
            PreparedStatement ps = con.prepareStatement(sql);
            ps.setDouble(1,number);
            ResultSet rs = ps.executeQuery();
            while(rs.next()){

            report.setProduct_name(rs.getString("product_name"));
            
                
            }
               
        }catch(Exception e){
            e.printStackTrace();
            JOptionPane.showMessageDialog(null, "Error");
        }
     
        return report.getProduct_name();   
    }
          
      
      
    
    
    
    
    
}
