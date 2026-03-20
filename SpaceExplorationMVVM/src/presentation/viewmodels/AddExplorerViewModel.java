package presentation.viewmodels;

import business.requests.CreateExplorerRequest;
import business.services.ExplorerService;
import javafx.beans.property.BooleanProperty;
import javafx.beans.property.SimpleBooleanProperty;
import javafx.beans.property.SimpleStringProperty;
import javafx.beans.property.StringProperty;
import presentation.core.ViewManager;

public class AddExplorerViewModel {
    private final ExplorerService explorerService;

    private final StringProperty name = new SimpleStringProperty("");
    private final StringProperty currentPlanetName = new SimpleStringProperty("");
    private final StringProperty statusMessage = new SimpleStringProperty("");
    private final BooleanProperty canAdd = new SimpleBooleanProperty(false);

    public AddExplorerViewModel(ExplorerService explorerService) {
        this.explorerService = explorerService;
        name.addListener((obs, oldValue, newValue) -> validate());
        currentPlanetName.addListener((obs, oldValue, newValue) -> validate());
        validate();
    }

    public void addExplorer() {
        try {
            CreateExplorerRequest request = new CreateExplorerRequest(
                name.get().trim(),
                currentPlanetName.get().trim()
            );
            explorerService.createExplorer(request);
            statusMessage.set("Explorer submitted (stub): " + request.name());
            name.set("");
            currentPlanetName.set("");
        } catch (Exception e) {
            statusMessage.set("Could not add explorer: " + e.getMessage());
        }
        validate();
    }

    public void cancel() {
        ViewManager.showView("ExplorerMenu");
    }

    private void validate() {
        boolean validName = !name.get().isBlank();
        boolean validPlanet = !currentPlanetName.get().isBlank();
        canAdd.set(validName && validPlanet);
    }

    public StringProperty nameProperty() {
        return name;
    }

    public StringProperty currentPlanetNameProperty() {
        return currentPlanetName;
    }

    public StringProperty statusMessageProperty() {
        return statusMessage;
    }

    public BooleanProperty canAddProperty() {
        return canAdd;
    }
}
