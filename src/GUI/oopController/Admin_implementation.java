
package GUI.oopController;
import GUI.databaseconnection.connection;
import java.sql.PreparedStatement;
import java.sql.Connection;
import GUI.oopModel.Admin_oop;
import java.util.List;
import javax.swing.JOptionPane;
import java.sql.ResultSet;
import java.util.ArrayList;
import javafx.event.ActionEvent;

public class Admin_implementation implements Admin_implementation_interface{

    @Override
    public void  Add(Admin_oop admins) {
        try{
            Connection con = connection.getConnection();
            String sql = "insert into product_admin (product_name,product_code,quantity,discount,price,pro_date,exp_date,category_id) values(?,?,?,?,?,?,?,?)";
            PreparedStatement ps = con.prepareStatement(sql);
            ps.setString(1,admins.getProduct_name());
            ps.setInt(2,admins.getProduct_code());
            ps.setInt(3, admins.getQuantity());
            ps.setDouble(4,admins.getDiscount() );
            ps.setDouble(5,admins.getPrice() );
            ps.setString(6,admins.getPro_date());
            ps.setString(7,admins.getExp_date());
            ps.setInt(8,admins.getCategory_id());
            ps.executeUpdate();
            JOptionPane.showMessageDialog(null, "Added Successfully");
            
        }catch(Exception e){
            JOptionPane.showMessageDialog(null, "Error");
        }
    }

    @Override
    public void Update(Admin_oop admins ) {
        try{
            Connection con = connection.getConnection();
            String sql = "update product_admin set  product_name=?,quantity=?,discount=?,price=?,pro_date=?,exp_date=?,category_id=? where Product_code= ? ";
            PreparedStatement ps = con.prepareStatement(sql);
            ps.setString(1,admins.getProduct_name());
            ps.setInt(2, admins.getQuantity());
            ps.setDouble(3,admins.getDiscount() );
            ps.setDouble(4,admins.getPrice() );
            ps.setString(5,admins.getPro_date());
            ps.setString(6,admins.getExp_date());
            ps.setInt(7,admins.getCategory_id());
             ps.setInt(8,admins.getProduct_code());
            ps.executeUpdate();
            JOptionPane.showMessageDialog(null, "Update Successfully");
            
        }catch(Exception e){
            JOptionPane.showMessageDialog(null, "Error");
        }
     
    }

    @Override
    public void Delete_by_id(int id) {
        
   try{
            Connection con = connection.getConnection();
            String sql = "delete from product_admin where product_code=?";
            PreparedStatement ps = con.prepareStatement(sql);
            ps.setInt(1,id);
            ps.executeUpdate();
            JOptionPane.showMessageDialog(null,"Deleted Successfully");
        }catch(Exception e){
            e.printStackTrace();
            JOptionPane.showMessageDialog(null,"Error");
        }
    }

   
    public static Admin_oop Searchbyname(String string) {
      Admin_oop admin = new Admin_oop();
        try{
            Connection con =connection.getConnection();
            String sql = "Select * from product_admin where product_name = ? ";
            PreparedStatement ps = con.prepareStatement(sql);
            ps.setString(1,string);
            ResultSet rs = ps.executeQuery();
            while(rs.next()){

            admin.setProduct_name(rs.getString("product_name"));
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

    @Override
    public List<Admin_oop> list() {
    List<Admin_oop> list = new ArrayList<Admin_oop>();
        try{
            Connection con = connection.getConnection();
            String sql = "Select * from product_admin ";
            PreparedStatement ps =con.prepareStatement(sql);
            ResultSet rs = ps.executeQuery();
            while(rs.next()){
            Admin_oop admin =new Admin_oop();
            admin.setProduct_name(rs.getString("product_name"));
            admin.setProduct_code(rs.getInt("Product_code"));
            admin.setQuantity(rs.getInt("Quantity"));
            admin.setDiscount(rs.getDouble("discount"));
            admin.setPrice(rs.getDouble("price"));
            admin.setPro_date(rs.getString("Pro_date"));
            admin.setExp_date(rs.getString("exp_date"));
            admin.setCategory_id(rs.getInt("Category_id"));

            list.add(admin);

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
    
    public static<T> ArrayList<T> list_data2(String string,Object object) {
        ArrayList<T> list_data1 = new ArrayList<T>();
         try{
            Connection con = connection.getConnection();
            String sql = "select "+string+" from product_admin";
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
    
//    
     
    
    
    
    
    
    
  

   

    
}
        
      

