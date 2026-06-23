/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/javafx/FXMLController.java to edit this template
 */
package GUI;

import GUI.oopModel.login_oop;
import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.scene.Node;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.scene.control.Button;
import javafx.scene.control.PasswordField;
import javafx.scene.control.RadioButton;
import javafx.scene.control.TextField;
import javafx.stage.Stage;

import java.io.IOException;
import javafx.scene.control.Alert;
import javafx.scene.control.ButtonType;

public class SignUpController extends GUI.oopController.signup_implementation {

    private Stage stage;
    private Scene scene;
    private Parent root;
    @FXML
    TextField username_signup;
    @FXML
    PasswordField password_signup;
    @FXML
    Button signup_button,login_button;
    @FXML
    private RadioButton rButton_client, rButton_admin;


    public void signUp(ActionEvent event) throws IOException, Exception {
        login_oop member= new login_oop();
             
         member.setUsername(username_signup.getText());
        member.setUser_pass(  password_signup.getText());
        

        if(rButton_client.isSelected()) {
            //put the data in the clients database
            
            member.setUser_type("client");
             singnp_new_account(member);
        }
        else if(rButton_admin.isSelected()) {
            //put the data in the admins database
             member.setUser_type("admin");
             singnp_new_account(member);
        }
       Alert alert = new Alert(Alert.AlertType.CONFIRMATION);
        alert.setTitle("Sign up");
        alert.setHeaderText("you're about to confirm signing up");
        alert.setContentText("sumbit");

        if(alert.showAndWait().get() == ButtonType.OK){
            Parent root = FXMLLoader.load(getClass().getResource("fx.fxml"));
            stage = (Stage)((Node)event.getSource()).getScene().getWindow();
            scene = new Scene(root);
            stage.setScene(scene);
            stage.show();
        }

    }
    public void logIn(ActionEvent event) throws IOException {
        FXMLLoader loader = new FXMLLoader(getClass().getResource("fx.fxml"));
        root = loader.load();
        stage = (Stage)((Node)event.getSource()).getScene().getWindow();
        scene = new Scene(root);
        stage.setScene(scene);
        stage.show();
    }
}
