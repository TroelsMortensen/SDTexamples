package presentation.controllers;

import javafx.fxml.FXML;
import presentation.core.ViewManager;

public class ExplorerMenuController {
    @FXML
    private void handleAddExplorerButton() {
        ViewManager.showView("AddExplorer");
    }

    @FXML
    private void handleListExplorersButton() {
        ViewManager.showView("ListExplorers");
    }

    @FXML
    private void handleBackToHomeButton() {
        ViewManager.showView("Home");
    }
}
