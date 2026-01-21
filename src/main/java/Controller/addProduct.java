package Controller;

import Model.Product;
import com.jfoenix.controls.JFXTextField;
import javafx.event.ActionEvent;
import javafx.scene.control.Alert;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.SQLException;


public class addProduct {
    public JFXTextField txt_name;
    public JFXTextField txt_qty;
    public JFXTextField txt_shop_name;
    public JFXTextField txt_restock;

    public void btnAddProduct(ActionEvent actionEvent) {

        String PRODUCT_NAME = txt_name.getText();
        int PRODUCT_QTY = Integer.parseInt(txt_qty.getText());
        String Shop_name = txt_shop_name.getText();
        String ReStockDate = txt_restock.getText();

        Product product = new Product(PRODUCT_NAME,PRODUCT_QTY,Shop_name,ReStockDate);

        try {
            Connection connection = DriverManager.getConnection("jdbc:mysql://localhost:3306/natureproduct", "root", "1234");
            PreparedStatement preparedStatement = connection.prepareStatement("INSERT INTO product (name, qty, shopname, enterdate) VALUES (?,?,?,?)");
            preparedStatement.setString(1,product.getName());
            preparedStatement.setInt(2,product.getQty());
            preparedStatement.setString(3,product.getShopname());
            preparedStatement.setString(4,product.getDate());

            if(preparedStatement.executeUpdate()>0){
                new Alert(Alert.AlertType.INFORMATION,"Added Successfull...").show();
                clear();
            }else{
                new Alert(Alert.AlertType.ERROR,"Fail Added Please Try Againg..").show();
            }
        } catch (SQLException e) {
            throw new RuntimeException(e);
        }

    }

    private void clear(){
        txt_name.setText("");
        txt_qty.setText("");
        txt_shop_name.setText("");
        txt_restock.setText("");
    }
}
