package presentation.controllers;

import javafx.fxml.FXML;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.control.TextField;
import presentation.viewmodels.AddExplorerViewModel;

public class AddExplorerController {
    private final AddExplorerViewModel viewModel;

    @FXML
    private TextField nameField;
    @FXML
    private TextField currentPlanetField;
    @FXML
    private Label statusLabel;
    @FXML
    private Button addButton;

    public AddExplorerController(AddExplorerViewModel viewModel) {
        this.viewModel = viewModel;
    }

    @FXML
    private void initialize() {
        nameField.textProperty().bindBidirectional(viewModel.nameProperty());
        currentPlanetField.textProperty().bindBidirectional(viewModel.currentPlanetNameProperty());
        statusLabel.textProperty().bind(viewModel.statusMessageProperty());
        addButton.disableProperty().bind(viewModel.canAddProperty().not());
    }

    @FXML
    private void handleAddButton() {
        viewModel.addExplorer();
    }

    @FXML
    private void handleCancelButton() {
        viewModel.cancel();
    }
}
