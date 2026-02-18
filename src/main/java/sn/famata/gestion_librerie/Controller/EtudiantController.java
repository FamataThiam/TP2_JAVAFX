package sn.famata.gestion_librerie.Controller;

import javafx.collections.FXCollections;
import javafx.fxml.FXML;
import javafx.scene.control.*;
import javafx.scene.control.cell.PropertyValueFactory;
import sn.famata.gestion_librerie.DAO.EtudiantDAO;
import sn.famata.gestion_librerie.Model.Etudiant;
import sn.famata.gestion_librerie.Service.EtudiantService;

public class EtudiantController {

    @FXML private TextField txtNom, txtPrenom, txtEmail, txtMatricule;
    @FXML private TableView<Etudiant> tableEtudiants;
    @FXML private TableColumn<Etudiant, Integer> colId;
    @FXML private TableColumn<Etudiant, String> colNom, colPrenom, colEmail, colMatricule;

    private final EtudiantService service = new EtudiantService(new EtudiantDAO());
    private Etudiant selectedEtudiant;

    @FXML
    public void initialize() {
        // Configuration des colonnes (doit correspondre aux noms des attributs du Model)
        colId.setCellValueFactory(new PropertyValueFactory<>("idEtudiant"));
        colNom.setCellValueFactory(new PropertyValueFactory<>("nom"));
        colPrenom.setCellValueFactory(new PropertyValueFactory<>("prenom"));
        colEmail.setCellValueFactory(new PropertyValueFactory<>("email"));
        colMatricule.setCellValueFactory(new PropertyValueFactory<>("matricule"));

        refreshTable();
    }

    @FXML
    private void handleEnregistrer() {
        if (txtNom.getText().isEmpty() || txtPrenom.getText().isEmpty()) {
            showAlert("Champs vides", "Veuillez remplir au moins le nom et le prénom.");
            return;
        }

        Etudiant e = new Etudiant();
        e.setNom(txtNom.getText());
        e.setPrenom(txtPrenom.getText());
        e.setEmail(txtEmail.getText());

        service.ajout(e);
        refreshTable();
        clearFields();
    }

    @FXML
    private void handleModifier() {
        if (selectedEtudiant != null) {
            selectedEtudiant.setNom(txtNom.getText());
            selectedEtudiant.setPrenom(txtPrenom.getText());
            selectedEtudiant.setEmail(txtEmail.getText());

            service.modifier(selectedEtudiant);
            refreshTable();
            clearFields();
        } else {
            showAlert("Sélection requise", "Sélectionnez un étudiant dans le tableau pour modifier.");
        }
    }

    @FXML
    private void handleSupprimer() {
        if (selectedEtudiant != null) {
            Alert confirm = new Alert(Alert.AlertType.CONFIRMATION, "Supprimer cet étudiant ?", ButtonType.YES, ButtonType.NO);
            confirm.showAndWait().ifPresent(response -> {
                if (response == ButtonType.YES) {
                    service.supprimer(selectedEtudiant.getIdEtudiant());
                    refreshTable();
                    clearFields();
                }
            });
        }
    }

    @FXML
    private void handleTableClick() {
        selectedEtudiant = tableEtudiants.getSelectionModel().getSelectedItem();
        if (selectedEtudiant != null) {
            txtNom.setText(selectedEtudiant.getNom());
            txtPrenom.setText(selectedEtudiant.getPrenom());
            txtEmail.setText(selectedEtudiant.getEmail());
            txtMatricule.setText(selectedEtudiant.getMatricule());
        }
    }

    private void refreshTable() {
        tableEtudiants.setItems(FXCollections.observableArrayList(service.getAllEtudiants()));
    }

    @FXML
    private void clearFields() {
        txtNom.clear();
        txtPrenom.clear();
        txtEmail.clear();
        txtMatricule.clear();
        selectedEtudiant = null;
        tableEtudiants.getSelectionModel().clearSelection();
    }

    private void showAlert(String title, String content) {
        Alert alert = new Alert(Alert.AlertType.WARNING);
        alert.setTitle(title);
        alert.setHeaderText(null);
        alert.setContentText(content);
        alert.showAndWait();
    }
}