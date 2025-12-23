package com.stagetracker.controllers;

import com.stagetracker.entities.StatutStage;
import com.stagetracker.entities.Entreprise;
import com.stagetracker.entities.Tuteur;
import com.stagetracker.services.StageService;
import com.stagetracker.services.EntrepriseService;
import com.stagetracker.services.TuteurService;
import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.scene.Scene;
import javafx.scene.control.ComboBox;
import javafx.scene.control.TableView;
import javafx.scene.control.Label;
import javafx.scene.control.Button;
import javafx.scene.control.ListCell;
import javafx.scene.layout.HBox;
import javafx.stage.Modality;
import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import lombok.RequiredArgsConstructor;
import org.springframework.context.ConfigurableApplicationContext;
import org.springframework.stereotype.Component;

import java.util.List;

@Component
@RequiredArgsConstructor
public class StageListController {

    private final StageService stageService;
    private final EntrepriseService entrepriseService;
    private final TuteurService tuteurService;
    private final ConfigurableApplicationContext context;

    @FXML private TableView<com.stagetracker.entities.Stage> stageTable;
    @FXML private ComboBox<StatutStage> statutFilter;
    @FXML private ComboBox<Entreprise> entrepriseFilter;
    @FXML private ComboBox<Tuteur> tuteurFilter;
    @FXML private Label totalStagesLabel;
    @FXML private Label activeStagesLabel;
    @FXML private Label completedStagesLabel;
    @FXML private Button resetFiltersButton;
    @FXML private Button exportDataButton;

    private ObservableList<com.stagetracker.entities.Stage> stagesList = FXCollections.observableArrayList();

    @FXML
    public void initialize() {
        // Initialize filters
        initializeFilters();
        
        // Load data
        loadData();
        
        // Setup table
        setupTable();
        
        // Update stats
        updateStats();
    }
    
    private void initializeFilters() {
        // Initialize statut filter
        statutFilter.getItems().setAll(StatutStage.values());
        statutFilter.getItems().add(null); // For "All" option
        
        // Initialize entreprise filter
        try {
            entrepriseFilter.getItems().setAll(entrepriseService.findAll());
            entrepriseFilter.getItems().add(null); // For "All" option
            entrepriseFilter.getSelectionModel().select(null);
            
            // Configure entrepriseFilter to display company names
            entrepriseFilter.setCellFactory(lv -> new ListCell<Entreprise>() {
                @Override
                protected void updateItem(Entreprise item, boolean empty) {
                    super.updateItem(item, empty);
                    setText(empty || item == null ? "Toutes" : item.getNom());
                }
            });
            entrepriseFilter.setButtonCell(new ListCell<Entreprise>() {
                @Override
                protected void updateItem(Entreprise item, boolean empty) {
                    super.updateItem(item, empty);
                    setText(empty || item == null ? "Toutes" : item.getNom());
                }
            });
        } catch (Exception e) {
            System.err.println("Error loading entreprises: " + e.getMessage());
        }
        
        // Initialize tuteur filter
        try {
            tuteurFilter.getItems().setAll(tuteurService.findAll());
            tuteurFilter.getItems().add(null); // For "All" option
            tuteurFilter.getSelectionModel().select(null);
            
            // Configure tuteurFilter to display tuteur names
            tuteurFilter.setCellFactory(lv -> new ListCell<Tuteur>() {
                @Override
                protected void updateItem(Tuteur item, boolean empty) {
                    super.updateItem(item, empty);
                    setText(empty || item == null ? "Tous" : item.getNom());
                }
            });
            tuteurFilter.setButtonCell(new ListCell<Tuteur>() {
                @Override
                protected void updateItem(Tuteur item, boolean empty) {
                    super.updateItem(item, empty);
                    setText(empty || item == null ? "Tous" : item.getNom());
                }
            });
        } catch (Exception e) {
            System.err.println("Error loading tuteurs: " + e.getMessage());
        }
        
        // Add listeners for automatic filtering
        statutFilter.setOnAction(e -> applyFilters());
        entrepriseFilter.setOnAction(e -> applyFilters());
        tuteurFilter.setOnAction(e -> applyFilters());
    }
    
    private void loadData() {
        try {
            stagesList.setAll(stageService.findAll());
        } catch (Exception e) {
            System.err.println("Error loading stages: " + e.getMessage());
        }
    }
    
