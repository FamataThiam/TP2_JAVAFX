module sn.famata.gestion_librerie {
    // Modules JavaFX
    requires javafx.controls;
    requires javafx.fxml;
    requires javafx.web;
    requires javafx.graphics;

    // Bibliothèques tierces (UI et Utilitaires)
    requires org.controlsfx.controls;
    requires com.dlsc.formsfx;
    requires net.synedra.validatorfx;
    requires org.kordamp.ikonli.javafx;
    requires org.kordamp.bootstrapfx.core;
    requires eu.hansolo.tilesfx;
    requires com.almasb.fxgl.all;

    // Persistance et Données
    requires java.persistence;
    requires static lombok;
    requires org.hibernate.orm.core;
    requires java.sql;
    requires kernel;
    requires layout;
    requires jakarta.mail;

    // --- CONFIGURATION DES ACCÈS ---

    // 1. Autorise JavaFX (FXML) à injecter des composants dans vos contrôleurs
    opens sn.famata.gestion_librerie.Controller to javafx.fxml;

    // 2. Autorise JavaFX (Base) à lire vos objets Livre pour la TableView
    // ET autorise Hibernate à accéder à vos entités via la réflexion
    opens sn.famata.gestion_librerie.Model to javafx.base, javafx.fxml, org.hibernate.orm.core;

    // 3. Si vous avez des fichiers FXML à la racine du projet
    opens sn.famata.gestion_librerie to javafx.fxml;

    // Exportation pour permettre l'exécution du Launcher
    exports sn.famata.gestion_librerie;
}