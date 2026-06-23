
package GUI.oopModel;

import GUI.oopController.Admin_implementation;
import java.util.List;


public class Admin_oop {
    private String product_name;
    private int product_code;
    private int quantity;
    private double discount;
    private double price;
    private String pro_date;
    private String exp_date ;
    private int category_id ;
    public Admin_oop(){
        
    }
    public Admin_oop(String product_name, int product_code, int quantity,double discount,double price,String pro_date,String exp_date,int category_id){
     this.product_name = product_name;
     this.product_code = product_code;
     this.quantity = quantity;
     this.discount= discount;
     this.price = price;
     this.pro_date = pro_date;
     this.exp_date= exp_date;
     this.category_id = category_id;
    }

    public String getProduct_name() {
        return product_name;
    }

    public void setProduct_name(String product_name) {
        this.product_name = product_name;
    }

    public int getProduct_code() {
        return product_code;
    }

    public void setProduct_code(int product_code) {
        this.product_code = product_code;
    }

    public int getQuantity() {
        return quantity;
    }

    public void setQuantity(int quantity) {
        this.quantity = quantity;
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

    public String getPro_date() {
        return pro_date;
    }

    public void setPro_date(String pro_date) {
        this.pro_date = pro_date;
    }

    public String getExp_date() {
        return exp_date;
    }

    public void setExp_date(String exp_date) {
        this.exp_date = exp_date;
    }

    public int getCategory_id() {
        return category_id;
    }

    public void setCategory_id(int category_id) {
        this.category_id = category_id;
    }


    }

