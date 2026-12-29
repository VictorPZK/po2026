package codegui;

import javafx.application.Application;
import javafx.fxml.FXMLLoader;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.stage.Stage;

import java.io.IOException;
import java.net.URL;

public class DicePopupTestApp extends Application {

    @Override
    public void start(Stage stage) throws IOException {
        // Zmień ścieżkę, jeśli zmieniłeś nazwę pliku FXML
        URL fxmlUrl = getClass().getResource("/fxml/dice-roller-view.fxml");
        if (fxmlUrl == null) {
            throw new IllegalStateException("Nie znaleziono pliku FXML! Sprawdź ścieżkę w resources/fxml/.");
        }

        Parent root = FXMLLoader.load(fxmlUrl);
        stage.setTitle("TEST - Popup Rzutów Kośćmi");
        stage.setScene(new Scene(root));
        stage.show();
    }

    public static void main(String[] args) {
        launch(args);
    }
}