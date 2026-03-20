package presentation.controllers;

import javafx.fxml.FXML;
import javafx.scene.control.Label;
import presentation.core.ArgumentReceiver;
import presentation.core.ViewManager;
import presentation.viewmodels.ShowPlanetViewModel;

public class ShowPlanetController implements ArgumentReceiver<Integer> {
    private final ShowPlanetViewModel viewModel;

    @FXML
    private Label idValueLabel;
    @FXML
    private Label nameValueLabel;
    @FXML
    private Label climateValueLabel;
    @FXML
    private Label distanceValueLabel;
    @FXML
    private Label atmosphereValueLabel;
    @FXML
    private Label lifeValueLabel;
    @FXML
    private Label statusLabel;

    public ShowPlanetController(ShowPlanetViewModel viewModel) {
        this.viewModel = viewModel;
    }

    @FXML
    private void initialize() {
        idValueLabel.textProperty().bind(viewModel.idProperty());
        nameValueLabel.textProperty().bind(viewModel.nameProperty());
        climateValueLabel.textProperty().bind(viewModel.climateDescriptionProperty());
        distanceValueLabel.textProperty().bind(viewModel.distanceFromStarAuProperty());
        atmosphereValueLabel.textProperty().bind(viewModel.hasAtmosphereProperty());
        lifeValueLabel.textProperty().bind(viewModel.hasLifeProperty());
        statusLabel.textProperty().bind(viewModel.statusMessageProperty());
    }

    @Override
    public void setArgument(Integer argument) {
        viewModel.loadById(argument);
    }

    @FXML
    private void handleBackButton() {
        ViewManager.showView("ListPlanets");
    }
}
