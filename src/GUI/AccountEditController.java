/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/javafx/FXMLController.java to edit this template
 */
package GUI;

import GUI.oopModel.login_oop;
import javafx.event.ActionEvent;
import javafx.fxml.FXMLLoader;
import javafx.fxml.Initializable;
import javafx.scene.Node;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.scene.control.PasswordField;
import javafx.scene.control.TextField;
import javafx.stage.Stage;

import java.io.IOException;
import java.net.URL;
import java.util.ResourceBundle;
import javafx.scene.control.Alert;
import javafx.scene.control.ButtonType;


public class AccountEditController extends GUI.oopController.client_implementation implements Initializable     {
    public PasswordField passwordField;
    public TextField username_textfield;
 
      private Scene scene;
    private Stage stage;
    private Parent root;


    public void editSubmit(ActionEvent event){
        
      

           Alert alert = new Alert(Alert.AlertType.CONFIRMATION);
           
        alert.setTitle(" Editing data");
        alert.setHeaderText("you're about to edit your data ");
        alert.setContentText("submit");
            if(alert.showAndWait().get() == ButtonType.OK){
              String newUsername = username_textfield.getText();
        String newPassword = passwordField.getText();
        Update(newUsername,newPassword);
        }
        
        
    }


    public void initialize(URL location, ResourceBundle resources){
        //---------Database------------
        //setting the textfields text
        //inside each setter should be a getter of it's value from the database
      
        username_textfield.setText(login_oop.getUsername());
      
        passwordField.setText(login_oop.getUser_pass());
        
    }

    public void goToClientHome(ActionEvent event) throws IOException {
        root = FXMLLoader.load(getClass().getResource("Client.fxml"));
        stage = (Stage)((Node)event.getSource()).getScene().getWindow();
        scene = new Scene(root);
        stage.setScene(scene);
        stage.show();
    }
}
