package Controller;

import javafx.event.ActionEvent;
import javafx.fxml.FXMLLoader;

import javafx.fxml.Initializable;
import javafx.scene.Parent;
import javafx.scene.layout.AnchorPane;

import java.io.IOException;
import java.net.URL;
import java.util.ResourceBundle;


public class dashboardcontroller implements Initializable {
    public AnchorPane ancher_Box;

    public void btnAddProduct(ActionEvent actionEvent)  {
        try {

            URL resource = getClass().getResource("/Dashboard/addproduct.fxml");
            assert resource !=null;
            Parent load = FXMLLoader.load(resource);
            ancher_Box.getChildren().clear();
            ancher_Box.getChildren().add(load);
        } catch (IOException e) {
            throw new RuntimeException(e);
        }

    }

    public void btnDeleteProduct(ActionEvent actionEvent) {

        try {
            URL resource = getClass().getResource("/Dashboard/DeleteProduct.fxml");
            assert resource !=null;
            Parent load = FXMLLoader.load(resource);

            ancher_Box.getChildren().clear();
            ancher_Box.getChildren().add(load);
        } catch (IOException e) {
            throw new RuntimeException(e);
        }
    }

    public void btnSearchongProduct(ActionEvent actionEvent) {
        try {
            URL resource = getClass().getResource("/Dashboard/searchproduct.fxml");
            assert  resource !=null;
            Parent load = FXMLLoader.load(resource);
            ancher_Box.getChildren().clear();
            ancher_Box.getChildren().add(load);
        } catch (IOException e) {
            throw new RuntimeException(e);
        }
    }

    public void btnloadibgproduct(ActionEvent actionEvent) {
        try {
            URL resource = getClass().getResource("/Dashboard/LoadingPage.fxml");
            assert resource !=null;
            Parent load = FXMLLoader.load(resource);
            ancher_Box.getChildren().clear();
            ancher_Box.getChildren().add(load);
        } catch (IOException e) {
            throw new RuntimeException(e);
        }
    }
    public void welcome(){
        try {
            URL resource = getClass().getResource("/Dashboard/welcomePage.fxml");
            assert resource !=null;
            Parent load = FXMLLoader.load(resource);
            ancher_Box.getChildren().clear();
            ancher_Box.getChildren().add(load);
        } catch (IOException e) {
            throw new RuntimeException(e);
        }
    }


    @Override
    public void initialize(URL url, ResourceBundle resourceBundle) {
        welcome();
    }
}
