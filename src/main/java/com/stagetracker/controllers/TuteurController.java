package com.stagetracker.controllers;

import com.stagetracker.entities.Tuteur;
import com.stagetracker.entities.Entreprise;
import com.stagetracker.services.TuteurService;
import com.stagetracker.services.EntrepriseService;
import javafx.fxml.FXML;
import javafx.scene.control.*;
import javafx.scene.control.cell.PropertyValueFactory;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Component;

@Component
@RequiredArgsConstructor
public class TuteurController {

    @FXML private TextField nomField;
    @FXML private TextField emailField;
    @FXML private ComboBox<Entreprise> entrepriseBox;
    @FXML private TableView<Tuteur> tuteurTable;
    @FXML private TableColumn<Tuteur, String> nomColumn;
    @FXML private TableColumn<Tuteur, String> emailColumn;
    @FXML private TableColumn<Tuteur, Entreprise> entrepriseColumn;

    private final TuteurService tuteurService ;
    private final EntrepriseService entrepriseService ;

    @FXML
    public void initialize() {
        nomColumn.setCellValueFactory(new PropertyValueFactory<>("nom"));
        emailColumn.setCellValueFactory(new PropertyValueFactory<>("email"));
        entrepriseColumn.setCellValueFactory(new PropertyValueFactory<>("entreprise"));
        
        // Configure la colonne entreprise pour afficher le nom de l'entreprise
        entrepriseColumn.setCellFactory(col -> new TableCell<Tuteur, Entreprise>() {
            @Override
            protected void updateItem(Entreprise entreprise, boolean empty) {
                super.updateItem(entreprise, empty);
                if (empty || entreprise == null) {
                    setText(null);
                } else {
                    setText(entreprise.getNom());
                }
            }
        });
        
        // Configure la ComboBox pour afficher le nom des entreprises
        entrepriseBox.setConverter(new javafx.util.StringConverter<Entreprise>() {
            @Override
            public String toString(Entreprise entreprise) {
                return entreprise != null ? entreprise.getNom() : "";
            }

            @Override
            public Entreprise fromString(String string) {
                return null; // Pas besoin de conversion depuis le texte
            }
        });
        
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
