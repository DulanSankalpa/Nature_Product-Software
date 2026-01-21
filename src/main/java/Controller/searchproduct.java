package Controller;

import Model.Product;
import com.jfoenix.controls.JFXTextField;
import javafx.collections.FXCollections;
import javafx.fxml.Initializable;
import javafx.scene.control.TableColumn;
import javafx.scene.control.TableView;
import javafx.scene.control.cell.PropertyValueFactory;

import java.net.URL;
import java.sql.*;
import java.util.ArrayList;
import java.util.ResourceBundle;

public class searchproduct implements Initializable {

    public JFXTextField txt_id;
    public JFXTextField txt_name;
    public JFXTextField txt_qty;
    public JFXTextField txt_shopname;
    public JFXTextField txt_date;
    public TableView tblCollection;
    public TableColumn cal_id;
    public TableColumn cal_name;
    public TableColumn cal_qty;
    public TableColumn cal_date;
    public TableColumn cal_shop_name;


    public void btnloaddata() {
        cal_id.setCellValueFactory(new PropertyValueFactory<>("id"));
        cal_name.setCellValueFactory(new PropertyValueFactory<>("name"));
        cal_qty.setCellValueFactory(new PropertyValueFactory<>("qty"));
        cal_shop_name.setCellValueFactory(new PropertyValueFactory<>("Shopname"));
        cal_date.setCellValueFactory(new PropertyValueFactory<>("date"));
        try {
            Connection connection = DriverManager.getConnection("jdbc:mysql://localhost:3306/natureproduct", "root", "1234");
            Statement statement = connection.createStatement();
            ResultSet resultSet = statement.executeQuery("SELECT * FROM product");

            ArrayList<Product> productlist = new ArrayList<>();
            while (resultSet.next()){
                productlist.add(
                        new Product(
                                resultSet.getInt(1),
                                resultSet.getString(2),
                                resultSet.getInt(3),
                                resultSet.getString(4),
                                resultSet.getString(5)
                        )
                );
            }

            tblCollection.setItems(FXCollections.observableArrayList(productlist));
        } catch (SQLException e) {
            throw new RuntimeException(e);
        }
    }

    @Override
    public void initialize(URL url, ResourceBundle resourceBundle) {
        btnloaddata();
        tblCollection.getSelectionModel().selectedItemProperty().addListener((observableValue, o, t1) ->{
            assert t1 !=null;
            setValue((Product) t1);
        } );
    }

    private void setValue(Product T1){
        txt_id.setText(String.valueOf(T1.getId()));
        txt_name.setText(T1.getName());
        txt_qty.setText(String.valueOf(T1.getQty()));
        txt_shopname.setText(T1.getShopname());
        txt_date.setText(T1.getDate());
    }
}
