package com.stagetracker.controllers;

import com.stagetracker.entities.Evaluation;
import com.stagetracker.entities.Jalon;
import com.stagetracker.entities.Rapport;
import com.stagetracker.entities.Stage;
import com.stagetracker.services.EvaluationService;
import com.stagetracker.services.JalonService;
import com.stagetracker.services.RapportService;
import javafx.fxml.FXML;
import javafx.scene.control.TableView;

public class StageDetailController {

    private JalonService jalonService = new JalonService();
    private EvaluationService evaluationService = new EvaluationService();
    private RapportService rapportService = new RapportService();

    @FXML
    private TableView<Jalon> jalonTable;
    @FXML private TableView<Evaluation> evaluationTable;
    @FXML private TableView<Rapport> rapportTable;

    private Stage stage;

    public void loadStage(Stage stage) {
        this.stage = stage;
        jalonTable.getItems().setAll(jalonService.findByStage(stage.getId()));
        evaluationTable.getItems().setAll(evaluationService.findByStage(stage.getId()));
        rapportTable.getItems().setAll(rapportService.findByStage(stage.getId()));
    }

    @FXML
    void save() {
        // save logic
    }
}
