/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/javafx/FXMLController.java to edit this template
 */
package GUI;

import GUI.oopModel.login_oop;
import java.net.URL;
import java.util.ResourceBundle;
import javafx.fxml.Initializable;

import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.scene.Node;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.scene.control.*;
import javafx.scene.image.Image;
import javafx.scene.image.ImageView;
import javafx.stage.Stage;

import java.io.IOException;

/**
 * FXML Controller class
 *
 * @author LAPTOP
 */
public class FxController extends GUI.oopController.Login_implementation  {

    login_oop member=new login_oop();
 
        

      public Label loginLabel;
    @FXML
    private Stage stage;
    private Scene scene;
    private Parent root;
    @FXML
    TextField username_login;
    @FXML
    PasswordField password_login;
    @FXML
    ImageView imageview_login;
    @FXML
    private RadioButton rButton_client, rButton_admin;
    @FXML
    Button button_login,button_signup ;
    @FXML
    private ToggleGroup AdminOrClient;
    public static String username;

    public static void setUsername(String username)  {
        FxController.username = username;
    }

    public static String getUsername() {
        return username;
    }
    

    public void signUp(ActionEvent event) throws IOException {
        Parent root = FXMLLoader.load(getClass().getResource("SignUp.fxml"));
        stage = (Stage)((Node)event.getSource()).getScene().getWindow();
        scene = new Scene(root);
        stage.setScene(scene);
        stage.show();
    }


//    public boolean isClientEmailFound(){
//        //check if is found, and it's type is client
//        //returns true if the email found
//        String usernameLoginText = username_login.getText();
//        String passwordLoginText = password_login.getText();
//        if( ( usernameLoginText.equalsIgnoreCase("omar123") )  && ( passwordLoginText.equalsIgnoreCase("123456")  ) ){
//            setUsername(usernameLoginText);
//            return true;
//        }
//        else
//            return false;
//    }
//    public boolean isAdminEmailFound(){
////        check if is found, and it's type is admin
////        returns true if the email found
//         
//        String usernameLoginText = username_login.getText();
//        String passwordLoginText = password_login.getText();
//        if( ( usernameLoginText.equalsIgnoreCase("omar123") )  && ( passwordLoginText.equalsIgnoreCase("123456")  ) ){
//            setUsername(usernameLoginText);
//            return true;
//        }
//        else
//            return false;
//    }

    public void login(ActionEvent event) throws IOException, Exception {
        login_oop member=new login_oop();
                member.setUsername(username_login.getText());
                member.setUser_pass(password_login.getText());
        if(rButton_client.isSelected()) {
          
            member.setUser_type("client");
            
            if(isAccountFounded(member ) == true){
                FXMLLoader loader = new FXMLLoader(getClass().getResource("Client.fxml"));
                root = loader.load();
                stage = (Stage)((Node)event.getSource()).getScene().getWindow();
                scene = new Scene(root);
                stage.setScene(scene);
                stage.show();
            }
            else {
                Alert alert = new Alert(Alert.AlertType.CONFIRMATION);
                alert.setTitle("Login Error");
                alert.setHeaderText("Your username or password is wrong");
                alert.setContentText("Try again");
                if(alert.showAndWait().get() == ButtonType.OK) {
                    username_login.setText("");
                    password_login.setText("");
                    rButton_client.setSelected(false);
                }
            }
        }
        else if(rButton_admin.isSelected()) {
             member.setUser_type("admin");
               if(isAccountFounded(member ) == true){
                FXMLLoader loader = new FXMLLoader(getClass().getResource("Admin.fxml"));
                root = loader.load();
                stage = (Stage)((Node)event.getSource()).getScene().getWindow();
                scene = new Scene(root);
                stage.setScene(scene);
                stage.show();
            }
            else {
                Alert alert = new Alert(Alert.AlertType.CONFIRMATION);
                alert.setTitle("Login Error");
                alert.setHeaderText("Your username or password is wrong");
                alert.setContentText("Try again");
                if(alert.showAndWait().get() == ButtonType.OK) {
                    username_login.setText("");
                    password_login.setText("");
                    rButton_admin.setSelected(false);
                }
            }
        }


    }
    //Image myImage = new Image(getClass().getResourceAsStream("C:\\Users\\LAPTOP\\Documents\\NetBeansProjects\\inventoryprogect\\src\\GUI\\image\\inventoryImg1_login.jpg"));  
}
