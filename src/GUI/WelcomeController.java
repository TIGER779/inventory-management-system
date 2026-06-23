/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/javafx/FXMLController.java to edit this template
 */
package GUI;


import java.io.IOException;
import javafx.animation.TranslateTransition;
import javafx.fxml.FXML;
import javafx.fxml.Initializable;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.image.ImageView;
import javafx.scene.transform.Translate;
import javafx.util.Duration;

import java.net.URL;
import java.util.ResourceBundle;
import javafx.event.ActionEvent;
import javafx.fxml.FXMLLoader;
import javafx.scene.Node;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.stage.Stage;

/**
 * FXML Controller class
 *
 * @author LAPTOP
 */
public class WelcomeController implements Initializable {

 @FXML
 private Button startbutton;
@FXML
Label totext;
@FXML
Label metroooo;
@FXML
ImageView imagebasket;
    @FXML
    private Stage stage;
    private Scene scene;
    @FXML
    private Parent root;


    @Override
    public void initialize(URL url, ResourceBundle resourceBundle) {
        TranslateTransition transition = new TranslateTransition();
        transition.setNode(totext);
        transition.setByY(-310);
        transition.setDuration(Duration.millis(1000));
        transition.play();
        TranslateTransition transition2 = new TranslateTransition();
        transition2.setNode(metroooo);
        transition2.setByY(-250);
        transition2.setDuration(Duration.millis(2000));
        transition2.play();
        TranslateTransition transition3 = new TranslateTransition();
        transition3.setNode(imagebasket);
        transition3.setByX(450);
        transition3.setDuration(Duration.millis(2000));

        transition3.play();
    }

    /**
     * Initializes the controller class.
     */
    
    
    public void buttonWelcome(ActionEvent event ) throws IOException{
        
        Parent root = FXMLLoader.load(getClass().getResource("fx.fxml"));
        stage = (Stage)((Node)event.getSource()).getScene().getWindow();
        scene = new Scene(root);
        stage.setScene(scene);
        stage.show();
    }
}
