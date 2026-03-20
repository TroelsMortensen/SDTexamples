package presentation.controllers;

import javafx.fxml.FXML;
import javafx.scene.control.Label;
import presentation.core.ArgumentReceiver;
import presentation.core.ViewManager;
import presentation.viewmodels.ShowExplorerViewModel;

public class ShowExplorerController implements ArgumentReceiver<Integer> {
    private final ShowExplorerViewModel viewModel;

    @FXML
    private Label idValueLabel;
    @FXML
    private Label nameValueLabel;
    @FXML
    private Label currentPlanetValueLabel;
    @FXML
    private Label statusLabel;

    public ShowExplorerController(ShowExplorerViewModel viewModel) {
        this.viewModel = viewModel;
    }

    @FXML
    private void initialize() {
        idValueLabel.textProperty().bind(viewModel.idProperty());
        nameValueLabel.textProperty().bind(viewModel.nameProperty());
        currentPlanetValueLabel.textProperty().bind(viewModel.currentPlanetNameProperty());
        statusLabel.textProperty().bind(viewModel.statusMessageProperty());
    }

    @Override
    public void setArgument(Integer argument) {
        viewModel.loadById(argument);
    }

    @FXML
    private void handleBackButton() {
        ViewManager.showView("ListExplorers");
    }
}
