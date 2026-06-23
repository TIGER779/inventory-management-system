/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/javafx/FXMLController.java to edit this template
 */
package GUI;


import GUI.oopController.Admin_implementation;
import GUI.oopController.client_implementation;
import GUI.oopModel.Admin_oop;
import GUI.oopModel.client_oop;
import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.fxml.Initializable;
import javafx.scene.Node;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.scene.control.*;
import javafx.scene.layout.AnchorPane;
import javafx.stage.Stage;

import java.io.IOException;
import java.net.URL;
import java.util.List;
import java.util.ResourceBundle;
import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import javafx.scene.control.cell.PropertyValueFactory;
import javafx.scene.input.MouseEvent;

public class ClientController extends GUI.oopController.cart  implements Initializable {

     int selecteditem=-1;
    public Button add_button;
    public Button search_button ;
    public Button youracc_button ;


    public Button mailbox_button;
    public Button cart_button;
    @FXML
    AnchorPane our_pane;
    @FXML
    private Stage stage;
    private Scene scene;
    private Parent root;
    
    @FXML
     TableView client_table;

    @FXML
    private Label myLabel;
    
    
    @FXML
    TableColumn category_name;
    @FXML
    TableColumn product_name;
    @FXML
    TableColumn discount;
    @FXML
    TableColumn price;
    @FXML
    TableColumn product_id;
    @FXML
    TableColumn price_after_discount;
  

    @FXML
    private ChoiceBox<String> myChoiceBox;

         final ObservableList<client_oop> data = FXCollections.observableArrayList();

    //..........................................LOAD................................................//
        public void Load(){
        client_implementation client = new client_implementation();
        List<client_oop> list = client.list();
        client_table.getItems().clear();
        for(client_oop cl: list)
        {
           
             String category_name =cl.getCategory_name();
             String product_name = cl.getProduct_name();
          
             double discount = cl.getDiscount();
             double price = cl.getPrice() ;
             int product_id =cl.getProduct_id() ;
             int priceAfterDiscount = cl.getPrice_after_discount() ;
             
             data.add(new client_oop(category_name, product_name,discount,price,product_id,priceAfterDiscount));
        }
    }
  //..........................................LOAD................................................//


    public void initialize(URL location, ResourceBundle resources) {
        Load();
         category_name.setCellValueFactory(new PropertyValueFactory<client_oop,String>("category_name"));
        product_name.setCellValueFactory(new PropertyValueFactory<client_oop,String>("product_name"));
       
        discount.setCellValueFactory(new PropertyValueFactory<client_oop,Double>("discount"));
        price.setCellValueFactory(new PropertyValueFactory<client_oop,Double>("price"));
       product_id.setCellValueFactory(new PropertyValueFactory<client_oop,Integer>("product_id"));
       price_after_discount.setCellValueFactory(new PropertyValueFactory<client_oop,Integer>("price_after_discount"));
        
        client_table.setItems(data);
        

//        myChoiceBox.getItems().addAll(serchatigory);
        //myChoiceBox.setOnAction(this::setCatigory);

    }
    public void setCatigory(ActionEvent event) {
        //some lines to set the category of the products
    }
    public void goToCart(ActionEvent event) throws IOException {
        root = FXMLLoader.load(getClass().getResource("cart.fxml"));
        stage = (Stage)((Node)event.getSource()).getScene().getWindow();
        scene = new Scene(root);
        stage.setScene(scene);
        stage.show();
    }
    public void goToYourAcc(ActionEvent event) throws IOException {
        Parent root = FXMLLoader.load(getClass().getResource("yourAccount.fxml"));
        stage = (Stage)((Node)event.getSource()).getScene().getWindow();
        scene = new Scene(root);
        stage.setScene(scene);
        stage.show();
    }
    public void goToMailBox(ActionEvent event) throws IOException {
        Parent root = FXMLLoader.load(getClass().getResource("MailBox.fxml"));
        stage = (Stage)((Node)event.getSource()).getScene().getWindow();
        scene = new Scene(root);
        stage.setScene(scene);
        stage.show();
    }

    public void addProduct(ActionEvent event){
     if(selecteditem==-1){
         
         
         Alert alert = new Alert(Alert.AlertType.CONFIRMATION);
           alert.setTitle("warning");
        alert.setHeaderText("you're trying to access an empry field");
        alert.setContentText("try again and select ");
if(alert.showAndWait().get() == ButtonType.OK){

}
     }
     else{
            
           client_oop clicked=data.get(selecteditem);
       Add(clicked);
       selecteditem=-1;
     }
      
        
        }
    public void selected(MouseEvent event){
        
          selecteditem=client_table.getSelectionModel().getSelectedIndex();
                
                
   }


}
