package presentation.viewmodels;

import javafx.beans.property.ObjectProperty;
import javafx.beans.property.SimpleObjectProperty;
import javafx.beans.property.SimpleStringProperty;
import javafx.beans.property.StringProperty;
import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import presentation.core.ViewManager;

public class ListPlanetsViewModel {
    private final ObservableList<PlanetListItem> planets = FXCollections.observableArrayList();
    private final ObjectProperty<PlanetListItem> selectedPlanet = new SimpleObjectProperty<>();
    private final StringProperty statusMessage = new SimpleStringProperty("Select a planet to view details.");

    public ListPlanetsViewModel() {
        refresh();
    }

    public void refresh() {
        // just faking it here. Should fetch data from a service class.
        planets.setAll(
            new PlanetListItem(1, "Kepler-442b", "Temperate with seasonal variation", 0.409, true, true),
            new PlanetListItem(2, "Proxima Centauri b", "Cold and windy", 0.048, true, false),
            new PlanetListItem(3, "TRAPPIST-1e", "Mild with dense cloud cover", 0.029, true, false)
        );
        statusMessage.set("Loaded " + planets.size() + " demo planets.");
    }

    public Integer getSelectedPlanetId() {
        PlanetListItem item = selectedPlanet.get();
        return item == null ? null : item.id();
    }

    public void openSelectedPlanet() {
        Integer selectedPlanetId = getSelectedPlanetId();
        if (selectedPlanetId == null) {
            statusMessage.set("Please select a planet first.");
            return;
        }
        ViewManager.showView("ShowPlanet", selectedPlanetId);
    }

    public ObservableList<PlanetListItem> getPlanets() {
        return planets;
    }

    public ObjectProperty<PlanetListItem> selectedPlanetProperty() {
        return selectedPlanet;
    }

    public StringProperty statusMessageProperty() {
        return statusMessage;
    }
}
