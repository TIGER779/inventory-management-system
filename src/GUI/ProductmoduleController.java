/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/javafx/FXMLController.java to edit this template
 */
package GUI;

import GUI.databaseconnection.connection;
import GUI.oopController.Admin_implementation;
import GUI.oopModel.Admin_oop;
import javafx.application.Preloader;
import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import javafx.event.ActionEvent;
import javafx.fxml.FXMLLoader;
import javafx.fxml.Initializable;
import javafx.scene.Node;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.scene.control.*;
import javafx.scene.control.cell.PropertyValueFactory;
import javafx.scene.image.ImageView;
import javafx.scene.input.MouseEvent;
import javafx.fxml.FXML;
import javafx.scene.layout.AnchorPane;
import javafx.scene.shape.Circle;
import javafx.stage.Stage;

import java.io.IOException;
import java.net.URL;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.util.ArrayList;
import java.util.List;
import java.util.ResourceBundle;
import javafx.collections.transformation.FilteredList;
import javafx.collections.transformation.SortedList;
import javax.swing.JOptionPane;
import javax.swing.table.DefaultTableModel;

/**
 * FXML Controller class
 *
 * @author LAPTOP
 */
public class ProductmoduleController extends GUI.oopController.Admin_implementation implements Initializable  {
@FXML
    private TableView my_table ;
@FXML
    TableColumn product_name;
    @FXML
    TableColumn product_code;
    @FXML
    TableColumn exp_date;
    @FXML
    TableColumn pro_date;
    @FXML
    TableColumn discount;
    @FXML
    TableColumn quantity;
    @FXML
    TableColumn price;
     @FXML
    TableColumn category_id;
    @FXML
    Button submit;
    @FXML
    Button remove;
    @FXML
    TextField name_input;
    @FXML
    TextField code_input;
    @FXML
    TextField exp_input;
    @FXML
    TextField prod_input;
   
    @FXML
    TextField discount_input;
     @FXML
    TextField quantity_input;
    @FXML
    TextField price_input;
    @FXML
    TextField category_input1;
    
    @FXML
    AnchorPane scenePane;
    @FXML
    ImageView searchlogo;
    @FXML
    TextField searchbar;
    @FXML
    Button back_to_admin;
    @FXML
    private Stage stage;
    @FXML
    private Scene scene;
    @FXML
    private Parent root;
     
    
    
    
    
     final ObservableList<Admin_oop> data = FXCollections.observableArrayList();
//     FilteredList<Admin_oop> filteredData = new FilteredList<Admin_oop>(data, b -> true);
//    SortedList<Admin_oop> sortedData = new SortedList<Admin_oop>(filteredData);
//    
    
        /*===================================Function Load================================================*/
    public void Load(){
        Admin_implementation admin_2 = new Admin_implementation();
        List<Admin_oop> list = admin_2.list();
        my_table.getItems().clear();
        for(Admin_oop ad: list)
        {
           
             String product_name =ad.getProduct_name();
             int product_code = ad.getProduct_code();
             int quantity = ad.getQuantity();
             double discount = ad.getDiscount();
             double price = ad.getPrice() ;
             String pro_date =ad.getPro_date() ;
             String exp_date = ad.getExp_date() ;
             int category_id  = ad.getCategory_id();
             data.add(new Admin_oop(product_name,product_code,quantity,discount,price,pro_date,exp_date,category_id));
        }
    }
    
      
        /*===================================Function Load================================================*/
    
    //public void searchMethod()
    
    @Override
    public void initialize(URL url, ResourceBundle rb) {
        //choicesearch.setOnAction(this::searchByCategory);   
        Load();
        product_name.setCellValueFactory(new PropertyValueFactory<Admin_oop,String>("product_name"));
        product_code.setCellValueFactory(new PropertyValueFactory<Admin_oop,Integer>("product_code"));
       quantity.setCellValueFactory(new PropertyValueFactory<Admin_oop,Integer>("quantity"));
        discount.setCellValueFactory(new PropertyValueFactory<Admin_oop,Double>("discount"));
        price.setCellValueFactory(new PropertyValueFactory<Admin_oop,Double>("price"));
        pro_date.setCellValueFactory(new PropertyValueFactory<Admin_oop,String>("pro_date"));
        exp_date.setCellValueFactory(new PropertyValueFactory<Admin_oop,String>("exp_date"));
        category_id.setCellValueFactory(new PropertyValueFactory<Admin_oop,Integer>("category_id"));
        
        
         
		
//		// 2. Set the filter Predicate whenever the filter changes.
//		searchbar.textProperty().addListener((observable, oldValue, newValue) -> {
//			filteredData.setPredicate(admin_oop -> {
//				// If filter text is empty, display all persons.
//								
//				if (newValue == null || newValue.isEmpty()) {
//					return true;
//				}
//				
//				// Compare first name and last name of every person with filter text.
//				String lowerCaseFilter = newValue.toLowerCase();
//				
//				if (admin_oop.getProduct_name().toLowerCase().indexOf(lowerCaseFilter) != -1 ) {
//					return true; // Filter matches first name.
//				} else if (admin_oop.getPro_date().toLowerCase().indexOf(lowerCaseFilter) != -1) {
//					return true; // Filter matches last name.
//				}
//                                else if (admin_oop.getExp_date().toLowerCase().indexOf(lowerCaseFilter) != -1){
//                                 return true;
//                                }
//                                    
//                                
//				else if (String.valueOf(admin_oop.getCategory_id()).indexOf(lowerCaseFilter)!=-1)
//				     return true;
//				     else  
//				    	 return false; // Does not match.
//			});
//		});
                
                // 3. Wrap the FilteredList in a SortedList. 
		
		
		// 4. Bind the SortedList comparator to the TableView comparator.
		// 	  Otherwise, sorting the TableView would have no effect.
//		sortedData.comparatorProperty().bind(my_table.comparatorProperty());
                
		

		// 5. Add sorted (and filtered) data to the table.
		
        my_table.setItems(data);
  

        
        
    }

    
    /**
     * Initializes the controller class.
     */
     

    
    
