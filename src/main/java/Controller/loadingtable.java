package Controller;

import Model.Product;
import javafx.collections.FXCollections;
import javafx.fxml.Initializable;
import javafx.scene.control.TableColumn;
import javafx.scene.control.TableView;
import javafx.scene.control.cell.PropertyValueFactory;

import java.net.URL;
import java.sql.*;
import java.util.ArrayList;
import java.util.ResourceBundle;

public class loadingtable implements Initializable {
    public TableView tblColletion;
    public TableColumn cal_id;
    public TableColumn cal_name;
    public TableColumn cal_qty;
    public TableColumn cal_shop_name;
    public TableColumn cal_date;

    public void btnLoadData() {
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

            tblColletion.setItems(FXCollections.observableArrayList(productlist));
        } catch (SQLException e) {
            throw new RuntimeException(e);
        }


    }

    @Override
    public void initialize(URL url, ResourceBundle resourceBundle) {
        btnLoadData();
    }
}
