import javafx.application.Application;
import javafx.fxml.FXMLLoader;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.stage.Stage;

public class Main extends Application {

    @Override
    public void start(Stage stage) throws Exception {

        FXMLLoader loader = new FXMLLoader(getClass().getResource("/main.fxml"));
        Parent root = loader.load();

        Scene scene = new Scene(root, 600, 400, true); // 3D enabled
        stage.setScene(scene);

        stage.setTitle("CSC311_GUI_Basics");
        stage.show();
    }

    public static void main(String[] args){
        launch();
    }
}
