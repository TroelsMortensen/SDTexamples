package presentation.viewmodels;

import javafx.beans.property.SimpleStringProperty;
import javafx.beans.property.StringProperty;

import java.util.HashMap;
import java.util.Map;

public class ShowExplorerViewModel {
    private final Map<Integer, ExplorerListItem> demoData = new HashMap<>();

    private final StringProperty id = new SimpleStringProperty("-");
    private final StringProperty name = new SimpleStringProperty("-");
    private final StringProperty currentPlanetName = new SimpleStringProperty("-");
    private final StringProperty statusMessage = new SimpleStringProperty("Waiting for a selected explorer.");

    public ShowExplorerViewModel() {
        demoData.put(1, new ExplorerListItem(1, "Commander Vega", "Kepler-442b"));
        demoData.put(2, new ExplorerListItem(2, "Dr. Rowan", "TRAPPIST-1e"));
        demoData.put(3, new ExplorerListItem(3, "Captain Nyx", "Proxima Centauri b"));
    }

    public void loadById(Integer explorerId) {
        if (explorerId == null) {
            statusMessage.set("No explorer was selected.");
            return;
        }
        ExplorerListItem item = demoData.get(explorerId);
        if (item == null) {
            statusMessage.set("Explorer with id " + explorerId + " was not found.");
            return;
        }

        id.set(Integer.toString(item.id()));
        name.set(item.name());
        currentPlanetName.set(item.currentPlanetName());
        statusMessage.set("Showing details for " + item.name() + ".");
    }

    public StringProperty idProperty() {
        return id;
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
}