    private void setupTable() {
        if (stageTable != null) {
            stageTable.setItems(stagesList);
            
            // Clear existing columns to prevent duplicates
            stageTable.getColumns().clear();
            
            // Setup table columns
            javafx.scene.control.TableColumn<com.stagetracker.entities.Stage, String> stagiaireColumn = 
                new javafx.scene.control.TableColumn<>("Stagiaire");
            stagiaireColumn.setCellValueFactory(cellData -> 
                new javafx.beans.property.SimpleStringProperty(
                    cellData.getValue().getStagiaire() != null ? 
                    cellData.getValue().getStagiaire().getNom() : ""));
            
            javafx.scene.control.TableColumn<com.stagetracker.entities.Stage, String> tuteurColumn = 
                new javafx.scene.control.TableColumn<>("Tuteur");
            tuteurColumn.setCellValueFactory(cellData -> 
                new javafx.beans.property.SimpleStringProperty(
                    cellData.getValue().getTuteur() != null ? 
                    cellData.getValue().getTuteur().getNom() : ""));
            
            javafx.scene.control.TableColumn<com.stagetracker.entities.Stage, String> entrepriseColumn = 
                new javafx.scene.control.TableColumn<>("Entreprise");
            entrepriseColumn.setCellValueFactory(cellData -> 
                new javafx.beans.property.SimpleStringProperty(
                    cellData.getValue().getStagiaire() != null && 
                    cellData.getValue().getStagiaire().getEntreprise() != null ? 
                    cellData.getValue().getStagiaire().getEntreprise().getNom() : ""));
            
            javafx.scene.control.TableColumn<com.stagetracker.entities.Stage, String> dateDebutColumn = 
                new javafx.scene.control.TableColumn<>("Date de début");
            dateDebutColumn.setCellValueFactory(cellData -> 
                new javafx.beans.property.SimpleStringProperty(
                    cellData.getValue().getDateDebut() != null ? 
                    cellData.getValue().getDateDebut().toString() : ""));
            
            javafx.scene.control.TableColumn<com.stagetracker.entities.Stage, String> dateFinColumn = 
                new javafx.scene.control.TableColumn<>("Date de fin");
            dateFinColumn.setCellValueFactory(cellData -> 
                new javafx.beans.property.SimpleStringProperty(
                    cellData.getValue().getDateFin() != null ? 
                    cellData.getValue().getDateFin().toString() : ""));
            
            javafx.scene.control.TableColumn<com.stagetracker.entities.Stage, String> statutColumn = 
                new javafx.scene.control.TableColumn<>("Statut");
            statutColumn.setCellValueFactory(cellData -> 
                new javafx.beans.property.SimpleStringProperty(
                    cellData.getValue().getStatut() != null ? 
                    cellData.getValue().getStatut().toString() : ""));
            
            javafx.scene.control.TableColumn<com.stagetracker.entities.Stage, String> actionsColumn = 
                new javafx.scene.control.TableColumn<>("Actions");
            actionsColumn.setCellFactory(param -> new javafx.scene.control.TableCell<com.stagetracker.entities.Stage, String>() {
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
                        com.stagetracker.entities.Stage stage = getTableView().getItems().get(getIndex());
                        if (stage != null) {
                            editButton.setOnAction(event -> {
                                System.out.println("Edit button clicked for stage: " + stage.getId());
                                editStage(stage);
                            });
                            deleteButton.setOnAction(event -> {
                                System.out.println("Delete button clicked for stage: " + stage.getId());
                                deleteStage(stage);
                            });
                            setGraphic(buttonsBox);
                        } else {
                            setGraphic(null);
                        }
                    }
                }
            });
            
