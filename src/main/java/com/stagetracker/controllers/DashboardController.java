package com.stagetracker.controllers;

import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.scene.Scene;
import javafx.scene.control.Alert;
import javafx.scene.control.ButtonType;
import javafx.stage.Stage;
import org.springframework.context.ConfigurableApplicationContext;
import org.springframework.stereotype.Component;

@Component
public class DashboardController {

    private final ConfigurableApplicationContext context;

    public DashboardController(ConfigurableApplicationContext context) {
        this.context = context;
    }

    @FXML
    void logout() {
        try {
            // Show confirmation dialog
            Alert alert = new Alert(Alert.AlertType.CONFIRMATION);
            alert.setTitle("Déconnexion");
            alert.setHeaderText("Confirmer la déconnexion");
            alert.setContentText("Êtes-vous sûr de vouloir vous déconnecter?");
            
            if (alert.showAndWait().orElse(ButtonType.CANCEL) == ButtonType.OK) {
                // Load login screen
                FXMLLoader loader = new FXMLLoader(getClass().getResource("/view/login.fxml"));
                loader.setControllerFactory(context::getBean);
                
                Stage stage = (Stage) Stage.getWindows().stream().filter(window -> window.isShowing()).findFirst().orElse(null);
                if (stage != null) {
                    stage.setTitle("StageTracker - Connexion");
                    stage.setScene(new Scene(loader.load()));
                    stage.setResizable(false);
                    stage.centerOnScreen();
                }
            }
        } catch (Exception e) {
            System.err.println("Error during logout: " + e.getMessage());
        }
    }

    @FXML
    void openStages() {
        try {
            FXMLLoader loader = new FXMLLoader(getClass().getResource("/view/stage_list.fxml"));
            loader.setControllerFactory(context::getBean);
            
            Stage stage = new Stage();
            stage.setTitle("Gestion des Stages");
            stage.setScene(new Scene(loader.load()));
            stage.setWidth(1200);
            stage.setHeight(800);
            stage.centerOnScreen();
            stage.show();
        } catch (Exception e) {
            System.err.println("Error opening stages: " + e.getMessage());
        }
    }

    @FXML
    void openStagiaires() {
        try {
            FXMLLoader loader = new FXMLLoader(getClass().getResource("/view/stagiaire.fxml"));
            loader.setControllerFactory(context::getBean);
            
            Stage stage = new Stage();
            stage.setTitle("Gestion des Stagiaires");
            stage.setScene(new Scene(loader.load()));
            stage.setWidth(1000);
            stage.setHeight(700);
            stage.centerOnScreen();
            stage.show();
        } catch (Exception e) {
            System.err.println("Error opening stagiaires: " + e.getMessage());
        }
    }

    @FXML
    void openTuteurs() {
        try {
            FXMLLoader loader = new FXMLLoader(getClass().getResource("/view/tuteur.fxml"));
            loader.setControllerFactory(context::getBean);
            
            Stage stage = new Stage();
            stage.setTitle("Gestion des Tuteurs");
            stage.setScene(new Scene(loader.load()));
            stage.setWidth(1000);
            stage.setHeight(700);
            stage.centerOnScreen();
            stage.show();
        } catch (Exception e) {
            System.err.println("Error opening tuteurs: " + e.getMessage());
        }
    }

    @FXML
    void openEntreprises() {
        try {
            FXMLLoader loader = new FXMLLoader(getClass().getResource("/view/entreprise.fxml"));
            loader.setControllerFactory(context::getBean);
            
            Stage stage = new Stage();
            stage.setTitle("Gestion des Entreprises");
            stage.setScene(new Scene(loader.load()));
            stage.setWidth(800);
            stage.setHeight(600);
            stage.centerOnScreen();
            stage.show();
        } catch (Exception e) {
            System.err.println("Error opening entreprises: " + e.getMessage());
        }
    }

    @FXML
    void openStats() {
        try {
            FXMLLoader loader = new FXMLLoader(getClass().getResource("/view/reports.fxml"));
            loader.setControllerFactory(context::getBean);
            
            Stage stage = new Stage();
            stage.setTitle("Statistiques");
            stage.setScene(new Scene(loader.load()));
            stage.setWidth(1000);
            stage.setHeight(700);
            stage.centerOnScreen();
            stage.show();
        } catch (Exception e) {
            System.err.println("Error opening stats: " + e.getMessage());
        }
    }

    @FXML
    void openRapports() {
        try {
            FXMLLoader loader = new FXMLLoader(getClass().getResource("/view/rapports.fxml"));
            loader.setControllerFactory(context::getBean);
            
            Stage stage = new Stage();
            stage.setTitle("Gestion des Rapports");
            stage.setScene(new Scene(loader.load()));
            stage.setWidth(1000);
            stage.setHeight(700);
            stage.centerOnScreen();
            stage.show();
        } catch (Exception e) {
            System.err.println("Error opening rapports: " + e.getMessage());
        }
    }
}
