package com.stagetracker.controllers;

import com.stagetracker.entities.Stagiaire;
import com.stagetracker.entities.Entreprise;
import com.stagetracker.entities.Stage;
import com.stagetracker.services.StagiaireService;
import com.stagetracker.services.EntrepriseService;
import com.stagetracker.services.StageService;
import javafx.fxml.FXML;
import javafx.scene.control.*;
import javafx.scene.layout.HBox;
import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import javafx.collections.transformation.FilteredList;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Component;

import java.util.List;

@Component
@RequiredArgsConstructor
public class StagiaireController {

    private final StagiaireService stagiaireService;
    private final EntrepriseService entrepriseService;
    private final StageService stageService;

    // Form fields
    @FXML private TextField nomField;
    @FXML private TextField emailField;
    @FXML private TextField telephoneField;
    @FXML private ComboBox<Entreprise> entrepriseComboBox;

    // Search and filter
    @FXML private TextField searchField;
    @FXML private ComboBox<Entreprise> filterEntrepriseComboBox;

    // Table
    @FXML private TableView<Stagiaire> stagiaireTable;
    @FXML private TableColumn<Stagiaire, String> nomColumn;
    @FXML private TableColumn<Stagiaire, String> emailColumn;
    @FXML private TableColumn<Stagiaire, String> telephoneColumn;
    @FXML private TableColumn<Stagiaire, String> entrepriseColumn;
    @FXML private TableColumn<Stagiaire, String> stageActuelColumn;
    @FXML private TableColumn<Stagiaire, String> actionsColumn;

    // Labels
    @FXML private Label totalCountLabel;

    private ObservableList<Stagiaire> stagiairesList = FXCollections.observableArrayList();
    private FilteredList<Stagiaire> filteredList;
    private Stagiaire currentEditingStagiaire = null;

    @FXML
    public void initialize() {
        // Load entreprises
        loadEntreprises();
        
        // Initialize table
        setupTable();
        
        // Load stagiaires
        loadStagiaires();
        
        // Setup search
        setupSearch();
    }

    private void loadEntreprises() {
        try {
            entrepriseComboBox.getItems().setAll(entrepriseService.findAll());
            filterEntrepriseComboBox.getItems().setAll(entrepriseService.findAll());
            filterEntrepriseComboBox.getItems().add(null); // For "All" option
            filterEntrepriseComboBox.getSelectionModel().select(null);
            
            // Configure entrepriseComboBox to display company names
            entrepriseComboBox.setCellFactory(lv -> new ListCell<Entreprise>() {
                @Override
                protected void updateItem(Entreprise item, boolean empty) {
                    super.updateItem(item, empty);
                    setText(empty ? "" : (item != null ? item.getNom() : ""));
                }
            });
            entrepriseComboBox.setButtonCell(new ListCell<Entreprise>() {
                @Override
                protected void updateItem(Entreprise item, boolean empty) {
                    super.updateItem(item, empty);
                    setText(empty ? "" : (item != null ? item.getNom() : ""));
                }
            });
            
            // Configure filterEntrepriseComboBox to display company names
            filterEntrepriseComboBox.setCellFactory(lv -> new ListCell<Entreprise>() {
                @Override
                protected void updateItem(Entreprise item, boolean empty) {
                    super.updateItem(item, empty);
                    setText(empty || item == null ? "Toutes" : item.getNom());
                }
            });
            filterEntrepriseComboBox.setButtonCell(new ListCell<Entreprise>() {
                @Override
                protected void updateItem(Entreprise item, boolean empty) {
                    super.updateItem(item, empty);
                    setText(empty || item == null ? "Toutes" : item.getNom());
                }
            });
            
        } catch (Exception e) {
            System.err.println("Error loading entreprises: " + e.getMessage());
        }
    }

    private void setupTable() {
        filteredList = new FilteredList<>(stagiairesList, p -> true);
        stagiaireTable.setItems(filteredList);
        
        // Setup columns
        nomColumn.setCellValueFactory(cellData -> 
            new javafx.beans.property.SimpleStringProperty(cellData.getValue().getNom()));
        emailColumn.setCellValueFactory(cellData -> 
            new javafx.beans.property.SimpleStringProperty(cellData.getValue().getEmail()));
        telephoneColumn.setCellValueFactory(cellData -> 
            new javafx.beans.property.SimpleStringProperty(
                cellData.getValue().getTelephone() != null ? cellData.getValue().getTelephone() : ""));
        entrepriseColumn.setCellValueFactory(cellData -> 
            new javafx.beans.property.SimpleStringProperty(
                cellData.getValue().getEntreprise() != null ? cellData.getValue().getEntreprise().getNom() : ""));
        stageActuelColumn.setCellValueFactory(cellData -> 
            new javafx.beans.property.SimpleStringProperty(""));
        
        // Add action buttons
        actionsColumn.setCellFactory(param -> new javafx.scene.control.TableCell<Stagiaire, String>() {
            private final Button editButton = new Button("Modifier");
            private final Button deleteButton = new Button("Supprimer");
            private final HBox buttonsBox = new HBox(5, editButton, deleteButton);

            {
                editButton.setStyle("-fx-background-color: #4CAF50; -fx-text-fill: white; -fx-font-size: 11px;");
                deleteButton.setStyle("-fx-background-color: #f44336; -fx-text-fill: white; -fx-font-size: 11px;");
            }

            @Override
            protected void updateItem(String item, boolean empty) {
                super.updateItem(item, empty);
                if (empty) {
                    setGraphic(null);
                } else {
                    Stagiaire stagiaire = getTableView().getItems().get(getIndex());
                    editButton.setOnAction(event -> editStagiaire(stagiaire));
                    deleteButton.setOnAction(event -> deleteStagiaire(stagiaire));
                    setGraphic(buttonsBox);
                }
            }
        });
    }

