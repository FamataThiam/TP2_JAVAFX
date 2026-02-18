package sn.famata.gestion_librerie.Controller;

import javafx.beans.property.SimpleStringProperty;
import javafx.collections.FXCollections;
import javafx.concurrent.Task;
import javafx.fxml.FXML;
import javafx.scene.control.*;
import javafx.scene.control.cell.PropertyValueFactory;
import javafx.util.StringConverter;
import sn.famata.gestion_librerie.Model.Emprunt;
import sn.famata.gestion_librerie.Model.Etudiant;
import sn.famata.gestion_librerie.Model.Livre;
import sn.famata.gestion_librerie.Service.EmpruntService;
import sn.famata.gestion_librerie.Service.EtudiantService;
import sn.famata.gestion_librerie.DAO.EtudiantDAO;
import sn.famata.gestion_librerie.Utils.PdfGenerator;
import sn.famata.gestion_librerie.mail.SendEmail;

public class EmpruntController {

    @FXML private ComboBox<Etudiant> cbEtudiant;
    @FXML private ComboBox<Livre> cbLivre;
    @FXML private DatePicker dpDateEmprunt, dpDateRetour;
    @FXML private TableView<Emprunt> tableEmprunts;

    @FXML private TableColumn<Emprunt, Integer> colId;
    @FXML private TableColumn<Emprunt, String> colEtudiant;
    @FXML private TableColumn<Emprunt, String> colLivre;

    @FXML private TableColumn<Emprunt, java.time.LocalDate> colDateE, colDateR;

    private final EmpruntService service = new EmpruntService();
    private final EtudiantService etudiantService = new EtudiantService(new EtudiantDAO());
    private Emprunt selectedEmprunt;

    @FXML
    public void initialize() {
        setupTable();
        setupConverters();
        refreshComboBoxes();
        refreshTable();
    }


    private void setupConverters() {

        cbEtudiant.setConverter(new StringConverter<Etudiant>() {
            @Override
            public String toString(Etudiant e) {
                return (e == null) ? "" : e.getPrenom() + " " + e.getNom();
            }
            @Override
            public Etudiant fromString(String string) { return null; }
        });

        cbLivre.setConverter(new StringConverter<Livre>() {
            @Override
            public String toString(Livre l) {
                return (l == null) ? "" : l.getTitre();
            }
            @Override
            public Livre fromString(String string) { return null; }
        });
    }



    @FXML
    private void handleSupprimer() {
        selectedEmprunt = tableEmprunts.getSelectionModel().getSelectedItem();
        if (selectedEmprunt != null) {
            service.supprimer(selectedEmprunt.getId());
            refreshTable();
            refreshComboBoxes();
            clearFields();
        } else {
            showAlert("Sélection requise", "Veuillez sélectionner un emprunt.", Alert.AlertType.WARNING);
        }
    }

    @FXML
    private void clearFields() {
        cbEtudiant.setValue(null);
        cbLivre.setValue(null);
        dpDateEmprunt.setValue(null);
        dpDateRetour.setValue(null);
        selectedEmprunt = null;
    }

    @FXML
    private void handleEnregistrer() {
        if (cbEtudiant.getValue() == null || cbLivre.getValue() == null) {
            showAlert("Champs vides", "Veuillez remplir tous les champs.", Alert.AlertType.ERROR);
            return;
        }
        try {
            Emprunt emp = (selectedEmprunt == null) ? new Emprunt() : selectedEmprunt;
            emp.setEtudiant(cbEtudiant.getValue());
            emp.setLivre(cbLivre.getValue());
            emp.setDateEmprunt(dpDateEmprunt.getValue());
            emp.setDateRetour(dpDateRetour.getValue());

            service.enregistrer(emp);
            refreshTable();
            refreshComboBoxes();
            clearFields();
        } catch (Exception e) {
            showAlert("Erreur", e.getMessage(), Alert.AlertType.ERROR);
        }
    }

