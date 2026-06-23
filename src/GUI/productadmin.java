/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package GUI;
import javafx.beans.property.SimpleStringProperty;
/**
 *
 * @author LAPTOP
 */
public class productadmin {
     private SimpleStringProperty name;
    private SimpleStringProperty id;
    private SimpleStringProperty exp_date;
    private SimpleStringProperty prod_date;
    private SimpleStringProperty categoty;
    private SimpleStringProperty quantity;
    private SimpleStringProperty price;

    public productadmin(String name,String id , String exp_date,String prod_date,String category,String quantity,String price){
        this.name=new SimpleStringProperty(name);
        this.id=new SimpleStringProperty(id);
        this.exp_date=new SimpleStringProperty(exp_date);
        this.prod_date=new SimpleStringProperty(prod_date);
        this.categoty=new SimpleStringProperty(category);
        this.quantity=new SimpleStringProperty(quantity);
        this.price=new SimpleStringProperty(price);

    }

    public void setName(String name) {
        this.name.set(name);
    }

    public void setCategoty(String categoty) {
        this.categoty.set(categoty);
    }

    public void setExp_date(String exp_date) {
        this.exp_date.set(exp_date);
    }

    public void setId(String id) {
        this.id.set(id);
    }

    public void setPrice(String price) {
        this.price.set(price);
    }

    public void setProd_date(String prod_date) {
        this.prod_date.set(prod_date);
    }

    public void setQuantity(String quantity) {
        this.quantity.set(quantity);
    }

    public String getCategoty() {
        return categoty.get();
    }

    public String getExp_date() {
        return exp_date.get();
    }

    public String getId() {
        return id.get();
    }

    public String getName() {
        return name.get();
    }

    public String getPrice() {
        return price.get();
    }

    public String getProd_date() {
        return prod_date.get();
    }

    public String getQuantity() {
        return quantity.get();
    }
}