    private void loadStagiaires() {
        try {
            stagiairesList.setAll(stagiaireService.findAll());
            updateCount();
        } catch (Exception e) {
            System.err.println("Error loading stagiaires: " + e.getMessage());
        }
    }

    private void setupSearch() {
        searchField.textProperty().addListener((observable, oldValue, newValue) -> applyFilters());
        filterEntrepriseComboBox.getSelectionModel().selectedItemProperty().addListener((observable, oldValue, newValue) -> applyFilters());
    }

    @FXML
    void nouveauStagiaire() {
        clearForm();
        // Focus on the first field for better UX
        nomField.requestFocus();
        // Ensure we're in create mode, not edit mode
        currentEditingStagiaire = null;
    }

    @FXML
    void save() {
        if (validateInput()) {
            try {
                if (currentEditingStagiaire != null) {
                    // Update existing stagiaire
                    currentEditingStagiaire.setNom(nomField.getText());
                    currentEditingStagiaire.setEmail(emailField.getText());
                    currentEditingStagiaire.setTelephone(telephoneField.getText());
                    currentEditingStagiaire.setEntreprise(entrepriseComboBox.getValue());
                    
                    stagiaireService.save(currentEditingStagiaire);
                    showInfo("Stagiaire modifié avec succès!");
                } else {
                    // Create new stagiaire
                    Stagiaire stagiaire = new Stagiaire();
                    stagiaire.setNom(nomField.getText());
                    stagiaire.setEmail(emailField.getText());
                    stagiaire.setTelephone(telephoneField.getText());
                    stagiaire.setEntreprise(entrepriseComboBox.getValue());
                    
                    stagiaireService.save(stagiaire);
                    showInfo("Stagiaire créé avec succès!");
                }
                
                loadStagiaires();
                clearForm();
                
            } catch (Exception e) {
                showError("Erreur lors de la sauvegarde: " + e.getMessage());
            }
        }
    }

    @FXML
    void cancel() {
        clearForm();
    }

    @FXML
    void clearForm() {
        nomField.clear();
        emailField.clear();
        telephoneField.clear();
        entrepriseComboBox.getSelectionModel().clearSelection();
        currentEditingStagiaire = null; // Reset editing stagiaire
    }

    @FXML
    void filtrer() {
        applyFilters();
    }

    @FXML
    void resetFilters() {
        searchField.clear();
        filterEntrepriseComboBox.getSelectionModel().select(null);
        applyFilters();
    }

    @FXML
    void exportData() {
        try {
            // Create file chooser
            javafx.stage.FileChooser fileChooser = new javafx.stage.FileChooser();
            fileChooser.setTitle("Exporter les stagiaires");
            fileChooser.getExtensionFilters().add(
                new javafx.stage.FileChooser.ExtensionFilter("CSV Files", "*.csv"));
            fileChooser.setInitialFileName("stagiaires.csv");
            
            // Show save dialog
            java.io.File file = fileChooser.showSaveDialog(
                nomField.getScene().getWindow());
            
            if (file != null) {
                exportToCSV(file);
                showInfo("Données exportées avec succès vers " + file.getName());
            }
        } catch (Exception e) {
            showError("Erreur lors de l'export: " + e.getMessage());
        }
    }
    
    private void exportToCSV(java.io.File file) throws java.io.IOException {
        try (java.io.OutputStreamWriter writer = new java.io.OutputStreamWriter(
                new java.io.FileOutputStream(file), java.nio.charset.StandardCharsets.UTF_8);
             java.io.PrintWriter printWriter = new java.io.PrintWriter(writer)) {
            
            // Write UTF-8 BOM for Excel compatibility
            printWriter.write('\ufeff');
            
            // Write CSV header
            printWriter.println("Nom,Email,Téléphone,Entreprise");
            
            // Write stagiaires data
            for (Stagiaire stagiaire : filteredList) {
                String nom = stagiaire.getNom() != null ? stagiaire.getNom().replace(",", ";") : "";
                String email = stagiaire.getEmail() != null ? stagiaire.getEmail().replace(",", ";") : "";
                String telephone = stagiaire.getTelephone() != null ? stagiaire.getTelephone().replace(",", ";") : "";
                String entreprise = stagiaire.getEntreprise() != null ? 
                    stagiaire.getEntreprise().getNom().replace(",", ";") : "";
                
                printWriter.println(String.format("%s,%s,%s,%s", nom, email, telephone, entreprise));
            }
        }
    }

