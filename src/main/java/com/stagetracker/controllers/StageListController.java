package com.stagetracker.controllers;

import com.stagetracker.entities.Stage;
import com.stagetracker.entities.StatutStage;
import com.stagetracker.services.StageService;
import com.stagetracker.util.ViewLoader;
import javafx.fxml.FXML;
import javafx.scene.control.ComboBox;
import javafx.scene.control.TableView;

public class StageListController {

    @FXML private TableView<Stage> stageTable;
    @FXML private ComboBox<StatutStage> statutFilter;

    private StageService stageService = new StageService();

    @FXML
    public void initialize() {
        statutFilter.getItems().setAll(StatutStage.values());
        stageTable.getItems().setAll(stageService.findAll());
    }

    @FXML
    void filtrer() {
        stageTable.getItems().setAll(
                stageService.findByStatut(statutFilter.getValue())
        );
    }

    @FXML
    void nouveauStage() {
        ViewLoader.load("stage_detail.fxml");
    }
}
