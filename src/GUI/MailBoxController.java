/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/javafx/FXMLController.java to edit this template
 */
package GUI;

import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.fxml.Initializable;
import javafx.geometry.Insets;
import javafx.scene.Node;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.control.TextArea;
import javafx.scene.control.TextField;
import javafx.scene.layout.HBox;
import javafx.scene.text.Font;
import javafx.scene.text.FontPosture;
import javafx.scene.text.FontWeight;
import javafx.stage.Stage;

import java.io.IOException;
import java.net.URL;
import java.util.Date;
import java.util.ResourceBundle;

public class MailBoxController implements Initializable {
    public Button home_button;
    public TextArea textarea;
    @FXML
    private Scene scene;
    @FXML
    private Stage stage;
    @FXML
    private Parent root;


    public void testmethod(ActionEvent event){
        textarea.setText("product1 50$");
    }
    public void initialize(URL location, ResourceBundle resources) {
        setTextArea();
    }


    public void setTextArea(){
        int total_cost=0;
      
         int caretposition=textarea.getCaretPosition();
         
             textarea.insertText(caretposition,
                     "ProductName          Cost \n"+
                  "****************************************\n"   
             
             );
             caretposition=textarea.getCaretPosition();
            for(int i = 0 ; i<publici_nputs.getProduct_name().size(); i++){
            
            

        textarea.insertText(caretposition,
                      publici_nputs.getProduct_name().get(i)+"             "+ publici_nputs.getProduct_price().get(i)+"\n");
            
                total_cost+=publici_nputs.getProduct_price().get(i);
               caretposition=textarea.getCaretPosition();
        }
                           textarea.insertText(caretposition, "*****************************************"+"\n"+
                                 "total cost = "  + total_cost
                                   );
                           

            
                          
                        
        textarea.setEditable(false);


    }



    public void goToClientHome(ActionEvent event) throws IOException {
        root = FXMLLoader.load(getClass().getResource("Client.fxml"));
        stage = (Stage)((Node)event.getSource()).getScene().getWindow();
        scene = new Scene(root);
        stage.setScene(scene);
        stage.show();
    }
}
