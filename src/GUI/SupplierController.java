/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/javafx/FXMLController.java to edit this template
 */
package GUI;

import GUI.oopController.supplier;
import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.fxml.Initializable;
import javafx.scene.Node;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.scene.control.Button;
import javafx.scene.control.ChoiceBox;
import javafx.scene.control.Label;
import javafx.scene.image.ImageView;
import javafx.scene.input.MouseEvent;
import javafx.scene.layout.AnchorPane;
import javafx.scene.paint.Color;
import javafx.stage.Stage;

import java.io.IOException;
import java.net.URL;
import java.util.ArrayList;
import java.util.ResourceBundle;
import javafx.scene.control.TextField;
/**
 * FXML Controller class
 *
 * @author LAPTOP
 */

public class SupplierController extends GUI.oopController.supplier implements Initializable {
    public Button Back;
    public Button Add,Update,Delete;
    //public Button Me,Passwords,Events;
    public javafx.scene.control.Label label1,label2,label3;

    public ImageView ImageBasket;
    public int add,delete,update;


    public AnchorPane AnchorPaneCategories;
    @FXML
    private Stage stage;
    @FXML
    private Scene scene;
    @FXML
    private Parent root;
    @FXML
    private AnchorPane scenePane;
    @FXML
    private Label Label;
    @FXML
    private javafx.scene.control.ChoiceBox<String> ChoiceBox =new ChoiceBox<>();
    @FXML
     private TextField name_id,code_id;
    
    
    
    
    Object value = String.valueOf("o");
    ArrayList<String> supplier_member= supplier.list_data("supplier_name", value);


    public void Back(ActionEvent event) throws IOException {
        root = FXMLLoader.load(getClass().getResource("Admin.fxml"));
        stage = (Stage)((Node)event.getSource()).getScene().getWindow();
        scene= new Scene(root);
        stage.setScene(scene);
        stage.show();
    }
    /**
     * Initializes the controller class.
     */
    @Override
    public void initialize(URL url, ResourceBundle rb) {
        // TODO
         ChoiceBox.getItems().addAll(supplier_member);
        ChoiceBox.setOnAction(this::getFood);
         ChoiceBox.setOnAction(this::setfields);
        
    }

    public void getFood(ActionEvent event) {

        String mySupplier = ChoiceBox.getValue();
        Label.setText(mySupplier);
    }
    // buttons add,delete,update  //
    public void MathAdd(ActionEvent event){
        int newsuppliercode = Integer.parseInt(code_id.getText());
        
        String newsuppliername=  name_id.getText();
        supplier supplier_member = new supplier( newsuppliercode,newsuppliername);
        supplier.Add(supplier_member);
        ArrayList<String> supplier_member_array= supplier.list_data("supplier_name", value);
        
          ChoiceBox.getItems().clear();
         ChoiceBox.getItems().addAll(supplier_member_array);
        add++;
       
        label1.setText(add+" items has been added");
        name_id.setText("");
        code_id.setText("");
    }

    public void MathUpdate(ActionEvent event){
        
        
        
         int newsuppliercode = Integer.parseInt(code_id.getText());
         
         
          
         //supplier object(oldname,new code)+ newname 
         String newsuppliername=  name_id.getText();
          supplier supplier1 = new supplier(newsuppliercode,ChoiceBox.getValue());
        supplier.Update(supplier1,newsuppliername);
        
        
         ArrayList<String> supplier_member_array= supplier.list_data("supplier_name", value);
         ChoiceBox.getItems().clear();
         ChoiceBox.getItems().addAll(supplier_member_array);
        update++;
        label2.setText(update+" items has been updated");
         name_id.setText("");
        code_id.setText("");
        
        
    }

    public void MathDelete(ActionEvent event){
          supplier.Delete_by_name(ChoiceBox.getValue());
            ArrayList<String> supplier_member_array= supplier.list_data("supplier_name", value);
            ChoiceBox.getItems().clear();
         ChoiceBox.getItems().addAll(supplier_member_array);
            delete++;
            label3.setText(delete+" items has been deleted");
        }
    
    
    
    //green and notGreen//
    public void greenAdd(MouseEvent event){
        Add.setTextFill(Color.GREEN);
    }

    public void greenDelete(MouseEvent event){
        Delete.setTextFill(Color.GREEN);
    }

    public void greenUpdate(MouseEvent event){
        Update.setTextFill(Color.GREEN);
    }


    public void NotGreenAdd(MouseEvent event){
        Add.setTextFill(Color.rgb(220,210,204));
    }
    public void NotGreenDelete(MouseEvent event){
        Delete.setTextFill(Color.rgb(220,210,204));
    }
    public void NotGreenUpdate(MouseEvent event){
        Update.setTextFill(Color.rgb(220,210,204));
    }
    public void setfields(ActionEvent event){
        name_id.setText(ChoiceBox.getValue());
         String mySupplier = ChoiceBox.getValue();
        Label.setText(mySupplier);
    }
    
}
