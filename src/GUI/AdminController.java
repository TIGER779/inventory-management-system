/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/javafx/FXMLController.java to edit this template
 */
package GUI;

import GUI.oopController.Admin_implementation;
import GUI.oopController.supplier;
import GUI.oopModel.client_oop;
import java.io.IOException;
import java.net.URL;
import java.util.ArrayList;
import java.util.Calendar;
import java.util.GregorianCalendar;
import java.util.ResourceBundle;
import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.fxml.Initializable;
import javafx.scene.Node;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.scene.control.Alert;
import javafx.scene.control.Button;
import javafx.scene.control.ButtonType;
import javafx.scene.control.TextArea;
import javafx.scene.image.ImageView;
import javafx.scene.layout.AnchorPane;
import javafx.scene.paint.Color;
import javafx.stage.Stage;

public  class AdminController extends GUI.oopController.Admin_implementation implements Initializable {
    public Button About;
    public Button operation;
    public Button supplier;
    public Button report;
    public Button soon;




    public AnchorPane AnchorPaneCategories;
    @FXML
    private Stage stage;
    @FXML
    private Scene scene;
    @FXML
    private Parent root;
    @FXML
    public ImageView Red_notify;
    @FXML
    private TextArea NotificationMessage;
     Object value = String.valueOf("o");
        ArrayList<String> notifydata2= Admin_implementation.list_data2("exp_date", value);
           ArrayList<String> notifydata= Admin_implementation.list_data2("product_name", value);
           ArrayList<String> notifyexpirednames= new  ArrayList<String>();
     
        
    @Override
    public void initialize(URL url, ResourceBundle rb) {
         Calendar calendar = new GregorianCalendar();
         
            for(int i =0 ; i< notifydata2.size();i++){
                
                  String date = notifydata2.get(i);
                 String[] datepatrs = date.split("-");
            
             int dayOfExpiration = Integer.parseInt(datepatrs[2]);
        int monthOfExpiration = Integer.parseInt(datepatrs[1]);
        int yearOfExpiration = Integer.parseInt(datepatrs[0]);
        int presentmonth = calendar.get(Calendar.MONTH) + 1;

        if (dayOfExpiration - calendar.get(Calendar.DATE) <= 2 && monthOfExpiration == presentmonth && yearOfExpiration == calendar.get(Calendar.YEAR)) {
           Red_notify.setOpacity(1);
           int caretposition=NotificationMessage.getCaretPosition();
            NotificationMessage.insertText(caretposition," the " +notifydata.get(i)+ " will expire soon  " +"\n");
//           notifyexpirednames.set(notifyexpirednames.size(),notifydata.get(i) );
           
        } else if (calendar.get(Calendar.DATE) - dayOfExpiration >= 2 && (monthOfExpiration + 11) == presentmonth && (yearOfExpiration + 1) == calendar.get(Calendar.YEAR)) {
            Red_notify.setOpacity(1);
              int caretposition=NotificationMessage.getCaretPosition();
            NotificationMessage.insertText(caretposition," the " +notifydata.get(i)+ " will expire soon  " +"\n");

        } else if (calendar.get(Calendar.DATE) - dayOfExpiration >= 2 && (monthOfExpiration + 1) == presentmonth && yearOfExpiration == calendar.get(Calendar.YEAR)) {
            Red_notify.setOpacity(1);
                       int caretposition=NotificationMessage.getCaretPosition();
            NotificationMessage.insertText(caretposition," the " +notifydata.get(i)+ " will expire soon  " +"\n");

        }
            
        }
       

       
    }
    



    public void About(ActionEvent event) throws IOException {
        root = FXMLLoader.load(getClass().getResource("about.fxml"));
        stage = (Stage)((Node)event.getSource()).getScene().getWindow();
        scene= new Scene(root);
        stage.setScene(scene);
        stage.show();
    }
     public void NotificationButton() {
        if (Red_notify.getOpacity() == 1) {
              int caretposition=NotificationMessage.getCaretPosition();
              
            for(int i =0 ; i <  notifyexpirednames.size();i++ ){
            NotificationMessage.insertText(caretposition,notifyexpirednames.get(i)  + " will expire soon " +"\n");
            caretposition=NotificationMessage.getCaretPosition();
            }

            NotificationMessage.setOpacity(1);
            Red_notify.setOpacity(0);
        }
}

    public void Supplier(ActionEvent event)throws IOException{
        root=FXMLLoader.load(getClass().getResource("Supplier.fxml"));
        stage = (Stage)((Node)event.getSource()).getScene().getWindow();
        scene= new Scene(root);
        stage.setScene(scene);
        stage.show();
    }

    public void Report(ActionEvent event)throws IOException{
        root=FXMLLoader.load(getClass().getResource("statsreport.fxml"));
        stage = (Stage)((Node)event.getSource()).getScene().getWindow();
        scene= new Scene(root);
        stage.setScene(scene);
        stage.show();
    }

    public void soon(ActionEvent event)throws IOException{
        soon.setText("STAY TUNED");
    }

    public void Operations(ActionEvent event)throws IOException{
        root=FXMLLoader.load(getClass().getResource("productmodule.fxml"));
        stage = (Stage)((Node)event.getSource()).getScene().getWindow();
        scene= new Scene(root);
        stage.setScene(scene);
        stage.show();
    }
    public void Back(ActionEvent event) throws IOException {
        root = FXMLLoader.load(getClass().getResource("Admin.fxml"));
        stage = (Stage)((Node)event.getSource()).getScene().getWindow();
        scene= new Scene(root);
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
