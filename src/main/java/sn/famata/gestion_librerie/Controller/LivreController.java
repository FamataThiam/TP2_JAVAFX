package sn.famata.gestion_librerie.Controller;

import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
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

public class LivreController implements Initializable {

    @FXML private TextField txtAuteur;
    @FXML private TextField txtTitre;
    @FXML private TextField txtISBN;

    @FXML private TableView<Livre> tableLivre;
    @FXML private TableColumn<Livre, Integer> colID;
    @FXML private TableColumn<Livre, String> colISBN;
    @FXML private TableColumn<Livre, String> colTitre;
    @FXML private TableColumn<Livre, String> colAuteur;
    // Changement du type ici pour correspondre au boolean
    @FXML private TableColumn<Livre, Boolean> colDisponibilite;

    private final LivreService livreService = new LivreService(new LivreDAO());
    private final ObservableList<Livre> livresList = FXCollections.observableArrayList();

    @Override
    public void initialize(URL location, ResourceBundle resources) {
        colID.setCellValueFactory(new PropertyValueFactory<>("idLivre"));
        colISBN.setCellValueFactory(new PropertyValueFactory<>("isbn"));
        colTitre.setCellValueFactory(new PropertyValueFactory<>("titre"));
        colAuteur.setCellValueFactory(new PropertyValueFactory<>("auteur"));
        colDisponibilite.setCellValueFactory(new PropertyValueFactory<>("disponibilite"));

        // Rendre l'affichage de la disponibilité plus élégant
        colDisponibilite.setCellFactory(column -> new TableCell<>() {
            @Override
            protected void updateItem(Boolean item, boolean empty) {
                super.updateItem(item, empty);
                if (empty || item == null) {
                    setText(null);
                    setStyle("");
                } else {
                    setText(item ? "Disponible" : "Prêté");
                    setStyle(item ? "-fx-text-fill: green; -fx-font-weight: bold;" : "-fx-text-fill: red;");
                }
            }
        });

        tableLivre.setItems(livresList);
        loadLivres();
    }

    private void loadLivres() {
        try {
            List<Livre> livres = livreService.getAllLivres();
            if (livres != null) {
                livresList.setAll(livres);
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    @FXML
    protected void ajouterLivre() {
        if (txtTitre.getText().trim().isEmpty() || txtAuteur.getText().trim().isEmpty() || txtISBN.getText().trim().isEmpty()) {
            System.out.println("Veuillez remplir tous les champs !");
            return;
        }

        Livre l = new Livre();
        l.setTitre(txtTitre.getText());
        l.setAuteur(txtAuteur.getText());
        l.setIsbn(txtISBN.getText());
        l.setDisponibilite(true); // Par défaut disponible à l'achat/ajout

        livreService.ajout(l);
        loadLivres();

        txtTitre.clear();
        txtAuteur.clear();
        txtISBN.clear();
    }
}