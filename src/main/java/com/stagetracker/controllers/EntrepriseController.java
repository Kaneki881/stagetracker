package com.stagetracker.controllers;

import com.stagetracker.entities.Entreprise;
import com.stagetracker.services.EntrepriseService;
import javafx.fxml.FXML;
import javafx.scene.control.*;
import javafx.scene.control.cell.PropertyValueFactory;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Component;

import java.util.List;

@Component
@RequiredArgsConstructor
public class EntrepriseController {
    private final EntrepriseService service;
    @FXML private TextField nomField;
    @FXML private TextField villeField;
    @FXML private TableView<Entreprise> entrepriseTable;
    @FXML private TableColumn<Entreprise, String> nomColumn;
    @FXML private TableColumn<Entreprise, String> villeColumn;

    @FXML
    public void initialize() {
        // Configuration des colonnes
        nomColumn.setCellValueFactory(new PropertyValueFactory<>("nom"));
        villeColumn.setCellValueFactory(new PropertyValueFactory<>("ville"));
        
        // Charger les données
        List<Entreprise> entreprises = service.findAll();
        System.out.println("Nombre d'entreprises trouvées: " + entreprises.size());
        
        // Vider et recharger le tableau
        entrepriseTable.getItems().clear();
        entrepriseTable.getItems().addAll(entreprises);
        
        // Forcer le rafraîchissement du tableau
        entrepriseTable.refresh();
    }

    @FXML
    void save() {
        Entreprise e = new Entreprise();
        e.setNom(nomField.getText());
        e.setVille(villeField.getText());
        service.save(e);
        
        // Recharger les données de la même manière que dans initialize()
        List<Entreprise> entreprises = service.findAll();
        entrepriseTable.getItems().clear();
        entrepriseTable.getItems().addAll(entreprises);
        entrepriseTable.refresh();
        
        clear();
    }

    @FXML
    void delete() {
        Entreprise selected = entrepriseTable.getSelectionModel().getSelectedItem();
        if (selected != null) {
            service.delete(selected);
            
            // Recharger les données de la même manière que dans initialize()
            List<Entreprise> entreprises = service.findAll();
            entrepriseTable.getItems().clear();
            entrepriseTable.getItems().addAll(entreprises);
            entrepriseTable.refresh();
        }
    }

    private void clear() {
        nomField.clear();
        villeField.clear();
    }
}
