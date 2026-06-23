/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/javafx/FXMLController.java to edit this template
 */
package GUI;


import GUI.oopModel.login_oop;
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
import java.util.ResourceBundle;

public class YourAccountController implements Initializable {

    public Button clienthome_button;
    public Button edityourdata_button;
    public Button lofout_button;
 

    @FXML
    private TextField username_textfield ;
   
    @FXML
    private PasswordField passwordField;
    Stage stage;
    private Parent root;
    private Scene scene;


    public void initialize(URL location, ResourceBundle resources) {
        //---------Database----------
        //setting the textfields text
        //inside each setter should be a getter of it's value from the database
        
        username_textfield.setText(login_oop.getUsername());
        username_textfield.setEditable(false);
       
        passwordField.setText(login_oop.getUser_pass());
        passwordField.setEditable(false);

    }

    public void goToEditingData(ActionEvent event) throws IOException {
        root = FXMLLoader.load(getClass().getResource("AccountEdit.fxml"));
        stage = (Stage)((Node)event.getSource()).getScene().getWindow();
        scene = new Scene(root);
        stage.setScene(scene);
        stage.show();
    }
    public void goToClientHome(ActionEvent event) throws IOException {
        Parent root = FXMLLoader.load(getClass().getResource("Client.fxml"));
        stage = (Stage)((Node)event.getSource()).getScene().getWindow();
        scene = new Scene(root);
        stage.setScene(scene);
        stage.show();
    }

    public void logOut(ActionEvent event) throws IOException {

        Alert alert = new Alert(Alert.AlertType.CONFIRMATION);
        alert.setTitle("Logout");
        alert.setHeaderText("you're about to logout");
        alert.setContentText("do you want to save before exiting");

        if(alert.showAndWait().get() == ButtonType.OK){
            Parent root = FXMLLoader.load(getClass().getResource("fx.fxml"));
            stage = (Stage)((Node)event.getSource()).getScene().getWindow();
            scene = new Scene(root);
            stage.setScene(scene);
            stage.show();
        }
    }
}

