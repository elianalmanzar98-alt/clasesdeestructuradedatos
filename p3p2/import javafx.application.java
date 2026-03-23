import javafx.application.Application;
import javafx.fxml.FXMLLoader;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.scene.control.Alert;
import javafx.scene.control.ButtonType;
import javafx.stage.Stage;

public class App extends Application {
    @Override
    public void start(Stage stage) throws Exception {
        FXMLLoader loader = new FXMLLoader(getClass().getResource("/MainController.fxml"));
        Parent root = loader.load();
        stage.setScene(new Scene(root));
        stage.setTitle("");

        // Lógica de confirmación al salir
        stage.setOnCloseRequest(event -> {
            Alert alerta = new Alert(Alert.AlertType.CONFIRMATION, "¿Cerrar aplicación?", ButtonType.YES, ButtonType.NO);
            if (alerta.showAndWait().get() == ButtonType.NO) {
                event.consume();
            }
        });

        stage.show();
    }

    public static void main(String[] args) {
        launch(args);
    }
}