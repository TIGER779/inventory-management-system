/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package GUI.oopModel;


public class client_oop {
    
    private String category_name;
    private String product_name;
    private double discount;
    private double price;
    private int product_id;
    private int price_after_discount;
    public client_oop( String category_name,  String product_name, double discount ,double price,int product_id,int price_after_discount ){
      this.category_name=category_name;
      this.product_name=product_name;
      this.discount=discount;
      this.price=price;
      this.product_id=product_id;
      this.price_after_discount=price_after_discount;
        }
    
   public client_oop(){
       
   }
   public client_oop(String product_name,int product_id,int price_after_discount){
       this.product_name=product_name;
       this.product_id=product_id;
       this.price_after_discount=price_after_discount;
   }

    public String getCategory_name() {
        return category_name;
    }

    public void setCategory_name(String category_name) {
        this.category_name = category_name;
    }

    public String getProduct_name() {
        return product_name;
    }

    public void setProduct_name(String product_name) {
        this.product_name = product_name;
    }

    public double getDiscount() {
        return discount;
    }

    public void setDiscount(double discount) {
        this.discount = discount;
    }

    public double getPrice() {
        return price;
    }

    public void setPrice(double price) {
        this.price = price;
    }

    public int getProduct_id() {
        return product_id;
    }

    public void setProduct_id(int product_id) {
        this.product_id = product_id;
    }

    public int getPrice_after_discount() {
        
        
        return price_after_discount;
    }

    public void setPrice_after_discount(int price_after_discount) {
        
        this.price_after_discount = (int)price-(int)(discount*price);
    }
    
   
    
   }