            // Add columns to table
            stageTable.getColumns().add(stagiaireColumn);
            stageTable.getColumns().add(tuteurColumn);
            stageTable.getColumns().add(entrepriseColumn);
            stageTable.getColumns().add(dateDebutColumn);
            stageTable.getColumns().add(dateFinColumn);
            stageTable.getColumns().add(statutColumn);
            stageTable.getColumns().add(actionsColumn);
        }
    }
    
    private void editStage(com.stagetracker.entities.Stage stage) {
        try {
            // Load the stage form FXML
            FXMLLoader loader = new FXMLLoader(getClass().getResource("/view/stage_form.fxml"));
            loader.setControllerFactory(context::getBean);
            
            javafx.stage.Stage dialogStage = new javafx.stage.Stage();
            dialogStage.setTitle("Modifier Stage");
            dialogStage.initModality(Modality.APPLICATION_MODAL);
            dialogStage.setScene(new Scene(loader.load()));
            
            // Get the controller and set the dialog stage
            StageFormController controller = loader.getController();
            controller.setDialogStage(dialogStage);
            controller.setStageData(stage); // Need to implement this method in StageFormController
            
            // Show the dialog and wait for it to be closed
            dialogStage.showAndWait();
            
            // Refresh the table after the dialog is closed
            refreshData();
            
        } catch (Exception e) {
            System.err.println("Error opening stage edit form: " + e.getMessage());
            e.printStackTrace();
            showError("Erreur lors de l'ouverture du formulaire de modification: " + e.getMessage());
        }
    }
    
    private void deleteStage(com.stagetracker.entities.Stage stage) {
        try {
            // Show confirmation dialog
            javafx.scene.control.Alert alert = new javafx.scene.control.Alert(javafx.scene.control.Alert.AlertType.CONFIRMATION);
            alert.setTitle("Confirmation de suppression");
            alert.setHeaderText("Supprimer le stage");
            alert.setContentText("Êtes-vous sûr de vouloir supprimer ce stage ?");
            
            if (alert.showAndWait().orElse(javafx.scene.control.ButtonType.CANCEL) == javafx.scene.control.ButtonType.OK) {
                stageService.delete(stage);
                loadData();
                applyFilters();
                showInfo("Stage supprimé avec succès!");
            }
        } catch (Exception e) {
            showError("Erreur lors de la suppression: " + e.getMessage());
        }
    }
    
    private void applyFilters() {
        try {
            List<com.stagetracker.entities.Stage> allStages = stageService.findAll();
            List<com.stagetracker.entities.Stage> filteredStages = new java.util.ArrayList<>(allStages);
            
            System.out.println("=== DEBUG FILTERING ===");
            System.out.println("Total stages before filter: " + allStages.size());
            
            // Filter by statut
            StatutStage selectedStatut = statutFilter.getValue();
            if (selectedStatut != null) {
                System.out.println("Filtering by statut: " + selectedStatut);
                filteredStages = filteredStages.stream()
                    .filter(stage -> stage.getStatut() == selectedStatut)
                    .collect(java.util.stream.Collectors.toList());
            }
            
            // Filter by entreprise
            Entreprise selectedEntreprise = entrepriseFilter.getValue();
            if (selectedEntreprise != null) {
                System.out.println("Filtering by entreprise: " + selectedEntreprise.getNom() + " (ID: " + selectedEntreprise.getId() + ")");
                filteredStages = filteredStages.stream()
                    .filter(stage -> {
                        boolean match = stage.getStagiaire() != null && 
                                      stage.getStagiaire().getEntreprise() != null &&
                                      stage.getStagiaire().getEntreprise().getId().equals(selectedEntreprise.getId());
                        if (match) {
                            System.out.println("  Match found: " + stage.getStagiaire().getNom() + " -> " + stage.getStagiaire().getEntreprise().getNom());
                        }
                        return match;
                    })
                    .collect(java.util.stream.Collectors.toList());
            }
            
            // Filter by tuteur
            Tuteur selectedTuteur = tuteurFilter.getValue();
            if (selectedTuteur != null) {
                System.out.println("Filtering by tuteur: " + selectedTuteur.getNom() + " (ID: " + selectedTuteur.getId() + ")");
                filteredStages = filteredStages.stream()
                    .filter(stage -> {
                        boolean match = stage.getTuteur() != null &&
                                      stage.getTuteur().getId().equals(selectedTuteur.getId());
                        if (match) {
                            System.out.println("  Match found: " + stage.getStagiaire().getNom() + " -> " + stage.getTuteur().getNom());
                        }
                        return match;
                    })
                    .collect(java.util.stream.Collectors.toList());
            }
            
            System.out.println("Filtered stages count: " + filteredStages.size());
            System.out.println("=== END DEBUG ===");
            
            // Update table with filtered results
            stagesList.setAll(filteredStages);
            updateStats();
            
        } catch (Exception e) {
            System.err.println("Error applying filters: " + e.getMessage());
            e.printStackTrace();
        }
    }
    
    @FXML
    void nouveauStage() {
        try {
            // Load the stage form FXML
            FXMLLoader loader = new FXMLLoader(getClass().getResource("/view/stage_form.fxml"));
            loader.setControllerFactory(context::getBean);
            
            javafx.stage.Stage dialogStage = new javafx.stage.Stage();
            dialogStage.setTitle("Nouveau Stage");
            dialogStage.initModality(Modality.APPLICATION_MODAL);
            dialogStage.setScene(new Scene(loader.load()));
            
            // Get the controller and set the dialog stage
            StageFormController controller = loader.getController();
            controller.setDialogStage(dialogStage);
            
            // Show the dialog and wait for it to be closed
            dialogStage.showAndWait();
            
            // Refresh the table after the dialog is closed
            refreshData();
            
        } catch (Exception e) {
            System.err.println("Error opening stage form: " + e.getMessage());
            e.printStackTrace();
        }
    }
    
    @FXML
    void openStagiaires() {
        try {
            // Load the stagiaire FXML
            FXMLLoader loader = new FXMLLoader(getClass().getResource("/view/stagiaire.fxml"));
            loader.setControllerFactory(context::getBean);
            
            javafx.stage.Stage dialogStage = new javafx.stage.Stage();
            dialogStage.setTitle("Gestion des Stagiaires");
            dialogStage.initModality(Modality.APPLICATION_MODAL);
            dialogStage.setScene(new Scene(loader.load()));
            
            // Show the dialog
            dialogStage.show();
            
        } catch (Exception e) {
            System.err.println("Error opening stagiaire form: " + e.getMessage());
            e.printStackTrace();
        }
    }
    
    @FXML
    void filtrer() {
        applyFilters();
    }
    
    @FXML
    void resetFilters() {
        statutFilter.setValue(null);
        entrepriseFilter.setValue(null);
        tuteurFilter.setValue(null);
        applyFilters();
    }
    
    @FXML
    void exportData() {
        try {
            // Create file chooser
            javafx.stage.FileChooser fileChooser = new javafx.stage.FileChooser();
            fileChooser.setTitle("Exporter les stages");
            fileChooser.getExtensionFilters().add(
                new javafx.stage.FileChooser.ExtensionFilter("CSV Files", "*.csv"));
            fileChooser.setInitialFileName("stages.csv");
            
            // Show save dialog
            java.io.File file = fileChooser.showSaveDialog(stageTable.getScene().getWindow());
            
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
            printWriter.println("Stagiaire,Tuteur,Entreprise,Date de début,Date de fin,Statut");
            
            // Write stages data
            for (com.stagetracker.entities.Stage stage : stagesList) {
                String stagiaire = stage.getStagiaire() != null ? 
                    stage.getStagiaire().getNom().replace(",", ";") : "";
                String tuteur = stage.getTuteur() != null ? 
                    stage.getTuteur().getNom().replace(",", ";") : "";
                String entreprise = stage.getStagiaire() != null && stage.getStagiaire().getEntreprise() != null ? 
                    stage.getStagiaire().getEntreprise().getNom().replace(",", ";") : "";
                String dateDebut = stage.getDateDebut() != null ? stage.getDateDebut().toString() : "";
                String dateFin = stage.getDateFin() != null ? stage.getDateFin().toString() : "";
                String statut = stage.getStatut() != null ? stage.getStatut().toString() : "";
                
                printWriter.println(String.format("%s,%s,%s,%s,%s,%s", 
                    stagiaire, tuteur, entreprise, dateDebut, dateFin, statut));
            }
        }
    }
    
    private void showError(String message) {
        javafx.scene.control.Alert alert = new javafx.scene.control.Alert(javafx.scene.control.Alert.AlertType.ERROR);
        alert.setTitle("Erreur");
        alert.setHeaderText(null);
        alert.setContentText(message);
        alert.showAndWait();
    }

    private void showInfo(String message) {
        javafx.scene.control.Alert alert = new javafx.scene.control.Alert(javafx.scene.control.Alert.AlertType.INFORMATION);
        alert.setTitle("Information");
        alert.setHeaderText(null);
        alert.setContentText(message);
        alert.showAndWait();
    }
    
    @FXML
    void refreshData() {
        loadData();
        applyFilters();
    }
    
    private void updateStats() {
        int total = stagesList.size();
        int active = (int) stagesList.stream()
                .filter(stage -> stage.getStatut() == StatutStage.EN_COURS)
                .count();
        int completed = (int) stagesList.stream()
                .filter(stage -> stage.getStatut() == StatutStage.TERMINE)
                .count();
        
        if (totalStagesLabel != null) totalStagesLabel.setText(String.valueOf(total));
        if (activeStagesLabel != null) activeStagesLabel.setText(String.valueOf(active));
        if (completedStagesLabel != null) completedStagesLabel.setText(String.valueOf(completed));
    }
}
