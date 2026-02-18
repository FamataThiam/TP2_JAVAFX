package sn.famata.gestion_librerie;

import javafx.fxml.FXML;
import javafx.fxml.Initializable;
import javafx.scene.control.ComboBox;
import javafx.scene.control.Label;
import javafx.scene.layout.StackPane;
import sn.famata.gestion_librerie.Utilitaitre.Navigation;

import java.net.URL;
import java.util.ResourceBundle;

public class HelloController  {
    @FXML
    private Label welcomeText;

    @FXML
    private StackPane stackPane;
    @FXML
    protected void onHelloButtonClick() {
        welcomeText.setText("Welcome to JavaFX Application!");
    }

   /// LIVRE
    @FXML
    protected  void afficheAjoutLivre(){
        Navigation.loadView("ajoutLivre.fxml",stackPane);
    }

    @FXML
    protected  void afficheListeLivre(){
        Navigation.loadView("listeLivre.fxml",stackPane);
    }

    /// ETUDIANTS
    @FXML
    protected  void afficheGestionEtudiant(){
        Navigation.loadView("Etudiant.fxml",stackPane);
    }

//    @FXML
//    protected  void afficheListeEtudiant(){
//        Navigation.loadView("listCat.fxml",stackPane);
//    }
    /// Emprunt

    @FXML
    protected  void afficheAjoutEmprunt(){
        Navigation.loadView("Emprunt.fxml",stackPane);
    }





}