package com.stagetracker.controllers;

import com.stagetracker.entities.Stage;
import com.stagetracker.entities.StatutStage;
import com.stagetracker.services.StageService;
import javafx.fxml.FXML;
import javafx.scene.control.ComboBox;
import javafx.scene.control.TableView;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Component;

@Component
@RequiredArgsConstructor
public class StageListController {

    private final StageService stageService;


    @FXML private TableView<Stage> stageTable;
    @FXML private ComboBox<StatutStage> statutFilter;

    @FXML
    public void initialize() {
        statutFilter.getItems().setAll(StatutStage.values());
        stageTable.getItems().setAll(stageService.findAll());
    }
    @FXML
    void nouveauStage() {
        // TODO: Open a dialog or new window to create a new stage
        System.out.println("Nouveau stage clicked");

        // Example: You might want to open a dialog or navigate to another view
        
    }
    @FXML
    void filtrer() {
        stageTable.getItems().setAll(
                stageService.findByStatut(statutFilter.getValue())
        );
    }
}
