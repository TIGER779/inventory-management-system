/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/javafx/FXMLController.java to edit this template
 */
package GUI;

import GUI.oopController.Admin_implementation;
import GUI.oopController.cart;
import GUI.oopController.client_implementation;
import GUI.oopModel.Admin_oop;
import GUI.oopModel.client_oop;
import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.scene.Node;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.scene.control.Alert;
import javafx.scene.control.Button;
import javafx.scene.control.ButtonType;
import javafx.stage.Stage;

import java.io.IOException;
import java.net.URL;
import java.util.List;
import java.util.ResourceBundle;
import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import javafx.fxml.Initializable;
import javafx.scene.control.TableColumn;
import javafx.scene.control.TableView;
import javafx.scene.control.cell.PropertyValueFactory;

public class CartController extends GUI.oopController.cart implements Initializable {
    public Button home_button;
    public Button buy_button;
    @FXML
    private Scene scene;
    @FXML
    private Stage stage;
    @FXML
    private Parent root;
      @FXML
     TableView carttable;
      
        @FXML
    TableColumn product_code1;
    @FXML
    TableColumn product_name1;
    @FXML
    TableColumn product_price1;
      
      
    
    
    
      final ObservableList<cart> data = FXCollections.observableArrayList();

    //..........................................LOAD................................................//
        public void Load(){
        cart cart1 = new cart();
        List<cart> list = cart1.list();
       carttable.getItems().clear();
        for(cart cr: list)
        {
           
             String product_name = cr.getProduct_name();
          
          
          
             int product_id =cr.getProduct_id() ;
             int priceAfterDiscount = cr.getPrice_after_discount() ;
             
             data.add(new cart( product_name,product_id,priceAfterDiscount));
        }
    }
  //..........................................LOAD................................................//
@Override
    public void initialize(URL url, ResourceBundle rb) {
            Load();
             product_code1.setCellValueFactory(new PropertyValueFactory<client_oop,Integer>("product_id"));
        product_name1.setCellValueFactory(new PropertyValueFactory<client_oop,String>("product_name"));
       
       product_price1.setCellValueFactory(new PropertyValueFactory<client_oop,Integer>("price_after_discount"));
         carttable.setItems(data);
        }




    public void buySubmit(ActionEvent event){
        
       
        
        Alert alert = new Alert(Alert.AlertType.CONFIRMATION);
        alert.setTitle("Order Submission");
        alert.setHeaderText("You're about to submit your order");
        alert.setContentText("Submit");

        if(alert.showAndWait().get() == ButtonType.OK ){
            System.out.println("You successfully submit your order!");
             Object value = String.valueOf("2");
        Object value2 =  Integer.valueOf(2);
        publici_nputs.setProduct_name(cart.list_data("product_name", value));
        publici_nputs.setProduct_price(cart.list_data("product_price", value2));
        cart.Delete_all_table();
         carttable.getItems().clear();
        
        }

       
       


        
    }



    public void goToClientHome(ActionEvent event) throws IOException {
        root = FXMLLoader.load(getClass().getResource("Client.fxml"));
        stage = (Stage)((Node)event.getSource()).getScene().getWindow();
        scene = new Scene(root);
        stage.setScene(scene);
        stage.show();
    }
    
    
    
    public void delete (ActionEvent event){
           int selecteditem=carttable.getSelectionModel().getSelectedIndex();
       cart removal=data.get(selecteditem);
       
        client_implementation remove = new client_implementation();
       remove.Delete_by_id(removal.getProduct_id());
       Load();
    }
   
 

    
   
}
