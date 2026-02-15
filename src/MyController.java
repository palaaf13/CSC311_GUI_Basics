import javafx.fxml.FXML;
import javafx.scene.shape.Sphere;

public class MyController {

    @FXML
    private Sphere sphereId;

    @FXML
    private void handleButtonClicked() {
        sphereId.setVisible(true);
    }
}
