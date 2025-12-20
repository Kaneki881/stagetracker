package com.stagetracker.controllers;

import com.stagetracker.entities.Stagiaire;
import com.stagetracker.services.StagiaireService;
import javafx.fxml.FXML;
import javafx.scene.control.TableView;
import javafx.scene.control.TextField;

public class StagiaireController {

    @FXML private TextField nomField;
    @FXML private TextField emailField;
    @FXML private TableView<Stagiaire> stagiaireTable;

    private StagiaireService service = new StagiaireService();

    @FXML
    public void initialize() {
        // Charger tous les stagiaires au démarrage
        stagiaireTable.getItems().setAll(service.findAll());
    }

    @FXML
    void save() {
        // Créer un nouveau stagiaire
        Stagiaire s = new Stagiaire();
        s.setNom(nomField.getText());
        s.setEmail(emailField.getText());

        // Sauvegarder via le service
        service.save(s);

        // Rafraîchir la table
        stagiaireTable.getItems().setAll(service.findAll());

        // Optionnel : vider les champs après sauvegarde
        nomField.clear();
        emailField.clear();
    }
}
