package sn.famata.gestion_librerie.Controller;

import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import javafx.collections.transformation.FilteredList;
import javafx.fxml.FXML;
import javafx.fxml.Initializable;
import javafx.scene.control.*;
import javafx.scene.control.cell.PropertyValueFactory;
import sn.famata.gestion_librerie.DAO.LivreDAO;
import sn.famata.gestion_librerie.Model.Livre;
import sn.famata.gestion_librerie.Service.LivreService;

import java.net.URL;
import java.util.List;
import java.util.ResourceBundle;

public class LivreListController implements Initializable {

    @FXML private ComboBox<String> comboDisponibilite;
    @FXML private TableView<Livre> tableLivre;
    @FXML private TableColumn<Livre, Integer> colID;
    @FXML private TableColumn<Livre, String> colISBN;
    @FXML private TableColumn<Livre, String> colTitre;
    @FXML private TableColumn<Livre, String> colAuteur;
    @FXML private TableColumn<Livre, Boolean> colDisponibilite;

    private final LivreService livreService = new LivreService(new LivreDAO());
    private final ObservableList<Livre> masterData = FXCollections.observableArrayList();
    private FilteredList<Livre> filteredData;

    @Override
    public void initialize(URL location, ResourceBundle resources) {
        // 1. Configurer les colonnes (Attention au "idLivre" avec L majuscule)
        colID.setCellValueFactory(new PropertyValueFactory<>("idLivre"));
        colISBN.setCellValueFactory(new PropertyValueFactory<>("isbn"));
        colTitre.setCellValueFactory(new PropertyValueFactory<>("titre"));
        colAuteur.setCellValueFactory(new PropertyValueFactory<>("auteur"));
        colDisponibilite.setCellValueFactory(new PropertyValueFactory<>("disponibilite"));

        // 2. Customiser l'affichage de la colonne Disponibilité
        colDisponibilite.setCellFactory(column -> new TableCell<>() {
            @Override
            protected void updateItem(Boolean item, boolean empty) {
                super.updateItem(item, empty);
                if (empty || item == null) {
                    setText(null);
                    setStyle("");
                } else {
                    setText(item ? "Disponible" : "Indisponible");
                    setStyle(item ? "-fx-text-fill: #27ae60; -fx-font-weight: bold;" : "-fx-text-fill: #e74c3c;");
                }
            }
        });

        // 3. Charger les données depuis la base
        loadData();

        // 4. Initialiser la liste filtrable
        filteredData = new FilteredList<>(masterData, p -> true);
        tableLivre.setItems(filteredData);

        // 5. Configurer la ComboBox
        comboDisponibilite.getItems().addAll("Tous", "Disponible", "Indisponible");
        comboDisponibilite.setValue("Tous");
    }

    private void loadData() {
        List<Livre> livres = livreService.getAllLivres();
        masterData.setAll(livres);
    }

    @FXML
    protected void filtrerParDisponibilite() {
        String filter = comboDisponibilite.getValue();

        filteredData.setPredicate(livre -> {
            if (filter == null || filter.equals("Tous")) {
                return true;
            }
            if (filter.equals("Disponible")) {
                return livre.isDisponibilite(); // Retourne true si dispo
            }
            if (filter.equals("Indisponible")) {
                return !livre.isDisponibilite(); // Retourne true si pas dispo
            }
            return true;
        });
    }
}