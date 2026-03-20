package presentation.controllers;

import javafx.beans.property.ReadOnlyIntegerWrapper;
import javafx.beans.property.ReadOnlyStringWrapper;
import javafx.fxml.FXML;
import javafx.scene.control.Label;
import javafx.scene.control.TableColumn;
import javafx.scene.control.TableView;
import presentation.core.ViewManager;
import presentation.viewmodels.ExplorerListItem;
import presentation.viewmodels.ListExplorersViewModel;

public class ListExplorersController {
    private final ListExplorersViewModel viewModel;

    @FXML
    private TableView<ExplorerListItem> explorersTable;
    @FXML
    private TableColumn<ExplorerListItem, Integer> idColumn;
    @FXML
    private TableColumn<ExplorerListItem, String> nameColumn;
    @FXML
    private TableColumn<ExplorerListItem, String> currentPlanetColumn;
    @FXML
    private Label statusLabel;

    public ListExplorersController(ListExplorersViewModel viewModel) {
        this.viewModel = viewModel;
    }

    @FXML
    private void initialize() {
        idColumn.setCellValueFactory(cellData -> new ReadOnlyIntegerWrapper(cellData.getValue().id()).asObject());
        nameColumn.setCellValueFactory(cellData -> new ReadOnlyStringWrapper(cellData.getValue().name()));
        currentPlanetColumn.setCellValueFactory(cellData -> new ReadOnlyStringWrapper(cellData.getValue().currentPlanetName()));

        explorersTable.setItems(viewModel.getExplorers());
        explorersTable.getSelectionModel().selectedItemProperty().addListener(
            (obs, oldSelection, newSelection) -> viewModel.selectedExplorerProperty().set(newSelection)
        );
        statusLabel.textProperty().bind(viewModel.statusMessageProperty());
    }

    @FXML
    private void handleViewSelectedButton() {
        viewModel.openSelectedExplorer();
    }

    @FXML
    private void handleRefreshButton() {
        viewModel.refresh();
    }

    @FXML
    private void handleBackButton() {
        ViewManager.showView("ExplorerMenu");
    }
}