    private void applyFilters() {
        String searchText = searchField.getText().toLowerCase();
        Entreprise selectedEntreprise = filterEntrepriseComboBox.getValue();
        
        System.out.println("Applying filters - Search: '" + searchText + "', Entreprise: " + 
            (selectedEntreprise != null ? selectedEntreprise.getNom() : "null"));
        System.out.println("Total stagiaires before filter: " + stagiairesList.size());
        
        filteredList.setPredicate(stagiaire -> {
            boolean matchesSearch = searchText.isEmpty() || 
                stagiaire.getNom().toLowerCase().contains(searchText) ||
                stagiaire.getEmail().toLowerCase().contains(searchText);
            
            boolean matchesEntreprise = selectedEntreprise == null || 
                (stagiaire.getEntreprise() != null && stagiaire.getEntreprise().equals(selectedEntreprise));
            
            System.out.println("Stagiaire: " + stagiaire.getNom() + 
                ", Entreprise: " + (stagiaire.getEntreprise() != null ? stagiaire.getEntreprise().getNom() : "null") +
                ", MatchesSearch: " + matchesSearch + ", MatchesEntreprise: " + matchesEntreprise);
            
            return matchesSearch && matchesEntreprise;
        });
        
        updateCount();
    }

    private void editStagiaire(Stagiaire stagiaire) {
        try {
            // Fill form with stagiaire data
            nomField.setText(stagiaire.getNom());
            emailField.setText(stagiaire.getEmail());
            telephoneField.setText(stagiaire.getTelephone() != null ? stagiaire.getTelephone() : "");
            if (stagiaire.getEntreprise() != null) {
                entrepriseComboBox.getSelectionModel().select(stagiaire.getEntreprise());
            } else {
                entrepriseComboBox.getSelectionModel().clearSelection();
            }
            
            // Store current stagiaire for update
            currentEditingStagiaire = stagiaire;
            
        } catch (Exception e) {
            showError("Erreur lors du chargement du stagiaire: " + e.getMessage());
        }
    }

    private void deleteStagiaire(Stagiaire stagiaire) {
        try {
            // Check if stagiaire has associated stages
            if (stageService != null) {
                List<Stage> allStages = stageService.findAll();
                List<Stage> associatedStages = allStages.stream()
                    .filter(stage -> stage.getStagiaire() != null && stage.getStagiaire().getId().equals(stagiaire.getId()))
                    .toList();
                if (!associatedStages.isEmpty()) {
                    showError("Impossible de supprimer ce stagiaire car il est associé à " + 
                              associatedStages.size() + " stage(s). Veuillez d'abord supprimer ou modifier ces stages.");
                    return;
                }
            }
            
            // Show confirmation dialog
            Alert alert = new Alert(Alert.AlertType.CONFIRMATION);
            alert.setTitle("Confirmation de suppression");
            alert.setHeaderText("Supprimer le stagiaire");
            alert.setContentText("Êtes-vous sûr de vouloir supprimer le stagiaire \"" + stagiaire.getNom() + "\" ?");
            
            if (alert.showAndWait().orElse(ButtonType.CANCEL) == ButtonType.OK) {
                stagiaireService.delete(stagiaire);
                loadStagiaires();
                clearForm();
                showInfo("Stagiaire supprimé avec succès!");
            }
        } catch (Exception e) {
            showError("Erreur lors de la suppression: " + e.getMessage());
        }
    }

    private boolean validateInput() {
        if (nomField.getText() == null || nomField.getText().trim().isEmpty()) {
            showError("Veuillez entrer un nom");
            return false;
        }
        
        if (emailField.getText() == null || emailField.getText().trim().isEmpty()) {
            showError("Veuillez entrer un email");
            return false;
        }
        
        if (!emailField.getText().contains("@")) {
            showError("Veuillez entrer un email valide");
            return false;
        }
        
        return true;
    }

    private void showError(String message) {
        Alert alert = new Alert(Alert.AlertType.ERROR);
        alert.setTitle("Erreur");
        alert.setHeaderText(null);
        alert.setContentText(message);
        alert.showAndWait();
    }

    private void showInfo(String message) {
        Alert alert = new Alert(Alert.AlertType.INFORMATION);
        alert.setTitle("Information");
        alert.setHeaderText(null);
        alert.setContentText(message);
        alert.showAndWait();
    }

    private void updateCount() {
        if (totalCountLabel != null) {
            totalCountLabel.setText(filteredList.size() + " stagiaire(s)");
        }
    }
}
