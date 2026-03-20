package presentation.controllers;

import javafx.beans.property.ReadOnlyDoubleWrapper;
import javafx.beans.property.ReadOnlyIntegerWrapper;
import javafx.beans.property.ReadOnlyStringWrapper;
import javafx.fxml.FXML;
import javafx.scene.control.Label;
import javafx.scene.control.TableColumn;
import javafx.scene.control.TableView;
import presentation.core.ViewManager;
import presentation.viewmodels.ListPlanetsViewModel;
import presentation.viewmodels.PlanetListItem;

public class ListPlanetsController {
    private final ListPlanetsViewModel viewModel;

    @FXML
    private TableView<PlanetListItem> planetsTable;
    @FXML
    private TableColumn<PlanetListItem, Integer> idColumn;
    @FXML
    private TableColumn<PlanetListItem, String> nameColumn;
    @FXML
    private TableColumn<PlanetListItem, String> climateColumn;
    @FXML
    private TableColumn<PlanetListItem, Double> distanceColumn;
    @FXML
    private Label statusLabel;

    public ListPlanetsController(ListPlanetsViewModel viewModel) {
        this.viewModel = viewModel;
    }

    @FXML
    private void initialize() {
        idColumn.setCellValueFactory(cellData -> new ReadOnlyIntegerWrapper(cellData.getValue().id()).asObject());
        nameColumn.setCellValueFactory(cellData -> new ReadOnlyStringWrapper(cellData.getValue().name()));
        climateColumn.setCellValueFactory(cellData -> new ReadOnlyStringWrapper(cellData.getValue().climateDescription()));
        distanceColumn.setCellValueFactory(cellData -> new ReadOnlyDoubleWrapper(cellData.getValue().distanceFromStarAu()).asObject());

        planetsTable.setItems(viewModel.getPlanets());
        planetsTable.getSelectionModel().selectedItemProperty().addListener(
            (obs, oldSelection, newSelection) -> viewModel.selectedPlanetProperty().set(newSelection)
        );
        statusLabel.textProperty().bind(viewModel.statusMessageProperty());
    }

    @FXML
    private void handleViewSelectedButton() {
        viewModel.openSelectedPlanet();
    }

    @FXML
    private void handleRefreshButton() {
        viewModel.refresh();
    }

    @FXML
    private void handleBackButton() {
        ViewManager.showView("PlanetMenu");
    }
}