    @FXML
    private void handleTableClick() {
        selectedEmprunt = tableEmprunts.getSelectionModel().getSelectedItem();
        if (selectedEmprunt != null) {
            cbEtudiant.setValue(selectedEmprunt.getEtudiant());
            cbLivre.setValue(selectedEmprunt.getLivre());
            dpDateEmprunt.setValue(selectedEmprunt.getDateEmprunt());
            dpDateRetour.setValue(selectedEmprunt.getDateRetour());
        }
    }

    private void setupTable() {

        colId.setCellValueFactory(new PropertyValueFactory<>("id"));

        // Matricule étudiant
        colEtudiant.setCellValueFactory(cellData -> {
            if (cellData.getValue().getEtudiant() != null) {
                return new SimpleStringProperty(
                        cellData.getValue().getEtudiant().getMatricule()
                );
            } else {
                return new SimpleStringProperty("");
            }
        });

        // Titre livre
        colLivre.setCellValueFactory(cellData -> {
            if (cellData.getValue().getLivre() != null) {
                return new SimpleStringProperty(
                        cellData.getValue().getLivre().getTitre()
                );
            } else {
                return new SimpleStringProperty("");
            }
        });

        colDateE.setCellValueFactory(new PropertyValueFactory<>("dateEmprunt"));
        colDateR.setCellValueFactory(new PropertyValueFactory<>("dateRetour"));
    }



    private void refreshTable() {
        tableEmprunts.setItems(FXCollections.observableArrayList(service.getAllEmprunts()));
    }

    private void refreshComboBoxes() {
        cbEtudiant.setItems(FXCollections.observableArrayList(etudiantService.getAllEtudiants()));
        cbLivre.setItems(FXCollections.observableArrayList(service.getLivresDisponibles()));
    }

    private void showAlert(String title, String content, Alert.AlertType type) {
        Alert alert = new Alert(type);
        alert.setTitle(title);
        alert.setContentText(content);
        alert.showAndWait();
    }


    private Emprunt getEmpruntCourant() {

        Emprunt emprunt = tableEmprunts.getSelectionModel().getSelectedItem();

        if (emprunt == null) {
            System.out.println("Aucun emprunt sélectionné !");
        }

        return emprunt;
    }

    @FXML
    private void handleGenererPdf() {

        try {

            // Récupérer l'emprunt sélectionné ou courant
            Emprunt emprunt = getEmpruntCourant(); // méthode à adapter selon ton code

            if (emprunt == null) {
                System.out.println("Aucun emprunt sélectionné !");
                return;
            }

            PdfGenerator.genererFicheEmprunt(emprunt);

            System.out.println("PDF généré avec succès !");

        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    @FXML
    private void handleEnvoyerMail() {

        String emailEtudiant = "famatat3@gmail.com";
        String nom = "Famata";
        String titreLivre = "le livre";

        String cheminPdf = "C:\\Users\\HP\\Desktop\\L3GL\\JAVA\\Exercices\\FichePdf\\Fiche_Emprunt_2.pdf";

        Task<Void> task = new Task<>() {
            @Override
            protected Void call() throws Exception {

                SendEmail.envoyerEmailAvecPdf(
                        emailEtudiant,
                        "Fiche d'emprunt - " + titreLivre,
                        "Bonjour " + nom +
                                ",\n\nVotre emprunt pour  '" +
                                titreLivre +
                                "' a été enregistré avec succès." +
                                "\n\nVeuillez trouver le PDF en pièce jointe." +
                                "\n\nCordialement.",
                        cheminPdf
                );

                return null;
            }
        };

        task.setOnSucceeded(e -> {
            Alert alert = new Alert(Alert.AlertType.INFORMATION);
            alert.setTitle("Succès");
            alert.setHeaderText(null);
            alert.setContentText("Email avec PDF envoyé avec succès !");
            alert.showAndWait();
        });

        task.setOnFailed(e -> {
            task.getException().printStackTrace();
            Alert alert = new Alert(Alert.AlertType.ERROR);
            alert.setTitle("Erreur");
            alert.setHeaderText(null);
            alert.setContentText("Erreur lors de l'envoi du mail !");
            alert.showAndWait();
        });

        new Thread(task).start();
    }





}