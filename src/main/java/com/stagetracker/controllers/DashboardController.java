package com.stagetracker.controllers;

import com.stagetracker.util.ViewLoader; // ✅ Import
import javafx.fxml.FXML;

public class DashboardController {

    @FXML
    void openStages() {
        ViewLoader.load("stage_list.fxml");
    }

    @FXML
    void openStagiaires() {
        ViewLoader.load("stagiaire.fxml");
    }

    @FXML
    void openStats() {
        // future stats
    }
}
