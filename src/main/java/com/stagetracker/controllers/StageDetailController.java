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
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Component;

@Component
@RequiredArgsConstructor
public class StageDetailController {

    // Give each service a DIFFERENT variable name
    private final JalonService jalonService;
    private final EvaluationService evaluationService;
    private final RapportService rapportService;

    @FXML private TableView<Jalon> jalonTable;
    @FXML private TableView<Evaluation> evaluationTable;
    @FXML private TableView<Rapport> rapportTable;

    private Stage stage;

    public void loadStage(Stage stage) {
        this.stage = stage;
        // Changed findByStage to findByStageId
        jalonTable.getItems().setAll(jalonService.findByStageId(stage.getId()));
        evaluationTable.getItems().setAll(evaluationService.findByStageId(stage.getId()));
        rapportTable.getItems().setAll(rapportService.findByStageId(stage.getId()));
    }

    @FXML
    void save() {
        // Add your save logic here
    }
}