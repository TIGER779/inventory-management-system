/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package GUI;

import java.util.ArrayList;

/**
 *
 * @author LAPTOP
 */
public class publici_nputs {
     publici_nputs(){
       
    }
      private static ArrayList<String> product_name= new ArrayList<String>();
       private static ArrayList<Integer> product_price= new ArrayList<Integer>();
       
      


   

   
    //public String total(){}

    public static ArrayList<String> getProduct_name() {
        return product_name;
    }

    public static void setProduct_name(ArrayList<String> product_name) {
        publici_nputs.product_name = product_name;
    }

    public static ArrayList<Integer> getProduct_price() {
        return product_price;
    }

    public static void setProduct_price(ArrayList<Integer> product_price) {
        publici_nputs.product_price = product_price;
    }
}