            /*===================================Function searchbycategory================================================*/
           public void searchByname(ActionEvent event){
           String string = searchbar.getText();
         
           Admin_oop admn = new Admin_oop();
           admn=Admin_implementation.Searchbyname(string);
            my_table.getItems().clear();
             final ObservableList<Admin_oop> elementSearched = FXCollections.observableArrayList();
             elementSearched.add(admn);
             my_table.setItems(elementSearched);
           
           }
    
    
    
    
    
        /*===================================Function search by category================================================*/

   
 @FXML
    void submitter(ActionEvent event){
           code_input.setEditable(true);
     Admin_oop admin = new Admin_oop(name_input.getText(),Integer.parseInt(code_input.getText())
             ,Integer.parseInt(quantity_input.getText()),Double.parseDouble(discount_input.getText()),Double.parseDouble(price_input.getText()),prod_input.getText()
             ,exp_input.getText(),Integer.parseInt(category_input1.getText()));
      final ObservableList<Admin_oop> user = my_table.getItems();
      user.add(admin);
      
    Admin_implementation admin_add = new Admin_implementation();
    admin_add.Add(admin);
    Load();
     name_input.setText("");
        code_input.setText("");
        quantity_input.setText("");
        discount_input.setText("");
        price_input.setText("");
        prod_input.setText("");
        exp_input.setText("");
        category_input1.setText("");
        name_input.requestFocus();

      my_table.setItems(user);
      
      
    }
    @FXML
    void remover(ActionEvent event){
        code_input.setEditable(true);
       int selecteditem=my_table.getSelectionModel().getSelectedIndex();
       Admin_oop removal=data.get(selecteditem);
       // Admin_oop adm = new Admin_oop();
        Admin_implementation adm2 = new Admin_implementation();
       adm2.Delete_by_id(removal.getProduct_code());
       Load();
       name_input.setText("");
        code_input.setText("");
        quantity_input.setText("");
        discount_input.setText("");
        price_input.setText("");
        prod_input.setText("");
        exp_input.setText("");
        category_input1.setText("");
                 my_table.setItems(data);

       //my_table.getItems().remove(selecteditem);
    }
    @FXML
    void selected(MouseEvent event){
        int selecteditem=my_table.getSelectionModel().getSelectedIndex();
       Admin_oop clicked=(Admin_oop)my_table.getSelectionModel().getSelectedItem();
        name_input.setText(clicked.getProduct_name());
        code_input.setText(String.valueOf(clicked.getProduct_code()));
        quantity_input.setText(String.valueOf( clicked.getQuantity()));
        discount_input.setText(String.valueOf(clicked.getDiscount()));
        price_input.setText(String.valueOf(clicked.getPrice()));
        prod_input.setText(String.valueOf(clicked.getPro_date()));
        exp_input.setText(String.valueOf(clicked.getExp_date()));
        category_input1.setText(String.valueOf(clicked.getCategory_id()));
       
            
        code_input.setEditable(false);
        
        
//        Admin_implementation adm3 = new Admin_implementation();
//        adm3.Update(updater);
//        Load();
        
//       name_input.setText("");
//        code_input.setText("");
//        quantity_input.setText("");
//        discount_input.setText("");
//        price_input.setText("");
//        prod_input.setText("");
//        exp_input.setText("");
//        category_input1.setText("");
//        name_input.requestFocus();

        
    }
    @FXML
    void update(ActionEvent event){
           code_input.setEditable(true);
         Admin_implementation adm3 = new Admin_implementation();
       Admin_oop admin_4 = new Admin_oop(name_input.getText(),Integer.parseInt(code_input.getText())
             ,Integer.parseInt(quantity_input.getText()),Double.parseDouble(discount_input.getText()),Double.parseDouble(price_input.getText()),prod_input.getText()
             ,exp_input.getText(),Integer.parseInt(category_input1.getText()));
       
        adm3.Update(admin_4);
           Load();
              name_input.setText("");
        code_input.setText("");
        quantity_input.setText("");
        discount_input.setText("");
        price_input.setText("");
        prod_input.setText("");
        exp_input.setText("");
        category_input1.setText("");
        name_input.requestFocus();
         my_table.setItems(data);
       
        

    }
      @FXML
     public void reload(ActionEvent event){
        Load();
         my_table.setItems(data);
    }
         public void Back(ActionEvent event) throws IOException {
        root = FXMLLoader.load(getClass().getResource("Admin.fxml"));
        stage = (Stage)((Node)event.getSource()).getScene().getWindow();
        scene= new Scene(root);
        stage.setScene(scene);
        stage.show();
    }
    
   
    
 
    
    
    
}
