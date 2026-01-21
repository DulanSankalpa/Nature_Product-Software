import javafx.application.Application;
import javafx.fxml.FXMLLoader;
import javafx.scene.Scene;
import javafx.scene.image.Image;
import javafx.stage.Stage;

public class Starter extends Application {
    public static void main(String[] args) {
        launch();
    }
    @Override
    public void start(Stage stage) throws Exception {
        stage.setScene(new Scene(FXMLLoader.load(getClass().getResource("Dashboard/dashboard.fxml"))));
        stage.show();
        stage.setTitle("Nature Product");
        stage.getIcons().add(
                new Image(getClass().getResourceAsStream("img/WhatsApp_Image_2025-06-14_at_22.56.38_28fdecf6-removebg-preview.png"))
        );
    }
}
