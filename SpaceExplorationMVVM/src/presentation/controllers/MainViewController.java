package presentation.controllers;

import javafx.fxml.FXML;
import presentation.core.ViewManager;

public class MainViewController {
    @FXML
    private void handleHomeButton() {
        ViewManager.showView("Home");
    }

    @FXML
    private void handlePlanetMenuButton() {
        ViewManager.showView("PlanetMenu");
    }

    @FXML
    private void handleExplorerMenuButton() {
        ViewManager.showView("ExplorerMenu");
    }
}
