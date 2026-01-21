package Controller;

import Model.Product;
import com.jfoenix.controls.JFXTextField;
import javafx.collections.FXCollections;
import javafx.fxml.Initializable;
import javafx.scene.control.Alert;
import javafx.scene.control.TableColumn;
import javafx.scene.control.TableView;
import javafx.scene.control.cell.PropertyValueFactory;

import java.net.URL;
import java.sql.*;
import java.util.ArrayList;
import java.util.ResourceBundle;

public class DeleteProduct implements Initializable {
    public TableView btnCollection;
    public JFXTextField txt_id;
    public TableColumn cal_id;
    public TableColumn cal_name;
    public TableColumn cal_qty;
    public TableColumn cal_shopname;
    public TableColumn cal_date;

    public void btndelete() {

        try {
            Connection connection  = DriverManager.getConnection("jdbc:mysql://localhost:3306/natureproduct", "root", "1234");
            PreparedStatement preparedStatement = connection.prepareStatement("DELETE FROM product WHERE id = ? ");
            preparedStatement.setInt(1,Integer.parseInt(txt_id.getText()));

            if (preparedStatement.executeUpdate()>0){
                new Alert(Alert.AlertType.INFORMATION,"Delete Sicessfully....").show();
            }else{
                new Alert(Alert.AlertType.ERROR,"System Error Please Try Again...").show();
            }

        } catch (SQLException e) {
            throw new RuntimeException(e);
        }


    }

    public void datalad(){
        cal_id.setCellValueFactory(new PropertyValueFactory<>("id"));
        cal_name.setCellValueFactory(new PropertyValueFactory<>("name"));
        cal_qty.setCellValueFactory(new PropertyValueFactory<>("qty"));
        cal_shopname.setCellValueFactory(new PropertyValueFactory<>("Shopname"));
        cal_date.setCellValueFactory(new PropertyValueFactory<>("date"));

        try {
            Connection connection = DriverManager.getConnection("jdbc:mysql://localhost:3306/natureproduct", "root", "1234");
            Statement statement = connection.createStatement();
            ResultSet resultSet = statement.executeQuery("SELECT * FROM product");

            ArrayList<Product> ProductList = new ArrayList<>();
            while (resultSet.next()){
                ProductList.add(
                        new Product(
                                resultSet.getInt(1),
                                resultSet.getString(2),
                                resultSet.getInt(3),
                                resultSet.getString(4),
                                resultSet.getString(5)
                        )
                );
            }

            btnCollection.setItems(FXCollections.observableArrayList(ProductList));


        } catch (SQLException e) {
            throw new RuntimeException(e);
        }

    }

    @Override
    public void initialize(URL url, ResourceBundle resourceBundle) {
        datalad();
    }
}

