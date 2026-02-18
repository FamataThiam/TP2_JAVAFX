package sn.famata.gestion_librerie.Utilitaitre;

import javafx.fxml.FXMLLoader;
import javafx.scene.Parent;
import javafx.scene.layout.StackPane;

import java.io.IOException;

public class Navigation {

    public static void loadView(String fxml, StackPane stackPane) {
        try {
            Parent view = FXMLLoader.load( Navigation.class.getResource("/sn/famata/gestion_librerie/views/" + fxml) );
            stackPane.getChildren().setAll(view);
        } catch (IOException e) {
            throw new RuntimeException(e);
        }
    }
}
