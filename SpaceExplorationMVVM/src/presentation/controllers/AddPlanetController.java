package presentation.controllers;

import javafx.fxml.FXML;
import javafx.scene.control.Button;
import javafx.scene.control.CheckBox;
import javafx.scene.control.Label;
import javafx.scene.control.TextField;
import presentation.viewmodels.AddPlanetViewModel;

public class AddPlanetController {
    private final AddPlanetViewModel viewModel;

    @FXML
    private TextField nameField;
    @FXML
    private TextField climateField;
    @FXML
    private TextField distanceField;
    @FXML
    private CheckBox atmosphereCheckBox;
    @FXML
    private CheckBox lifeCheckBox;
    @FXML
    private Label statusLabel;
    @FXML
    private Button addButton;

    public AddPlanetController(AddPlanetViewModel viewModel) {
        this.viewModel = viewModel;
    }

    @FXML
    private void initialize() {
        nameField.textProperty().bindBidirectional(viewModel.nameProperty());
        climateField.textProperty().bindBidirectional(viewModel.climateDescriptionProperty());
        distanceField.textProperty().bindBidirectional(viewModel.distanceFromStarAuProperty());
        atmosphereCheckBox.selectedProperty().bindBidirectional(viewModel.hasAtmosphereProperty());
        lifeCheckBox.selectedProperty().bindBidirectional(viewModel.hasLifeProperty());
        statusLabel.textProperty().bind(viewModel.statusMessageProperty());
        addButton.disableProperty().bind(viewModel.canAddProperty().not());
    }

    @FXML
    private void handleAddButton() {
        viewModel.addPlanet();
    }

    @FXML
    private void handleCancelButton() {
        viewModel.cancel();
    }
}
