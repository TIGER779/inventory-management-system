/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/javafx/FXMLController.java to edit this template
 */
package GUI;

import GUI.oopController.reportforadmin;
import java.io.IOException;
import javafx.beans.binding.Binding;
import javafx.beans.binding.Bindings;
import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import javafx.fxml.FXML;
import javafx.fxml.Initializable;
import javafx.scene.chart.BarChart;
import javafx.scene.chart.PieChart;
import javafx.scene.chart.XYChart;

import java.net.URL;
import java.util.ArrayList;
import java.util.Objects;
import java.util.ResourceBundle;
import javafx.event.ActionEvent;
import javafx.fxml.FXMLLoader;
import javafx.scene.Node;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.scene.control.Button;
import javafx.scene.control.TextArea;
import javafx.stage.Stage;

/**
 * FXML Controller class
 *
 * @author LAPTOP
 */

public class StatsreportController extends GUI.oopController.reportforadmin implements Initializable {
     @FXML
     PieChart pieforcategory;
     @FXML
     BarChart<String,Integer> barforbroducts;

     @FXML
     BarChart<String,Double> barforcategories;
     
     @FXML
      TextArea profit_text_id; 
     @FXML
    Button back_to_admin;
    @FXML
    private Stage stage;
    @FXML
    private Scene scene;
    @FXML
    private Parent root;

    /**
     * Initializes the controller class.
     */
       Object value= Integer.valueOf(5);
       Object value2 = Double.valueOf(2);
      ArrayList<Integer> category_pk = reportforadmin.list_data2("category_code", value, "product_category");
      ArrayList<Integer> category_fk = reportforadmin.list_data2("category_id", value, "product_admin");
       ArrayList<Integer> quantity = reportforadmin.list_data2("quantity", value, "product_admin");
        ArrayList<Double> price = reportforadmin.list_data2("price", value2, "product_admin");

        int count = 0 ; 
        double total_cost=0;

     
    @Override
    public void initialize(URL url, ResourceBundle rb)  {
         ObservableList<PieChart.Data> piecharDate = FXCollections.observableArrayList();
       
        
        for(int i =0 ; i <category_pk.size();i++ ){
              
            
        for(int j = 0 ; j<category_fk.size();j++){
           if(Objects.equals(category_pk.get(i), category_fk.get(j))){
               count++;
           
           }  
           }
        piecharDate.add( piecharDate.size() , new PieChart.Data( reportforadmin.SearchtoGetcategoryname(category_pk.get(i)) ,count));
           count=0; 
            }
        
        
        
        
        
        //   //representation of category name and quantity  with respect to other categories
    

        piecharDate.forEach(data -> data.nameProperty().bind(Bindings.concat(
                data.getName()," amount:",data.pieValueProperty()

        )));
        pieforcategory.getData().addAll(piecharDate);

        XYChart.Series<String,Integer>series1= new XYChart.Series();
        series1.setName("number of each product");
        
        for(int i =0 ; i< quantity.size();i++){
        
          series1.getData().add(new XYChart.Data(reportforadmin.SearchtoGetProductname(quantity.get(i),"quantity"),quantity.get(i)));
        
        
        }
      
       
        barforbroducts.getData().addAll(series1);

        XYChart.Series<String,Double>series2= new XYChart.Series<String,Double>();
        series2.setName("price of each product ");
          for(int i =0 ; i< price.size();i++){
        
          series2.getData().add(new XYChart.Data(reportforadmin.SearchtoGetProductname2(price.get(i),"price"),price.get(i)));
        
        
        }
      

        barforcategories.getData().addAll(series2);
       for(int i =0 ; i< price.size();i++){
        total_cost+=price.get(i)*quantity.get(i);
          
      
       }
       profit_text_id.setText("the expected profit = "+ total_cost);
       
       
       
       


    }    
    
    
    
       public void Back(ActionEvent event) throws IOException {
        root = FXMLLoader.load(getClass().getResource("Admin.fxml"));
        stage = (Stage)((Node)event.getSource()).getScene().getWindow();
        scene= new Scene(root);
        stage.setScene(scene);
        stage.show();
    }
    
}

  
