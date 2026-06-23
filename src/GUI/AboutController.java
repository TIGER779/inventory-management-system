/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/javafx/FXMLController.java to edit this template
 */
package GUI;
import javafx.animation.TranslateTransition;
import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.scene.Node;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.scene.control.Label;
import javafx.scene.control.TextField;
import javafx.scene.paint.Color;
import javafx.stage.Stage;
import javafx.util.Duration;

import java.io.IOException;

 

/**
 * FXML Controller class
 *
 * @author LAPTOP
 */
public class AboutController   {
@FXML
    private Stage stage;
    @FXML
    private Scene scene;
    @FXML
    private Parent root;

    public Label name,email,password,Editname,Editemail,Editpassword;
    public Label LabelShow;
    public TextField NameText,EmailText,PassText;
    /**
     * Initializes the controller class.
     */ public void Back(ActionEvent event) throws IOException {
        root = FXMLLoader.load(getClass().getResource("Admin.fxml"));
        stage = (Stage)((Node)event.getSource()).getScene().getWindow();
        scene= new Scene(root);
        stage.setScene(scene);
        stage.show();
    }

    public void appearName(ActionEvent event){
        name.setText("username      : Omar ayman farouk ahmed");
        name.setTextFill(Color.rgb(000,000,000));

        email.setTextFill(Color.rgb(220,210,204));
        password.setTextFill(Color.rgb(220,210,204));
    }

    public void appearLogin(ActionEvent event){
        email.setText("email             : omar.a.a.");
        email.setTextFill(Color.rgb(000,000,000));
        password.setText("password      : omar");
        password.setTextFill(Color.rgb(000,000,000));

        name.setTextFill(Color.rgb(220,210,204));
    }

    public void Edit(ActionEvent event){
        Editname.setTextFill(Color.WHITE);
        Editemail.setTextFill(Color.WHITE);
        Editpassword.setTextFill(Color.WHITE);
    }

    public void show(){
        TranslateTransition transition = new TranslateTransition();
        transition.setNode(LabelShow);
        transition.setByY(310);
        transition.setDuration(Duration.millis(1000));
        transition.play();
    }
       
    
}
