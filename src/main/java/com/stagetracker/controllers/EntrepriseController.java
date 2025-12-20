package com.stagetracker.controllers;

import com.stagetracker.entities.Entreprise;
import com.stagetracker.services.EntrepriseService;
import javafx.fxml.FXML;
import javafx.scene.control.*;

public class EntrepriseController {

    @FXML private TextField nomField;
    @FXML private TextField villeField;
    @FXML private TableView<Entreprise> entrepriseTable;

    private EntrepriseService service = new EntrepriseService();

    @FXML
    public void initialize() {
        entrepriseTable.getItems().setAll(service.findAll());
    }

    @FXML
    void save() {
        Entreprise e = new Entreprise();
        e.setNom(nomField.getText());
        e.setVille(villeField.getText());
        service.save(e);
        entrepriseTable.getItems().setAll(service.findAll());
        clear();
    }

    @FXML
    void delete() {
        Entreprise selected = entrepriseTable.getSelectionModel().getSelectedItem();
        if (selected != null) {
            service.delete(selected);
            entrepriseTable.getItems().setAll(service.findAll());
        }
    }

    private void clear() {
        nomField.clear();
        villeField.clear();
    }
}
