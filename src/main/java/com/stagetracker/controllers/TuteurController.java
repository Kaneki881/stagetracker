package com.stagetracker.controllers;

import com.stagetracker.entities.Tuteur;
import com.stagetracker.entities.Entreprise;
import com.stagetracker.services.TuteurService;
import com.stagetracker.services.EntrepriseService;
import javafx.fxml.FXML;
import javafx.scene.control.*;

public class TuteurController {

    @FXML private TextField nomField;
    @FXML private TextField emailField;
    @FXML private ComboBox<Entreprise> entrepriseBox;
    @FXML private TableView<Tuteur> tuteurTable;

    private TuteurService tuteurService = new TuteurService();
    private EntrepriseService entrepriseService = new EntrepriseService();

    @FXML
    public void initialize() {
        entrepriseBox.getItems().setAll(entrepriseService.findAll());
        tuteurTable.getItems().setAll(tuteurService.findAll());
    }

    @FXML
    void save() {
        Tuteur t = new Tuteur();
        t.setNom(nomField.getText());
        t.setEmail(emailField.getText());
        t.setEntreprise(entrepriseBox.getValue());

        tuteurService.save(t);
        tuteurTable.getItems().setAll(tuteurService.findAll());
        clear();
    }

    @FXML
    void delete() {
        Tuteur selected = tuteurTable.getSelectionModel().getSelectedItem();
        if (selected != null) {
            tuteurService.delete(selected);
            tuteurTable.getItems().setAll(tuteurService.findAll());
        }
    }

    private void clear() {
        nomField.clear();
        emailField.clear();
        entrepriseBox.getSelectionModel().clearSelection();
    }
}
