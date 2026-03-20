package presentation.controllers;

import javafx.fxml.FXML;
import presentation.core.ViewManager;

public class PlanetMenuController {
    @FXML
    private void handleAddPlanetButton() {
        ViewManager.showView("AddPlanet");
    }

    @FXML
    private void handleListPlanetsButton() {
        ViewManager.showView("ListPlanets");
    }

    @FXML
    private void handleBackToHomeButton() {
        ViewManager.showView("Home");
    }
}
